/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package shodrone.app.backoffice.console.presentation;

import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import shodrone.app.backoffice.console.presentation.authz.ListUsersUI;
import shodrone.app.backoffice.console.presentation.authz.RegisterUserUI;
import shodrone.app.backoffice.console.presentation.authz.UpdateUserStatusUI;
import shodrone.app.backoffice.console.presentation.categories.AddCategoryUI;
import shodrone.app.backoffice.console.presentation.categories.EditCategoryUI;
import shodrone.app.backoffice.console.presentation.categories.ListCategoriesUI;
import shodrone.app.backoffice.console.presentation.categories.ToggleCategoryStatusUI;
import shodrone.app.backoffice.console.presentation.customers.RegisterCustomerUI;
import shodrone.app.backoffice.console.presentation.droneModels.RegisterDroneModelUI;
import shodrone.app.backoffice.console.presentation.drones.RegisterDroneUI;
import shodrone.app.backoffice.console.presentation.dsl.GenerateShowFileUI;
import shodrone.app.backoffice.console.presentation.dsl.RegisterDSLUI;
import shodrone.app.backoffice.console.presentation.figures.CatalogUI;
import shodrone.app.backoffice.console.presentation.figures.DecommissionFigureUI;
import shodrone.app.backoffice.console.presentation.figures.RegisterFigureUI;
import shodrone.app.backoffice.console.presentation.showProposals.*;
import shodrone.app.backoffice.console.presentation.showProposalTemplates.RegisterShowProposalTemplateUI;
import shodrone.app.backoffice.console.presentation.showProposals.AddDronesUI;
import shodrone.app.backoffice.console.presentation.showProposals.AddFigureToProposalUI;
import shodrone.app.backoffice.console.presentation.showProposals.AddVideoUI;
import shodrone.app.backoffice.console.presentation.showProposals.RegisterProposalUI;
import shodrone.app.backoffice.console.presentation.showRequests.EditShowRequestUI;
import shodrone.app.backoffice.console.presentation.showRequests.ListShowRequestUI;
import shodrone.app.backoffice.console.presentation.showRequests.RegisterShowRequestUI;
import shodrone.app.common.console.presentation.authz.MyUserMenu;
import shodrone.figureManagement.application.RegisterFigureController;
import shodrone.infrastructure.Application;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * @author Paulo Gandra Sousa
 */
public class MainMenu extends AbstractUI {

    private static final String SEPARATOR_LABEL = "--------------";

    // The menu options
    private static final int EXIT_OPTION = 0;

