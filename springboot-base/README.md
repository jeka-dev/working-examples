# Spring-Boot Application hosted in jeka-src

Run a Spring-Boot application from sources.

## Setup IDE

```shell
jeka intellij: sync
```

Execute app :
 ```shell
 jeka runJar
 ```

Execute Test :
```shell
jeka test
```

Build Docker Image :
```shell
jeka docker: build
```

Run Docker Image, then open http://localhost:8080 :
```shell
docker run --rm -p 8080:8080 springboot-base:latest
```

The idea is to code the [Spring-Boot application](jeka-src/app) entirely in *jeka-src*.

Everything, concerning non-prod (build, tests) are located under *_dev* package and won't be shipped with the application.

[_dev/Build.java](jeka-src/_dev/Build.java) adds the Spring Boot plugin and requires its KBean, so that `jeka pack`
creates a bootable jar. `@build=on`, in [jeka.properties](jeka.properties), makes JeKa initialize this `Build` KBean.
