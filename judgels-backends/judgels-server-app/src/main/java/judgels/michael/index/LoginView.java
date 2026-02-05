package judgels.michael.index;

import judgels.michael.template.HtmlTemplate;
import judgels.michael.template.TemplateView;

public class LoginView extends TemplateView {
    private final boolean hasGoogleAuth;
    private final boolean hasCasAuth;

    public LoginView(HtmlTemplate template, LoginForm form, boolean hasGoogleAuth, boolean hasCasAuth) {
        super("loginView.ftl", template, form);
        this.hasGoogleAuth = hasGoogleAuth;
        this.hasCasAuth = hasCasAuth;
    }

    public boolean getHasGoogleAuth() {
        return hasGoogleAuth;
    }

    public boolean getHasCasAuth() {
        return hasCasAuth;
    }
}
