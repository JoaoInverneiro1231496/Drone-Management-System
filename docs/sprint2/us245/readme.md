# US 245 - Add Figure Category

## 1. Context

The objective of this User Story is to create and add a figure category to the Figure Category Catalogue.
This specific catalogue is a repository containing all figure categories that were previously registered in the system. 
These categories will be used in other User Stories with the purpose of organising and distinguishing the figures registered in the figure catalogue.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 245** - As a Show Designer, I want to add a figure category to the figure category catalogue.

### Specifications:

> * The category name must be unique (not case-sensitive).
>
> 
> * All Figure Categories are defined by a unique name, a description, a status, a date of creation and a date of the previous alteration.
>
> 
> * A Figure Category is created by the Show Designer by providing a name and a description. 
> The status be automatically set to active and the date of creation will be automatically registered by the system.
> The date of previous alteration is only filled in when a category's status is altered. 

**Client Specifications:**

> **Question:** "Em relação às categorias no sistema, gostava de confirmar que tipo de informação considera importante guardar no momento da sua criação. 
> Um nome, uma descrição e um status são suficientes? Se não, então que dados considera importantes guardar?"
>
> > **Answer:** "Um nome, uma descrição e um status são necessários. Quando se activa/desactiva qualquer coisa convém guardar a data da alteração.  
> Isso permite fazer pesquisas no passado com os estados válidos à data. Por isso guardar pelo menos a data de criação e a última alteração de estado parece-me essencial."

**Acceptance Criteria:**

- US245.1 - The Figure Category name cannot have any special characters except for "," and "-" as well as accent marks.
- US245.2 – When created, the Figure Category status is set to "Active", allowing it to be attributed to the figures registered in the system.

**Dependencies/References:**

No dependencies.

## 3. Analysis

This task enables the creation/registration of new Figure Categories.
In order to be created, a Figure Category requires certain information, which can be identified in this excerpt of the domain model:

**Figure Category Aggregate**

![Domain Model](domain%20model%20excerpt.svg)

**System Sequence Diagram**

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![Class Diagram](class%20diagram.svg)

### 4.3 Applied Patterns

- Aggregate
- Entity
- Value Object
- Service
- MVC
- Layered Architecture
- Builder

### 4.4. Acceptance Tests

**Test 1:** Verifies that a `Category` built with the `CategoryBuilder` with the necessary fields is created successfully.

````java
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
````

**Test 2:** Ensures that attempting to build a `Category` without all mandatory fields results in an exception.

````java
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
````

**Test 3:** Validates that a `Category` created using the basic constructor is initialized with the correct values and default status `ACTIVE`.
**Refers to Acceptance Criteria:** US245.2

````java
@Test
void categoryShouldBeCreatedWithBasicConstructor() {
    Category category = new Category(name, description, creationDate);

    assertEquals(name, category.name());
    assertEquals(description, category.description());
    assertEquals(creationDate, category.creationDate());
    assertEquals(CategoryStatus.ACTIVE, category.status());
    assertNull(category.alterationDate());
}
````

**Test 4** Ensures that attempting to build a `Category` with an incorrectly formatted name results in an exception.
````java
@Test
void constructorShouldThrowOnIncorrectFormat() {
    assertThrows(IllegalArgumentException.class, () -> new Category(badName, description, creationDate));
}
````

## 5. Implementation

**AddCategoryController:**

```java
public class AddCategoryController {
    private final AuthorizationService authz;
    private final CategoryManagementService categoryManagementSvc;
    
    public AddCategoryController() {
        CategoryRepository categoryRepository = PersistenceContext.repositories().categories();
        this.authz = AuthzRegistry.authorizationService();
        this.categoryManagementSvc = new CategoryManagementService(new CategoryBuilder(), categoryRepository);
    }

    public boolean addCategory(String name, String description) {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER);

        try{
            // Delegate to the service layer for category creation logic
            categoryManagementSvc.addCategory(name, description);
            return true;
        }catch (IllegalArgumentException | DuplicateKeyException | ConstraintViolationException e){
            System.out.println("Error adding the new category: " + e.getMessage());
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

    public Category addCategory(String name, String description) {
        if(categoryNameExists(name)) {
            throw new DuplicateKeyException("Category name already exists");
        }
        Category category = categoryBuilder.withName(name).withDescription(description).withCreationDate(CurrentTimeCalendars.now()).build();
        return categoryRepository.save(category);
    }

    public boolean categoryNameExists(String name) {
        return ((List<Category>) categoryRepository.findAll()).stream()
                .anyMatch(c -> c.name().toString().equalsIgnoreCase(name));
    }
}
````

**CategoryBuilder:**

```java
public class CategoryBuilder implements DomainFactory<Category> {
    private CategoryName name;
    private CategoryDescription description;
    private Calendar creationDate;
    
    public CategoryBuilder withName(String name) {
        this.name = CategoryName.valueOf(name);
        return this;
    }

    public CategoryBuilder withName(CategoryName name) {
        Preconditions.nonNull(name);
        this.name = name;
        return this;
    }

    public CategoryBuilder withDescription(String description) {
        this.description = CategoryDescription.valueOf(description);
        return this;
    }

    public CategoryBuilder withDescription(CategoryDescription description) {
        Preconditions.nonNull(description);
        this.description = description;
        return this;
    }

    public CategoryBuilder withCreationDate(Calendar creationDate) {
        Preconditions.nonNull(creationDate);
        this.creationDate = creationDate;
        return this;
    }

    @Override
    public Category build() {
        return new Category(this.name, this.description, this.creationDate);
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

> **13/05/2025 17:43** feat: implemented controller class for us245
>
> Developed the application logic for adding a category in the system.
>
> - Added a controller to orchestrate the creation process.

> **14/05/2025 01:55** feat: implemented persistence features for us245, 246, 247 and 248.
> 
> - Implemented a repository and persistence mechanism for `Category`.

> **14/05/2025 16:35** feat: added the UI and updated controller/service classes for us245.
>
> Built the presentation layer to support category registration in the system.

## 6. Integration/Demonstration

- `CategoryManagementService` was introduced to decouple business logic from the controller, delegating responsibilities such as creation and persistence.

![Demonstration](demonstration.png)

## 7. Observations

No observations.