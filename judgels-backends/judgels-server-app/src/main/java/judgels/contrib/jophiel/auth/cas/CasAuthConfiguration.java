package judgels.contrib.jophiel.auth.cas;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.immutables.value.Value;

@Value.Immutable
@JsonDeserialize(as = ImmutableCasAuthConfiguration.class)
public interface CasAuthConfiguration {
    /**
     * CAS server URL (e.g., https://cas.ipb.ac.id/cas)
     */
    String getServerUrl();

    /**
     * Service URL - the base URL of this Judgels instance (e.g., https://judgels.example.com)
     */
    String getServiceUrl();

    /**
     * CAS protocol version (defaults to CAS30)
     */
    @Value.Default
    default String getProtocolVersion() {
        return "CAS30";
    }

    class Builder extends ImmutableCasAuthConfiguration.Builder {}
}
