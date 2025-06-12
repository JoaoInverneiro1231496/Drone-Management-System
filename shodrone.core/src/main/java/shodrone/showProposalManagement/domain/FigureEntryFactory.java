package shodrone.showProposalManagement.domain;

import shodrone.figureManagement.domain.Figure;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.List;

/**
 * Factory class for creating instances of {@link FigureEntry}
 *
 * This class provides a method to create and return a new {@link FigureEntry} object,
 * ensuring that all necessary components (figure entry and position) are properly instantiated.
 */
public class FigureEntryFactory {

    /**
     * Creates a new instance of {@link FigureEntry} using the provided system user and phone number.
     *
     * @param figure The figure associated with the figure entry.
     * @param position The position of the figure entry.
     * @return A new {@link FigureEntry} instance with the provided figure and position.
     */
    public static FigureEntry makeFigureEntry(Figure figure, int position, List<DroneTypeModel> droneTypeModels) {
        FigurePosition figurePosition = FigurePosition.valueOf(position);
        return new FigureEntry(figure, figurePosition, droneTypeModels);
    }
}
