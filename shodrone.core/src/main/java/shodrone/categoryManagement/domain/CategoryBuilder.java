package shodrone.categoryManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;

import java.util.Calendar;

public class CategoryBuilder implements DomainFactory<Category> {
    private CategoryName name;
    private CategoryDescription description;
    private Calendar creationDate;

    /**
     * Sets the category's name from a raw string.
     *
     * @param name the category's name as a string
     * @return the current {@code CategoryBuilder} instance
     */
    public CategoryBuilder withName(String name) {
        this.name = CategoryName.valueOf(name);
        return this;
    }

    /**
     * Sets the category's name from a {@link CategoryName} object.
     *
     * @param name the {@code CategoryName} object
     * @return the current {@code CategoryBuilder} instance
     */
    public CategoryBuilder withName(CategoryName name) {
        Preconditions.nonNull(name);
        this.name = name;
        return this;
    }

    /**
     * Sets the category's description from a raw string.
     *
     * @param description the category's description as a string
     * @return the current {@code CategoryBuilder} instance
     */
    public CategoryBuilder withDescription(String description) {
        this.description = CategoryDescription.valueOf(description);
        return this;
    }

    /**
     * Sets the category's description from an {@link CategoryDescription} object.
     *
     * @param description the {@code CategoryDescription} object
     * @return the current {@code CategoryBuilder} instance
     */
    public CategoryBuilder withDescription(CategoryDescription description) {
        Preconditions.nonNull(description);
        this.description = description;
        return this;
    }

    /**
     * Sets the category's creation date from an {@link java.util.Calendar} object.
     *
     * @param creationDate the {@code Calendar} object
     * @return the current {@code CategoryBuilder} instance
     */
    public CategoryBuilder withCreationDate(Calendar creationDate) {
        Preconditions.nonNull(creationDate);
        this.creationDate = creationDate;
        return this;
    }

    /**
     * Builds a {@link Category} instance using the provided builder fields.
     *
     * @return a new {@code Category} instance.
     */
    @Override
    public Category build() {
        return new Category(this.name, this.description, this.creationDate);
    }
}
