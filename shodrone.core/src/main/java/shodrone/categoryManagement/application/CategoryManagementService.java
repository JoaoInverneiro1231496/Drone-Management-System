package shodrone.categoryManagement.application;

import eapli.framework.time.util.CurrentTimeCalendars;
import shodrone.categoryManagement.domain.*;
import shodrone.categoryManagement.repositories.CategoryRepository;

import java.util.List;

/**
 * Service class responsible for handling the registration and management of Figure Categories.
 *
 * This class delegates the management of ...
 */
public class CategoryManagementService {
    private final CategoryBuilder categoryBuilder;
    private final CategoryRepository categoryRepository;

    /**
     * Constructs the CategoryManagementService with the necessary dependencies.
     *
     * @param categoryBuilder The builder used to assemble the category's data.
     * @param categoryRepository The repository responsible for saving and retrieving categories.
     */
    public CategoryManagementService(final CategoryBuilder categoryBuilder, final CategoryRepository categoryRepository) {
        this.categoryBuilder = categoryBuilder;
        this.categoryRepository = categoryRepository;
    }

    public Category addCategory(String name, String description) {
        Category category = categoryBuilder.withName(name).withDescription(description).withCreationDate(CurrentTimeCalendars.now()).build();
        return categoryRepository.save(category);
    }

    public Category editCategory(Category category, String name, String description) {
        CategoryName categoryName = CategoryName.valueOf(name);
        CategoryDescription categoryDescription = CategoryDescription.valueOf(description);
        if(name == null) {return category.editDescription(categoryDescription);}
        if(description == null) {return category.editName(categoryName);}
        return category.edit(categoryName, categoryDescription);
    }

    public List<Category> getCategoryCatalogue() {
        return (List<Category>) categoryRepository.findAll();
    }

    public String toggleCategoryStatus(Category category) {
        return category.toggleStatus(CurrentTimeCalendars.now());
    }
}
