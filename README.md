# Jenkins Shared Library

A reusable Jenkins Shared Library containing common pipeline functions, Groovy classes, and application configuration resources.

## Project Structure

```text
jenkins-shared-library/
├── src/
│   └── com/
│       └── devops/
│           └── BuildHelper.groovy
├── vars/
│   ├── buildApp.groovy
│   ├── testApp.groovy
│   ├── deployApp.groovy
│   └── loadAppConfig.groovy
└── resources/
    └── com/
        └── devops/
            └── app-config.json
```

## Implemented Features

### 1. Reusable Pipeline Functions

- `buildApp()` – Builds the Maven application.
- `testApp()` – Executes Maven tests.
- `deployApp()` – Handles deployment with environment validation.
- `loadAppConfig()` – Loads application configuration from a JSON resource.

### 2. Groovy Classes

- Created `BuildHelper.groovy` under `src/com/devops/`.
- Implemented application name and version methods.
- Made the class serializable for Jenkins Pipeline compatibility.

### 3. Resource-Based Configuration

- Created `resources/com/devops/app-config.json`.
- Stored application configuration outside the Jenkinsfile.
- Used Jenkins `libraryResource()` to load the JSON resource.
- Used Groovy `JsonSlurper` to parse the JSON configuration.

## Day 14 – December 24, 2026: Jenkins Shared Library Resources

1. Created `resources/com/devops/app-config.json`.
2. Added application details:
   - Application Name: `maven-practice`
   - Application Version: `1.0`
   - Environment: `DEV`
   - Java Version: `21`
   - Maven Version: `3.8.7`
3. Created `vars/loadAppConfig.groovy`.
4. Used `libraryResource()` to load the JSON configuration.
5. Parsed the JSON using `JsonSlurper`.
6. Integrated `loadAppConfig()` into the main Jenkins pipeline.
7. Validated the implementation through Jenkins build #45.

### Validation Result

- Shared Library loaded successfully.
- Application configuration loaded successfully.
- Maven build successful.
- All 3 unit tests passed.
- DEV deployment successful.
- Jenkins pipeline result: **SUCCESS**.

## Jenkins Configuration

- Global Library Name: `jenkins-shared-library`
- Default Version: `main`
- SCM: Git
