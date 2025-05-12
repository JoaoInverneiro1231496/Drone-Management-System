package shodrone.app.backoffice.console.presentation.figures;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.app.common.console.util.InputValidation;
import shodrone.figureManagement.application.RegisterFigureController;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class RegisterFigureUI extends AbstractUI {

    private final RegisterFigureController controller = new RegisterFigureController();

    private static final Pattern VALID_CHOICE = Pattern.compile("^[12]$");
    private static final Pattern VALID_DATE = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$");


    @Override
    protected boolean doShow() {

        // Figure's information
        System.out.println("Please provide the Figure's information.");


        // Figure's information: name
        final String name = Console.readLine("Name:");

        // Figure's information: description
        final String description = Console.readLine("Description:");


        //INSERIR AQUI CLIENTE

        // Figure's information: Exclusivity Status
        String option = InputValidation.getValidStringInput("Exclusivity Status:\n1 - Public\n2 - Private",
                choice -> VALID_CHOICE.matcher(choice).matches(),
                () -> "Invalid Choice");


        String status = "Public";

        String endDate = null;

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


        // Figure's information: Keywords
        boolean bool = true;
        String keyword = "";
        Set<String> keywords = new HashSet<String>();
        while (bool){
            keyword = Console.readLine("Keyword (0 to stop):");

            if (!keyword.equals("0")){
                keywords.add(keyword);
            } else {
                if (keywords.isEmpty()) System.out.println("Give at least one keyword."); else bool = false;
            }
        }


        // Confirmation
        System.out.println("\n\nFigure's information:");
        showFigureInformation(name, description, status, endDate, keywords);

        boolean confirm = Console.readBoolean("Do you want to create the figure? (y/n)");

        // Create Figure
        if(confirm) {
            boolean createFigure = controller.registerFigure(name, description, status, endDate, keywords);
            if(!createFigure) {
                System.out.println("Something went wrong while registering the figure!");
                return false;
            }

            System.out.println("Figure was successfully registered!");
        }

        return false;
    }

    /**
     * Displays the given figure's details.
     */
    private void showFigureInformation(String name, String description, String status, String endDate, Set<String> keywords) {
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        if (status.equals("Private")) {
            System.out.println("Start Date: " + Calendar.getInstance().getTime());
            if (endDate != null) {
                System.out.println("End Date: " + endDate);
            } else {
                System.out.println("End Date: Lifetime");
            }
        }

        String keywordsstr = "Keyword(s): ";
        for (String keyword : keywords) {
            keywordsstr += keyword + " ";
        }

        System.out.println(keywordsstr);

    }

    @Override
    public String headline() {
        return "Create Figure";
    }
}
