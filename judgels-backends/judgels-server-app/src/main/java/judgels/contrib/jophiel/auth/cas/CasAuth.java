package judgels.contrib.jophiel.auth.cas;

import jakarta.ws.rs.ForbiddenException;
import org.jasig.cas.client.validation.Assertion;
import org.jasig.cas.client.validation.Cas30ServiceTicketValidator;
import org.jasig.cas.client.validation.TicketValidationException;

public class CasAuth {
    private final CasAuthConfiguration config;
    private final Cas30ServiceTicketValidator ticketValidator;

    public CasAuth(CasAuthConfiguration config) {
        this.config = config;
        this.ticketValidator = new Cas30ServiceTicketValidator(config.getServerUrl());
    }

    /**
     * Get the CAS login URL
     */
    public String getLoginUrl(String serviceUrl) {
        return config.getServerUrl() + "/login?service=" + encodeUrl(serviceUrl);
    }

    /**
     * Get the CAS logout URL
     */
    public String getLogoutUrl(String serviceUrl) {
        return config.getServerUrl() + "/logout?service=" + encodeUrl(serviceUrl);
    }

    /**
     * Validate CAS ticket and return user information
     */
    public CasUserInfo validateTicket(String ticket, String serviceUrl) {
        try {
            Assertion assertion = ticketValidator.validate(ticket, serviceUrl);
            String username = assertion.getPrincipal().getName();

            // Extract additional attributes if available
            String email = (String) assertion.getPrincipal().getAttributes().get("email");
            String name = (String) assertion.getPrincipal().getAttributes().get("name");

            return new CasUserInfo(username, email, name);
        } catch (TicketValidationException e) {
            throw new ForbiddenException("Invalid CAS ticket: " + e.getMessage());
        }
    }

    private String encodeUrl(String url) {
        try {
            return java.net.URLEncoder.encode(url, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static class CasUserInfo {
        private final String username;
        private final String email;
        private final String name;

        public CasUserInfo(String username, String email, String name) {
            this.username = username;
            this.email = email;
            this.name = name;
        }

        public String getUsername() {
            return username;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }
    }
}
