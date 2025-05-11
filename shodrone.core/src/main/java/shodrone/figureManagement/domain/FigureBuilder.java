package shodrone.figureManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class FigureBuilder implements DomainFactory<Figure> {
    private FigureName name;
    private FigureDescription description;
    private Set<FigureKeyword> keywords = new HashSet<>();
    private FigureExclusivityStatus exclusivityStatus;


    /**
     * Adds a set of keyword strings to the figure.
     *
     * @param keywords the set of keyword strings
     * @return the current {@code FigureBuilder} instance
     */
    public FigureBuilder withKeywords(Set<String> keywords) {
        Preconditions.nonNull(keywords);

        for (String keyword: keywords){
            this.keywords.add(new FigureKeyword(keyword));
        }
        return this;
    }

    /**
     * Sets the figure's name from a raw string.
     *
     * @param name the figure's name as a string
     * @return the current {@code FigureBuilder} instance
     */
    public FigureBuilder withName(String name) {
        Preconditions.nonNull(name);
        this.name = FigureName.valueOf(name);
        return this;
    }

    /**
     * Sets the figure's description from a raw string.
     *
     * @param description the figure's description as a string
     * @return the current {@code FigureBuilder} instance
     */
    public FigureBuilder withDescription(String description) {
        Preconditions.nonNull(description);
        this.description = FigureDescription.valueOf(description);
        return this;
    }

    /**
     * Sets the figure's exclusivity status with the start and end date
     *
     * @param status the figure's status as a string, or public or private
     * @param endDate the figure's exclusivity period endDate
     * @return the current {@code FigureBuilder} instance
     */
    public FigureBuilder withExclusivityStatus(String status, String endDate) {


        if (status.equals("Public")) {
            exclusivityStatus = FigureExclusivityStatus.valueOf(null, null);
            return this;

        } else {
            //Current Date
            Calendar now = Calendar.getInstance();

            if (endDate == null) {
                exclusivityStatus = FigureExclusivityStatus.valueOf(now, null);
                return this;
            } else {

                //EndDate of exclusivity period
                String[] parts = endDate.split("/");

                int d = Integer.parseInt(parts[0]);
                int m = Integer.parseInt(parts[1]) - 1; // 0 - Jan
                int y = Integer.parseInt(parts[2]);

                Calendar endDateCalendar = Calendar.getInstance();
                endDateCalendar.set(Calendar.YEAR, y);
                endDateCalendar.set(Calendar.MONTH, m);
                endDateCalendar.set(Calendar.DAY_OF_MONTH, d);

                exclusivityStatus = FigureExclusivityStatus.valueOf(now, endDateCalendar);
                return this;
            }

        }
    }

    /**
     * Builds a {@link Figure} instance using the provided builder fields.
     *
     * @return a new {@code Figure} instance
     */
    @Override
    public Figure build() {
        return new Figure(this.name, this.description, this.exclusivityStatus, this.keywords);
    }
}