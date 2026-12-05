# Build Spring-Boot Project by just Setting Properties

JeKa can build projects without using any build code, if there is no too specific tasks. 
Here, we build a Spring Boot project with JaCoCo coverage and SonarQube analysis, using properties only.

Both commands and properties are defined in [jeka.properties](jeka.properties) file:
- `jeka.classpath` adds the Spring Boot, JaCoCo and SonarQube plugins;
- `jeka.kbean.default=project` lets you type `jeka pack` instead of `jeka project: pack`;
- `@project.layout.style=SIMPLE` puts sources and resources in [src](src), and tests in [test](test);
- `jeka.cmd.packQuality` defines the `::packQuality` shortcut.

Dependencies are declared in [jeka.project.deps](jeka.project.deps) file.

Needs [JeKa installed](https://jeka-dev.github.io/jeka/installation/). JeKa downloads the JDK and the dependencies.

## Setup IDE

```shell
jeka intellij: sync
```

## How to build

To create a bootable jar from scratch, execute :
```shell
jeka pack
``` 
The jar is created in `jeka-output/springboot-props.jar`.

To run the tests with JaCoCo coverage, execute :
```shell
jeka test pack jacoco:
```
The report is written in `jeka-output/jacoco`.

To create a bootable jar from scratch and analyse code and coverage with SonarQube, execute (needs a SonarQube server 
at the `sonar.host.url` of [jeka.properties](jeka.properties)):
```shell
jeka ::packQuality
```

## How to run

```shell
jeka runJar
```
Then open http://localhost:8080: it displays *Hello World*.

## Links

- [Properties](https://jeka-dev.github.io/jeka/reference/properties/)
- [project KBean](https://jeka-dev.github.io/jeka/reference/kbeans-project/)
- [Spring Boot plugin](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.springboot)
- [JaCoCo plugin](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.jacoco)
- [SonarQube plugin](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.sonarqube)
