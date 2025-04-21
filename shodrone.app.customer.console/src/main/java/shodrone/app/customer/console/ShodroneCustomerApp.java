/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package shodrone.app.customer.console;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.pubsub.EventDispatcher;
import shodrone.app.common.console.ShodroneBaseApplication;
import shodrone.app.common.console.presentation.authz.LoginUI;
import shodrone.app.customer.console.presentation.MainMenu;
import shodrone.infrastructure.authz.AuthenticationCredentialHandler;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.ShodronePasswordPolicy;
import shodrone.userManagement.ShodroneRoles;

/**
 * @author Paulo Gandra Sousa
 */
public class ShodroneCustomerApp extends ShodroneBaseApplication {

    /**
     * Empty constructor is private to avoid instantiation of this class.
     */
    private ShodroneCustomerApp() {}

    /**
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        new ShodroneCustomerApp().run(args);
    }

    @Override
    protected void doMain(String[] args) {
        // Log in to the application
        final boolean authenticated = new LoginUI(new AuthenticationCredentialHandler(), ShodroneRoles.CUSTOMER).show();

        // Go to the main menu
        if (authenticated) {
            final var menu = new MainMenu();
            menu.mainLoop();
        }
    }

    @Override
    protected String appTitle() {
        return "Shodrone App";
    }

    @Override
    protected String appGoodbye() {
        return "Thank you for using 'Shodrone App'";
    }

    @Override
    protected void configureAuthz() {
        AuthzRegistry.configure(PersistenceContext.repositories().users(), new ShodronePasswordPolicy(),
                new PlainTextEncoder());
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doSetupEventHandlers(final EventDispatcher dispatcher) {
        /*dispatcher.subscribe(new NewUserRegisteredFromSignupWatchDog(), NewUserRegisteredFromSignupEvent.class);
        dispatcher.subscribe(new SignupAcceptedWatchDog(), SignupAcceptedEvent.class);
        dispatcher.subscribe(new MealBookedWatchDog(), BookedEvent.class);*/
    }
}
