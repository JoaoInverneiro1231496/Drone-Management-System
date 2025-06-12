package shodrone.app.customer.console.presentation.showProposals;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import org.springframework.data.util.Pair;
import shodrone.showProposalManagement.application.ShowInfoController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

/**
 * UI class responsible for facilitating the retrieval of detailed information
 * of a show. This interface allows a user to:
 */
public class ShowInfoUI extends AbstractUI {
    private final ShowInfoController controller = new ShowInfoController();

    /**
     * Displays the UI flow for displaying the info of a show.
     *
     * @return {@code false} always, as this UI flow does not repeat
     */
    @Override
    protected boolean doShow() {
        Iterable<ShowProposal> shows = controller.getProposals();
        if(!shows.iterator().hasNext()) {
            System.out.println("There are currently no shows.");
            return false;
        }

        // Select a show
        SelectWidget<ShowProposal> selectWidget = new SelectWidget<>("", shows, new ShowProposalPrinter());
        System.out.printf("%s\n%-8s%-10s%-5s%-12s", "Select a Show:", "Status", "Date", "Time", "Duration");
        selectWidget.show();
        ShowProposal show = selectWidget.selectedElement();

        // Display show info
        System.out.println("\nShow Information:");
        displayShowInfo(show);

        return false;
    }

    /**
     * Displays detailed data of the selected show.
     *
     * @param show the show to display
     */
    private void displayShowInfo(ShowProposal show) {
        System.out.println("Location: " + show.address() + ", Altitude of " + show.height() + " meters");
        System.out.println("Date: " + show.date() + " " + show.time());
        System.out.println("Duration: " + show.duration() + " minutes");
        System.out.println("Drone quantity: " + show.droneQtd() + " units");
        System.out.println("Template: " + show.templateName());
        System.out.println("Video link: " + show.video());

        System.out.println("Drone Models:");
        for(Pair<String, Integer> entry : show.modelsWithQuantities()) {
            System.out.println("\t" + entry.getFirst() + " : " + entry.getSecond() + " units");
        }

        System.out.println("Figures:");
        for(Pair<Integer, String> entry : show.figures()) {
            System.out.println("\t" + entry.getFirst() + " : " + entry.getSecond());
        }

        // TODO: Add remaining info
    }

    /**
     * Returns the UI title for this screen.
     *
     * @return a string representing the screen's headline
     */
    @Override
    public String headline() {
        return "Get Show Info";
    }
}