    // The authorization service
    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public boolean show() {

        // Check if the system user is a customer
        if(!authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.POWER_USER) && authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CUSTOMER)){
            System.out.println("You do not have permission to access this application");
            authz.clearSession();
        }

        // Check if the user is logged in
        if(!authz.hasSession()) return true;

        drawFormTitle();
        return doShow();
    }

    /**
     * @return true if the user selected the exit option
     */
    @Override
    protected boolean doShow() {
        final Menu menu = buildMainMenu();
        final MenuRenderer renderer;

        if (Application.settings().isMenuLayoutHorizontal()) {
            renderer = new HorizontalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        } else {
            renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        }
        return renderer.render();
    }

    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();

        // Attributes the option values for the main menu
        int menuOption = 0;

        // System user menu
        final Menu myUserMenu = new MyUserMenu();
        mainMenu.addSubMenu(++menuOption, myUserMenu);

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        // The menu for the administrator
        if(authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.ADMIN, ShodroneRoles.POWER_USER)){
            final Menu adminMenu = buildAdminMenu();
            mainMenu.addSubMenu(++menuOption, adminMenu);
        }

        // The menu for the CRM manager
        if(authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_MANAGER, ShodroneRoles.POWER_USER)){
            final Menu managerMenu = buildCRMManagerMenu();
            mainMenu.addSubMenu(++menuOption, managerMenu);
        }

        // The menu for the CRM collaborator
        if(authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.POWER_USER)){
            final Menu collaboratorMenu = buildCRMCollaboratorMenu();
            mainMenu.addSubMenu(++menuOption, collaboratorMenu);
        }

        // The menu for the Show Designer
        if(authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER)){
            final Menu showDesignerMenu = buildShowDesignerMenu();
            mainMenu.addSubMenu(++menuOption, showDesignerMenu);
        }

        if(authz.isAuthenticatedUserAuthorizedTo(ShodroneRoles.DRONE_TECH, ShodroneRoles.POWER_USER)){
            final Menu droneTechMenu = buildDroneTechMenu();
            mainMenu.addSubMenu(++menuOption, droneTechMenu);
        }


        /*
         * Add role-specific menus here.
         * Each role should be checked using "authz.isAuthenticatedUserAuthorizedTo(Role...)".
         * If authorized, add a submenu with the corresponding OPTION and menu items.
         */

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        mainMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Bye, Bye"));

        return mainMenu;
    }

    @Override
    public String headline() {
        return authz.session().map(s -> "Shodrone [ " + s.authenticatedUser().identity() + " ]")
                .orElse("Shodrone [ ==Anonymous== ]");
    }

    private Menu buildAdminMenu(){
        final Menu adminMenu = new Menu("Administrator >");

        // Attributes the option values for the admin menu
        int menuOption = 0;

        adminMenu.addItem(++menuOption, "Register User", new RegisterUserUI()::show);
        adminMenu.addItem(++menuOption, "Update User Status", new UpdateUserStatusUI()::show);
        adminMenu.addItem(++menuOption, "List Users", new ListUsersUI()::show);
        adminMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving Admin Menu..."));

        return adminMenu;
    }

    private Menu buildCRMManagerMenu(){
        final Menu adminMenu = new Menu("CRM Manager >");

        // Attributes the option values for the CRM manager menu
        int menuOption = 0;

        adminMenu.addItem(++menuOption, "Register Template", new RegisterShowProposalTemplateUI()::show);
        adminMenu.addItem(++menuOption, "Generate Show Proposal Document", new GenerateShowProposalDocumentUI()::show);
        adminMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving CRM Manager Menu..."));

        return adminMenu;
    }


    private Menu buildCRMCollaboratorMenu(){
        final Menu collaboratorMenu = new Menu("CRM Collaborator >");

        // Attributes the option values for the CRM menu
        int menuOption = 0;

        collaboratorMenu.addItem(++menuOption, "Register Customer", new RegisterCustomerUI()::show);
        collaboratorMenu.addItem(++menuOption, "Register Show Request", new RegisterShowRequestUI()::show);
        collaboratorMenu.addItem(++menuOption, "List Show Request", new ListShowRequestUI()::show);
        collaboratorMenu.addItem(++menuOption, "Edit Show Request", new EditShowRequestUI()::show);
        collaboratorMenu.addItem(++menuOption, "Figure Catalog", new CatalogUI()::show);
        collaboratorMenu.addItem(++menuOption, "Decommission Figure(s)", new DecommissionFigureUI()::show);
        collaboratorMenu.addItem(++menuOption, "Create Show Proposal", new RegisterProposalUI()::show);
        collaboratorMenu.addItem(++menuOption, "Add a Figure to a Show Proposal", new AddFigureToProposalUI()::show);
        collaboratorMenu.addItem(++menuOption, "Add Video Link to Show Proposal", new AddVideoUI()::show);
        collaboratorMenu.addItem(++menuOption, "Add Drone to Proposal", new AddDronesUI()::show);
        collaboratorMenu.addItem(++menuOption, "Send a Show Proposal", new SendShowProposalUI()::show);
        collaboratorMenu.addItem(++menuOption, "Accept a Show Proposal", new AcceptProposalUI()::show);
        collaboratorMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving CRM Collaborator Menu..."));

        return collaboratorMenu;
    }


    private Menu buildShowDesignerMenu(){
        final Menu designerMenu = new Menu("Show Designer >");

        // Attributes the option values for the Show Designer menu
        int menuOption = 0;

        designerMenu.addItem(++menuOption, "Create Figure", new RegisterFigureUI()::show);
        designerMenu.addItem(++menuOption, "Add Category", new AddCategoryUI()::show);
        designerMenu.addItem(++menuOption, "Edit Category", new EditCategoryUI()::show);
        designerMenu.addItem(++menuOption, "List Categories", new ListCategoriesUI()::show);
        designerMenu.addItem(++menuOption, "Toggle Category Status", new ToggleCategoryStatusUI()::show);
        designerMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving Show Designer Menu..."));

        return designerMenu;
    }

    private Menu buildDroneTechMenu(){
        final Menu droneTechMenu = new Menu("Drone Tech >");

        int menuOption = 0;

        droneTechMenu.addItem(++menuOption, "Register Drone Model", new RegisterDroneModelUI()::show);
        droneTechMenu.addItem(++menuOption, "Register Drone", new RegisterDroneUI()::show);
        droneTechMenu.addItem(++menuOption, "Register DSL", new RegisterDSLUI()::show);
        droneTechMenu.addItem(++menuOption, "Generate Show File", new GenerateShowFileUI()::show);
        droneTechMenu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving Drone Tech Menu..."));

        return droneTechMenu;
    }
}
