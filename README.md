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
- `deployApp()` – Validates deployment environments and deploys the application JAR.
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
- Configured application name, version, environment, Java version, and Maven version.

### 4. Actual Application Deployment

- Implemented environment validation for DEV, QA, and PROD.
- Defined the deployment directory: `/home/user/apps/maven-practice`.
- Used `mkdir -p` to create the deployment directory.
- Used `cp` to copy the executable Maven JAR from the Jenkins workspace.
- Implemented `set -e` for command failure handling.
- Used `ls -lh` to verify the deployed artifact.
- Added a deployment success message.
- Integrated the deployment function into the main Jenkins pipeline.
- Verified actual deployment through Jenkins build #53.
- Confirmed the deployed JAR executes successfully.

## Deployment Process

1. Jenkins pipeline builds the Maven application.
2. Unit tests are executed.
3. Maven packages the application into an executable JAR.
4. Build artifacts are transferred using Jenkins Stash and Unstash.
5. Artifacts are archived with fingerprinting.
6. The shared library deployment function validates the selected environment.
7. The executable JAR is copied to the deployment directory.
8. The deployed artifact is verified.

## Jenkins Configuration

- Global Library Name: `jenkins-shared-library`
- Default Version: `main`
- SCM: Git
