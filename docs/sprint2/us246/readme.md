# US 246 - Edit figure category

## 1. Context

The objective of this User Story is to edit an existing Figure Category from the Figure Category Catalogue.
This specific catalogue is a repository containing all figure categories that were previously registered in the system.
The Figure Categories can be edited to provide a flexible approach to organising and updating categorised Figures.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 246** - As a Show Designer, I want to edit an existing figure category in the figure category catalogue.

### Specifications:

> * A Figure Category can have its name and description edited by the Show Designer, but the name must still be unique. In addition, the status' alteration will be tasked by another user story (US 248).


**Client Specifications:**

> **Question:** "Em relação às categorias no sistema, gostava de confirmar que tipo de informação considera importante guardar no momento da sua criação.
> Um nome, uma descrição e um status são suficientes? Se não, então que dados considera importantes guardar?"
>
> > **Answer:** "Um nome, uma descrição e um status são necessários. Quando se activa/desactiva qualquer coisa convém guardar a data da alteração.  
> Isso permite fazer pesquisas no passado com os estados válidos à data. Por isso guardar pelo menos a data de criação e a última alteração de estado parece-me essencial."

**Acceptance Criteria:**

- US246.1 - The Figure Category name cannot have any special characters except for "," and "-" as well as accent marks.

**Dependencies/References:**

"US245 - Add Figure Category" - this feature is required for there to be existing Figure Categories available for editing.

## 3. Analysis

This feature enables the alteration of existing Figure Categories.
In order to be edited successfully, a new unique name, a new description or both must be provided, as shown in this excerpt of the domain model:

**Figure Category Aggregate**

![Domain Model](domain%20model%20excerpt.svg)

## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2 Class Diagram

![Class Diagram](class%20diagram.svg)

### 4.3. Applied Patterns

### 4.4. Acceptance Tests

Include here the main tests used to validate the functionality. Focus on how they relate to the acceptance criteria. May be automated or manual tests.

**Test 1:** *Verifies that a `CategoryName` with the correct format can be used to edit a `Category`.*

**Refers to Acceptance Criteria:** US246.1

```java
@Test
void editNameShouldSucceed() {
    Category category = new Category(name, description, creationDate);
    category.editName(CategoryName.valueOf("New Name"));

    assertEquals("New Name", category.name().toString());
}
````

**Test 2:** *Ensures that attempting to edit a `Category` with an incorrectly formatted name results in an exception.*

**Refers to Acceptance Criteria:** US246.1

````java
@Test
void editNameShouldThrowOnIncorrectFormat() {
    Category category = new Category(name, description, creationDate);
    assertThrows(IllegalArgumentException.class, () -> category.editName(badName));
}
````
**Test 3:** *Validates that a `Category` description is edited with the correct value.*

````java
@Test
void editDescriptionShouldSucceed() {
    Category category = new Category(name, description, creationDate);
    category.editDescription(CategoryDescription.valueOf("New Description"));

    assertEquals("New Description", category.description().toString());
}
````
## 5. Implementation

**EditCategoryController:**

````java
public class EditCategoryController {
    private final AuthorizationService authz;
    private final CategoryManagementService categoryManagementSvc;

    public EditCategoryController() {
        CategoryRepository categoryRepository = PersistenceContext.repositories().categories();
        this.authz = AuthzRegistry.authorizationService();
        this.categoryManagementSvc = new CategoryManagementService(new CategoryBuilder(), categoryRepository);
    }

    public Iterable<Category> getCategoryCatalogue() {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER);

        return categoryManagementSvc.getCategoryCatalogue();
    }

    public boolean editCategory(Category category, String name, String description) {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER);

        try {
            // Delegate to the service layer for category alteration logic
            categoryManagementSvc.editCategory(category, name, description);
            return true;
        } catch (IllegalArgumentException | DuplicateKeyException | ConstraintViolationException e){
            System.out.println("Error editing the category: " + e.getMessage());
            return false;
        }
    }
}
````

**CategoryManagementService:**

```java
public class CategoryManagementService {
    private final CategoryBuilder categoryBuilder;
    private final CategoryRepository categoryRepository;

    public CategoryManagementService(final CategoryBuilder categoryBuilder, final CategoryRepository categoryRepository) {
        this.categoryBuilder = categoryBuilder;
        this.categoryRepository = categoryRepository;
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

    public boolean categoryNameExists(String name) {
        return ((List<Category>) categoryRepository.findAll()).stream()
                .anyMatch(c -> c.name().toString().equalsIgnoreCase(name));
    }
}
````

**Category:**

```java
@Entity
@Table(
        name = "T_CATEGORY"
)
public class Category implements AggregateRoot<Long> {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "name", nullable = false, unique = true))
    private CategoryName name;

    @Embedded
    private CategoryDescription description;

    @Enumerated(EnumType.STRING)
    private CategoryStatus status;

    @Temporal(TemporalType.DATE)
    private Calendar creationDate;

    @Temporal(TemporalType.DATE)
    private Calendar alterationDate;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<FigureCategory> figureCategories = new HashSet<>();

    private static final Pattern VALID_NAME = Pattern.compile("^[a-zA-ZÀ-ÿ0-9 ,\\-]+");

    public Category(CategoryName name, CategoryDescription description, Calendar creationDate) {
        Preconditions.noneNull(name, description, creationDate);
        if(!VALID_NAME.matcher(name.toString()).matches()) {
            throw new IllegalArgumentException("Invalid name format");
        }
        this.name = name;
        this.description = description;
        this.status = CategoryStatus.ACTIVE;
        this.creationDate = creationDate;
    }

    protected Category() {
        // For ORM only
    }

    public void editName(CategoryName newName) {
        Preconditions.noneNull(newName);
        if(!VALID_NAME.matcher(newName.toString()).matches()) {
            throw new IllegalArgumentException("Invalid name format");
        }
        this.name = newName;
    }

    public void editDescription(CategoryDescription newDescription) {
        Preconditions.noneNull(newDescription);
        this.description = newDescription;
    }
    
    @Override
    public String toString() {
        return name.toString();
    }

    @Override
    public boolean sameAs(Object other) {
        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Category otherCategory = (Category) other;
        return this.name.equals(otherCategory.name);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
````

### Main Commits:

> **13/05/2025 17:43** feat: fully implemented Service and Domain classes for us245, 246, 247 and 248
>
> Defined the core domain entities related to the category.
> Defined the core service entity related to the category.
>
> - Created all necessary value objects for the `Category` entity.
> - Added the `Category` entity to the domain layer.
> - Created `CategoryBuilder` to handle `Category` instantiation.
>
> - Introduced `CategoryManagementService` to manage `Category` entities.

> **13/05/2025 17:44** feat: implemented controller class for us246.
>
> Developed the application logic for editing a category in the system.
>
> - Added a controller to orchestrate the creation process.

> **14/05/2025 01:55** feat: implemented persistence features for us245, 246, 247 and 248.
>
> - Implemented a repository and persistence mechanism for `Category`.

> **14/05/2025 16:36** feat: added the UI and updated controller/service classes for us246.
>
> Built the presentation layer to support category alteration in the system.

## 6. Integration/Demonstration

- `CategoryManagementService` was introduced to decouple business logic from the controller, delegating responsibilities such as creation and persistence.

![Demonstration1](demonstration_1.png)
![Demonstration2](demonstration_2.png)

## 7. Observations

No observations.