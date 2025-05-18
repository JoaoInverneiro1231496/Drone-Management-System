package shodrone.categoryManagement;

import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.domain.CategoryBuilder;
import shodrone.categoryManagement.domain.CategoryDescription;
import shodrone.categoryManagement.domain.CategoryName;
import shodrone.customerManagement.domain.*;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoryBuilderTest {
    private String name;
    private String description;
    private Calendar creationDate;

    @BeforeEach
    void setUp() {
        name = "Category Name";
        description = "Category Description";
        creationDate = CurrentTimeCalendars.now();
    }

    @Test
    void buildCategoryWithMinimalFields() {
        Category category = new CategoryBuilder()
                .withName(name)
                .withDescription(description)
                .withCreationDate(creationDate)
                .build();

        assertEquals(CategoryName.valueOf(name), category.name());
        assertEquals(CategoryDescription.valueOf(description), category.description());
        assertEquals(creationDate, category.creationDate());
    }

    @Test
    void buildShouldThrowIfMandatoryFieldsMissing() {
        CategoryBuilder builder = new CategoryBuilder();

        assertThrows(IllegalArgumentException.class, builder::build);

        // Inserting name only
        assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name)
                        .build()
        );

        // Inserting name and description
        assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name)
                        .withDescription(description)
                        .build()
        );
    }

    @Test
    void withNameObject() {
        CategoryName categoryName = CategoryName.valueOf(name);

        Category category = new CategoryBuilder()
                .withName(categoryName)
                .withDescription(description)
                .withCreationDate(creationDate)
                .build();

        assertEquals(categoryName, category.name());
    }

    @Test
    void withNameNullShouldThrow() {
        CategoryBuilder builder = new CategoryBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withName((CategoryName) null));
    }

    @Test
    void withDescriptionObject() {
        CategoryDescription categoryDescription = CategoryDescription.valueOf(description);

        Category category = new CategoryBuilder()
                .withName(name)
                .withDescription(categoryDescription)
                .withCreationDate(creationDate)
                .build();

        assertEquals(categoryDescription, category.description());
    }

    @Test
    void withDescriptionNullShouldThrow() {
        CategoryBuilder builder = new CategoryBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withDescription((CategoryDescription) null));
    }
}
