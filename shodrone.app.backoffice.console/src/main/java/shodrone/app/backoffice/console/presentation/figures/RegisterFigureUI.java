package shodrone.app.backoffice.console.presentation.figures;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.dslManagement.application.DSLVersionPrinter;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.app.backoffice.console.presentation.categories.SelectCategoriesUI;
import shodrone.app.common.console.util.InputValidation;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.figureManagement.application.RegisterFigureController;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class RegisterFigureUI extends AbstractUI {

    private final RegisterFigureController controller = new RegisterFigureController();
    private final SelectCategoriesUI selectCategoriesUI = new SelectCategoriesUI();

    private static final Pattern VALID_CHOICE = Pattern.compile("^[12]$");
    private static final Pattern VALID_DATE = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$");
    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.txt");

    @Override
    protected boolean doShow() {

        if(!controller.getVersions().iterator().hasNext()){
            System.out.println("DSL Version is not registered in the system. Figure registration cannot proceed. Register DSL Version first.");
            return false;
        }

        // Figure's information ----------------------

        System.out.println("Please provide the Figure's information:\n");

        boolean hasCostumer = Console.readBoolean("Was this figure requested by a Costumer? (y/n)");
        Customer customer = null;
        String status = "Public";
        String endDate = null;

        // Figure's information: costumer and exclusivity
        if(hasCostumer){

            // Figure's information: costumer
            customer = showCustomers();
            
            if(customer != null){
                // Figure's information: Exclusivity Status
                String option = InputValidation.getValidStringInput("Exclusivity Status:\n1 - Public\n2 - Private",
                        choice -> VALID_CHOICE.matcher(choice).matches(),
                        () -> "Invalid Choice");

                if (option.equals("2")) {
                    status = "Private";
                    option = InputValidation.getValidStringInput("Exclusivity Status: Private\n1 - Lifetime\n2 - Define exclusivity period end date",
                            choice -> VALID_CHOICE.matcher(choice).matches(),
                            () -> "Invalid Choice");

                    if (option.equals("2")) {

                        endDate = InputValidation.getValidStringInput("Exclusivity Period End Date (DD/MM/YYYY):",
                                date -> VALID_DATE.matcher(date).matches(),
                                () -> "Invalid Date: use DD/MM/YYYY");
                    }

                }

            } else {
                System.out.println("No Costumers registered in the system. Figure registration will proceed without Costumer reference.");
            }

            
        }

        // Figure's information: name
        final String name = Console.readLine("\nName:");

        // Figure's information: description
        final String description = Console.readLine("\nDescription:");

        // Figure's information: Keywords
        final Set<String> keywords = requestKeywords();

        // Figure's information: Categories
        final Set<Category> categories = requestCategories();

        // Figure's information: Current Show Designer
        final SystemUser systemUser = controller.getCurrentSystemUser();

        // Figure's information: DSL File Name
        final String dsl = InputValidation.getValidStringInput("\nDSL file name: ", inputFile -> VALID_FILE_NAME_PATTERN.matcher(inputFile).matches(),
                () -> "Invalid description file format. It should be .txt" );

        // Figure's information: DSL Version
        DSLVersion version = requestVersions();



        // Confirmation ----------------------

        System.out.println("\n\nFigure's information\n");
        showFigureInformation(name, description, status, endDate, keywords, categories, customer, systemUser, dsl, version);

        boolean confirm = Console.readBoolean("Do you want to create the figure? (y/n)");



        // Create Figure ----------------------

        if(confirm) {

            boolean createFigure = controller.registerFigure(name, description, status, endDate, keywords, categories, customer, systemUser, dsl, version);

            if(!createFigure) {
                System.out.println("\u001B[31mSomething went wrong while registering the figure!\u001B[0m");
                return false;
            }

            System.out.println("\u001B[32mFigure was successfully registered!\u001B[0m");
        }

        return false;
    }

    /**
     * Displays a list of available customers and prompts the user to select one.
     *
     * @return the selected {@link Customer}
     */
    private Set<String> requestKeywords(){
        boolean bool = true;
        Set<String> keywords = new HashSet<String>();

        System.out.println("\n");

        while (bool){
            String keyword = Console.readLine("Keyword (0 to stop):");

            if (!keyword.equals("0")){
                keywords.add(keyword);
            } else {
                if (keywords.isEmpty()) System.out.println("Give at least one keyword."); else bool = false;
            }
        }

        return keywords;
    }


    private Set<Category> requestCategories(){
        return selectCategoriesUI.selectMoreThanOneFromCategoryCatalog();
    }


    /**
     * Displays a list of available customers and prompts the user to select one.
     *
     * @return the selected {@link Customer}
     */
    private Customer showCustomers(){
        Iterable<Customer> costumers =  controller.getListOfCustomers();
        
        if(costumers.iterator().hasNext()){
            
            SelectWidget<Customer> selectWidget = new SelectWidget<>("Select a Customer:", controller.getListOfCustomers(), new CustomerPrinter());
            Customer selected;

            do{
                selectWidget.show();
                selected = selectWidget.selectedElement();

                if(selected == null) System.out.println("Select a Customer first.");
            }while(selected == null);

            return selected;
            
        } else {
            return null;
        }
    }

    /**
     * Displays a list of DSL versions for user selection.
     *
     * @return the selected {@link DSLVersion}, or null if none selected
     */
    private DSLVersion requestVersions() {
        Iterable<DSLVersion> dslVersions = controller.getVersions();
        SelectWidget<DSLVersion> selectWidget = new SelectWidget<>("", dslVersions, new DSLVersionPrinter());
        DSLVersion version;

        do{
            // Check if there are versions
            if(!dslVersions.iterator().hasNext()) {
                System.out.println("There are currently no version in the system associated to a plugin.");
                return null;
            }

            System.out.printf("%s\n%s", "Select a DSL Version:", "#  Version");
            selectWidget.show();

            version = selectWidget.selectedElement();

            if(version == null && selectWidget.selectedOption() != 0) {
                System.out.println("\nNo version has been selected.");
            }

        } while (version == null && selectWidget.selectedOption() != 0);

        return version;

    }

    /**
     * Displays the given figure's details.
     */
    private void showFigureInformation(String name, String description, String status, String endDate, Set<String> keywords, Set<Category> categories, Customer customer, SystemUser showDesigner, String dsl, DSLVersion version) {
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        if (customer != null){
            System.out.println("Customer: " + customer.name().toString());
        }
        System.out.println("Exclusivity Status: " + status);
        if (status.equals("Private")) {
            if (endDate != null) {
                System.out.println("End Date (Exclusivity Status): " + endDate);
            } else {
                System.out.println("End Date (Exclusivity Status): Lifetime");
            }
        }

        String keywordsStr = "Keyword(s): ";
        for (String keyword : keywords) {
            keywordsStr += keyword + " ";
        }

        System.out.println(keywordsStr);

        String categoriesStr = "Category: ";
        for (Category category : categories) {
            categoriesStr += category.name() + " ";
        }

        System.out.println(categoriesStr);

        System.out.println("DSL File Name: " + dsl);

        System.out.println("DSL Version: " + version.version());

        System.out.println("Created by: " + showDesigner.name().toString());

    }

    @Override
    public String headline() {
        return "Create Figure";
    }
}
