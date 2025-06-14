package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.categoryManagement.application.ListCategoriesController;
import shodrone.categoryManagement.domain.Category;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.figureManagement.application.RegisterFigureController;
import shodrone.infrastructure.bootstrapers.util.BootstrapperHelper;

import java.util.Set;

public class FigureBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(FigureBootstrapper.class);
    private static final RegisterFigureController controller = new RegisterFigureController();
    private static final ListCategoriesController categoriesController = new ListCategoriesController();

    @Override
    public boolean execute() {
        DSLVersion version = BootstrapperHelper.getElementByIdentity(controller.getVersions(), 1L);
        Iterable<Category> categories = categoriesController.getCategoryCatalogue();

        register("Solar Dance", "Choreography with circular solar patterns",
                Set.of("sun", "rotation", "circle"),
                Set.of(BootstrapperHelper.getElementByIdentity(categories, 1L), BootstrapperHelper.getElementByIdentity(categories, 2L)),
                "sample_DSL_figure_1.txt", version);

        register("Wave Motion", "Simulates a wave across drones",
                Set.of("wave", "motion", "sine"),
                Set.of(BootstrapperHelper.getElementByIdentity(categories, 3L), BootstrapperHelper.getElementByIdentity(categories, 4L)),
                "sample_DSL_figure_2.txt", version);

        register("Starlight", "Creates a twinkling starfield in the sky",
                Set.of("stars", "night", "sparkle"),
                Set.of(BootstrapperHelper.getElementByIdentity(categories, 4L), BootstrapperHelper.getElementByIdentity(categories, 5L)),
                "sample_DSL_figure_3.txt", version);

        register("Heartbeat Pulse", "Expanding and contracting to represent heartbeat",
                Set.of("pulse", "rhythm", "medical"),
                Set.of(BootstrapperHelper.getElementByIdentity(categories, 6L), BootstrapperHelper.getElementByIdentity(categories, 7L)),
                "sample_DSL_figure_1.txt", version);

        register("Digital Rain", "Inspired by Matrix, falling code effect",
                Set.of("matrix", "code", "cyber"),
                Set.of(BootstrapperHelper.getElementByIdentity(categories, 8L), BootstrapperHelper.getElementByIdentity(categories, 9L)),
                "sample_DSL_figure_2.txt", version);


        return false;
    }

    private void register(
            String name, String description, Set<String> keywords,
            Set<Category> categories, String dsl, DSLVersion version
    ){
        if(!controller.registerFigure(
                name, description, "Public", null, keywords, categories,null,
                controller.getCurrentSystemUser(), dsl, version
        )){
            LOGGER.warn("Assuming {} already exists", "figure");
        }
    }
}