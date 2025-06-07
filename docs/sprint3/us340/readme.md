# US 340 - DSL Plugin

## 1. Context

The client has requested a feature that enables the deployment and configuration of a plugin to analyze a figure's high-level description.

## 2. Requirements

**US340** As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure high-level description.

- Enable Drone Tech users to upload and configure a DSL plugin for system use.

**Client Specifications:**

> **Question:** Boa noite, o sistema apenas suporta um plugin para a DSL?
> 
> > **Answer:** Precisa de um plugin para cada versão da DSL

**Acceptance Criteria:**

- **US340.1** The plugin file name must conform to a valid format.
- **US340.2** Each DSL version must have an associated DSL plugin.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as only authenticated and authorized Drone Techs can configure the plugin.

## 3. Analysis

The team decided that when a DSL plugin is registered, its associated DSL version must also be recorded in the system.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![Class Diagram](class%20diagram.svg)

### 4.3. Applied Patterns

- Aggregate
- Entity
- Value Object
- Service
- MVC
- Layered Architecture
- Factory

### 4.4. Acceptance Tests

**Test 1:** Verifies that a valid plugin file name is accepted.

**Refers to Acceptance Criteria:** US340.1

````java
@Test
void valueOfAcceptsValidFileName() {
    PluginFileName fileName = PluginFileName.valueOf("valid.g4");
    assertEquals("valid.g4", fileName.toString());
}
````

**Test 2:** Verifies that a valid DSL version is accepted.

````java
@Test
void valueOfAcceptsValidVersion() {
    Version version = Version.valueOf("1.0.0");
    assertEquals("1.0.0", version.toString());
}
````

**Test 3:** Verifies that an invalid DSL version throws an exception.

````java
@Test
void makeDSLVersionThrowsWhenVersionIsInvalid() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("Invalid", "plugin.g4"));
}
````

**Test 4:** Verifies that an invalid plugin file name throws an exception.

**Refers to Acceptance Criteria:** US340.1

````java
@Test
void makeDSLVersionThrowsWhenPluginIsInvalid() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0", "Invalid"));
}
````

**Test 5:** Verifies that a version string missing version parts throws an exception.

````java
@Test
void makeDSLVersionThrowsWhenVersionIsMissingParts() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0", "plugin.g4"));
}
````

**Test 6:** Verifies that a version string with extra version parts throws an exception.

````java
@Test
void makeDSLVersionThrowsWhenVersionHasExtraParts() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0.0", "plugin.g4"));
}
````

**Test 7:** Verifies that a null DSL version string throws an exception.

**Refers to Acceptance Criteria:** US340.2

````java
@Test
void makeDSLVersionThrowsOnNullVersion() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion(null, "plugin.g4"));
}
````

**Test 8:** Verifies that a null plugin file name throws an exception.

**Refers to Acceptance Criteria:** US340.2

````java
@Test
void makeDSLVersionThrowsOnNullPlugin() {
    assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0", null));
}
````

## 5. Implementation

**RegisterDSLController:**

```java
public class RegisterDSLController {
    private final AuthorizationService authz;
    private final DSLVersionService versionService;
    
    public RegisterDSLController() {
        this.authz = AuthzRegistry.authorizationService();
        DSLVersionRepository versionRepository = PersistenceContext.repositories().dslVersions();
        this.versionService = new DSLVersionService(versionRepository);
    }
    
    public boolean registerDSL(String version, String plugin) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try {
            versionService.registerDSL(version, plugin);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
```

**DSLVersionService:**

```java
public class DSLVersionService {
    private final DSLVersionRepository versionRepository;
    
    public DSLVersionService(DSLVersionRepository repository) {
        this.versionRepository = repository;
    }
    
    public DSLVersion registerDSL(String version, String plugin) {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion(version, plugin);
        return this.versionRepository.save(dslVersion);
    }
}
```

**DSLVersionFactory:**

```java
public class DSLVersionFactory {

    public static DSLVersion makeDSLVersion(String version, String plugin) {
        Version versionObj = Version.valueOf(version);
        PluginFileName pluginFileName = PluginFileName.valueOf(plugin);

        DSLPlugin dslPlugin = new DSLPlugin(pluginFileName);
        return new DSLVersion(versionObj, dslPlugin);
    }
}
```

**DSLVersion:**

```java
@Entity
@Table(
        name = "T_DSLVERSION"
)
public class DSLVersion implements AggregateRoot<Long> {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Version version;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, optional = false)
    private DSLPlugin plugin;

    @jakarta.persistence.Version
    private Long versionConcurrency;

    public DSLVersion(Version version, DSLPlugin plugin) {
        Preconditions.noneNull(version, plugin);
        this.version = version;
        this.plugin = plugin;
    }

    protected DSLVersion() {
        // for ORM only
    }
    
    public String version() {
        return this.version.toString();
    }

    public String pluginFile() {
        return this.plugin.fileName();
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
```

**DSLPlugin:**

```java
@Entity
@Table(
        name = "T_DSLPLUGIN"
)
public class DSLPlugin implements DomainEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private PluginFileName fileName;

    @jakarta.persistence.Version
    private Long versionConcurrency;

    public DSLPlugin(PluginFileName pluginFile) {
        Preconditions.noneNull(pluginFile);
        this.fileName = pluginFile;
    }

    protected DSLPlugin() {
        // for ORM only
    }

    public String fileName() {
        return this.fileName.toString();
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
```

### Main Commits:

> **03/06/2025 21:25** feat: Added the DSL version to the domain
>
> Added the DSL version entity to the domain
> 
> - Created the version value object for the `DSLVersion` entity.
> - Added the `DSLVersion` entity to the domain layer.
> - Created `DSLVersionFactory` to handle `DSLVersion` instantiation.

> **03/06/2025 22:19** feat: Updated the domain layer for us340
>
> Added the DSL plugin entity to the domain
>
> - Created the `PluginFileName` value object for various plugin entities.
> - Added the `DSLPlugin` entity to the domain layer.
> - Created `DSLPluginFactory` to handle `DSLPlugin` instantiation.

> **06/06/2025 22:48** feat: Updated the domain layer of us340
>
> Updated all the domain layer due to teacher's instructions.
>
> - Updated the `DSLPlugin` and `DSLVersion` entities.
> - Changed how the entities associate with each-other.
> - Deleted the `DSLPluginFactory`.

> **06/06/2025 23:48** feat: Updated the application layer for us340
>
> Updated all the application layer due to teacher's instructions.
>
> - Rearranged the services.
> - Updated the repositories.

> **06/06/2025 23:49** feat: Updated the presentation layer for us340
>
> Updated the presentation layer to support DSL version and plugin registration in the system.

## 6. Integration/Demonstration


![Demonstration.png](demonstration.png)


## 7. Observations

None.