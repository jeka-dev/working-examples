# Springboot+reactjs project built using an external build convention

The build logic comes from a convention KBean published on Maven Central, defined in
[demo-build-conventions](https://github.com/jeka-dev/demo-build-conventions). [jeka.properties](jeka.properties)
only adds it to the classpath and activates it. A complete example is
[demo-build-conventions-consumer](https://github.com/jeka-dev/demo-build-conventions-consumer).

The Spring Boot server is in [src](src), and the React client in [reactjs-app](reactjs-app). The versions of the
Spring Boot dependencies are in [jeka.project.deps](jeka.project.deps).

Needs [JeKa installed](https://jeka-dev.github.io/jeka/installation/). JeKa downloads the JDK, Node.js and the dependencies.

### Setup IDE

```shell
jeka intellij: sync
```

### Build

Help on the convention KBean:
```shell
jeka convention: --doc
```

Run the tests and create a bootable jar, containing the client app:
```shell
jeka test pack
```

Run the bootable jar, then open http://localhost:8080 to see the coffee shop list, served by http://localhost:8080/api/coffeeshops:
```shell
jeka runJar
```

### Links

- [Other build convention examples](https://jeka-dev.github.io/jeka/examples/#reuse-build-conventions)
- [KBeans](https://jeka-dev.github.io/jeka/reference/kbeans/)
- [Properties](https://jeka-dev.github.io/jeka/reference/properties/)
