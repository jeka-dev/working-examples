# Simple Java project to demo migrating from Maven

The `maven` KBean reads the dependencies of the *pom.xml* at the root of the project, and prints them on the console,
as Java code and in the `jeka.project.deps` format. It doesn't write any file: copy what you need.

It needs Maven (`mvn`) installed, as JeKa runs `mvn help:effective-pom`.

To run, just execute :
```shell
jeka maven: migrateDeps
```

Or use the shorthand defined in [jeka.properties](jeka.properties):
```shell
jeka ::migrate
```

