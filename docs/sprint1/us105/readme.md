# US G005 - Automated deployment

## Context

This user story aims to facilitate/automate the building and deployment of the project application, with the implementation of scripts that can be seamlessly executed.
This task has only been assigned once and is to be completed in this sprint.

## Requirements

As Project Manager, I want the team to add to the project the necessary scripts, so that build/executions/deployments... can be executed effortlessly.

**Acceptance Criteria:**

- US105.1. Must include the necessary scripts for all major tasks as well as for the execution of application.
- US105.2. The scripts must work in compatibility with the languages/technology used in the project.


**Dependencies/References:**

* No dependencies/references were specified. 

## Analysis

To carry out this task, our team made use of the sample scripts from the EAPLI base framework, adapting them to fit the needs of the current project. This was complemented by research on how to run Maven and Java via the command line.

## Implementation

*[build-all.sh](../../../build-all.sh)*
> #!/usr/bin/env bash  
> ECHO OFF  
> ECHO make sure JAVA_HOME is set to JDK folder  
> ECHO make sure maven is on the system PATH  
> mvn $1 dependency:copy-dependencies package

This script enables maven to build the project, copy its dependencies, generate the test reports, and verify the Java code for coding standard.

*[run-bootstrap.sh](../../../run-bootstrap.sh)*
> export BASE_CP=shodrone.bootstrap/target/shodrone.bootstrap-0.1.0.jar;shodrone.bootstrap/target/dependency/*;
> java -cp $BASE_CP bootstrap.Bootstrap 

This script runs the Bootstrap class from the shodrone.bootstrap package. It also specifies the program's class path and its class package.

*[run-tests.sh](../../../run-tests.sh)*
> #!/usr/bin/env bash  
> ECHO OFF  
> ECHO make sure JAVA_HOME is set to JDK folder  
> ECHO make sure maven is on the system PATH  
> mvn $1 test

This script runs the tests for the project.

*[run_app.sh](../../../run-app.sh)*
> export BASE_CP=shodrone.core/target/shodrone.core-0.1.0.jar;shodrone.core/target/dependency/*;
> java -cp $BASE_CP hello.HelloWorld

This script runs the HelloWorld program on the command line. It also specifies the program's class path and its class package.

## Demonstration

<img src="build-all1.png">
<br />
<img src="build-all2.png">
<br />
<img src="build-all3.png">
<br />
<img src="run-app.png">