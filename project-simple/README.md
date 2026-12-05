# Simple Java project with zero config

This project demonstrates how to build a project without any configuration/code: JeKa finds the sources in
`src/main/java`, the tests in `src/test/java`, and the dependencies in [jeka.project.deps](jeka.project.deps).
The application prints *Hello World!* in ASCII art.

## How to build

### From command line
To build the project, execute :
```shell
jeka project: pack -c
```

If you want to produce test coverage analysis with [Jacoco](https://www.jacoco.org/jacoco/), execute :
```shell
jeka -cp=dev.jeka:jacoco-plugin jacoco: project: test  
```
The report is written in `jeka-output/jacoco`.

If you want to produce test coverage and sonarQube analysis [SonarQube](https://www.sonarsource.com/products/sonarqube/) (needs a SonarQube server), execute :
```shell
jeka -cp=dev.jeka:jacoco-plugin,dev.jeka:sonarqube-plugin project: test jacoco: sonarqube: run
```

### From IDE

Expand the Jeka Tool Window to **project-simple | Classpath KBeans | project | pack...**
