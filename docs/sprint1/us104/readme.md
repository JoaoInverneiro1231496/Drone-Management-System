# US104 - Continuous Integration Server


The aim of this document is to highlight the group's design decisions for the implementation of workflows with the purpose of continuous integration in the project.

## Context

"US104 - As Project Manager, I want the team to setup a continuous integration server."  
"GitHub Actions/Workflows should be used."

## Requirements

- US104.1 The workflow must build the project with maven.

## Analysis

The aim of the workflow is to manage/enforce a continuous integration environment for the project.  
It sets the standards that the code quality and project requirements must follow and and keep up with at all times.

### Workflow job(s)

This Workflow performs the build job, which will ensure that all artifacts in the project comply with the rules established by the team during testing and design phases.

#### Build
The build job compiles the source code and prepares an executable/deployable artifact.
It is made up of the following steps:
- Checkout repository: Acquires the source code from the repository.
- Set up JDK 11: Configures the Java Development Kit (JDK) version 11 for the environment.
- Build and test with Maven: This step cleans the project, updates project dependencies, builds the code, runs tests, and installs the package using Maven in batch mode.

# Design
```yaml
name: Java Maven Build

on:
  push:
    branches:
      - main

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout repository
        uses: actions/checkout@v3
      
      - name: Set up JDK 11
        uses: actions/setup-java@v3
        with:
          distribution: 'temurin'
          java-version: '11'
          cache: 'maven'
      
      - name: Build and test with Maven
        run: |
          mvn --batch-mode --update-snapshots clean install
```

## 5. Testing


<img src="workflow_performance.png" alt="Workflow Performance" width="1435"/>