package shodrone.categoryManagement.application;

import eapli.framework.time.util.CurrentTimeCalendars;
import org.springframework.dao.DuplicateKeyException;
import shodrone.categoryManagement.domain.*;
import shodrone.categoryManagement.repositories.CategoryRepository;

import java.util.ArrayList;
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
        if(categoryNameExists(name)) {
            throw new DuplicateKeyException("Category name already exists");
        }
        Category category = categoryBuilder.withName(name).withDescription(description).withCreationDate(CurrentTimeCalendars.now()).build();
        return categoryRepository.save(category);
    }

    public Category editCategory(Category category, String name, String description) {
        if(categoryNameExists(name)) {
            throw new DuplicateKeyException("Category name already exists");
        }
        if(name != null) {
            CategoryName categoryName = CategoryName.valueOf(name);
            category.editName(categoryName);
        }
        if(description != null) {
            CategoryDescription categoryDescription = CategoryDescription.valueOf(description);
            category.editDescription(categoryDescription);
        }
        return categoryRepository.save(category);
    }

    public Iterable<Category> getCategoryCatalogue() {
        return categoryRepository.findAll();
    }

    public Category toggleCategoryStatus(Category category) {
        category.toggleStatus(CurrentTimeCalendars.now());
        return categoryRepository.save(category);
    }

    public boolean categoryNameExists(String name) {
        return ((List<Category>) categoryRepository.findAll()).stream()
                .anyMatch(c -> c.name().toString().equalsIgnoreCase(name));
    }

    public List<Category> getActiveCategoryCatalogue() {
        List<Category> filteredCategories = new ArrayList<>();

        for (Category category : categoryRepository.findAll()) {
            if (category.status() == CategoryStatus.ACTIVE) {
                filteredCategories.add(category);
            }
        }

        return filteredCategories;
    }
}
