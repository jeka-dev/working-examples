# Springboot multi module example

## Purpose
This project showcases how to organise a multi-module project with Jeka and especially a project integrating Springboot 
with pure client web application. It also demonstrates how to share common build features amongs multiple modules and how to 
drive the whole build.

__Note__ : This is not the only way to organize multi-module projects :
* It's possible to have a "master" module at the same level than the other modules.
* It's not necessary to have a 'build-common' module. It's possible to define the common builds into  module 'utils' for example.

## Commands

Needs [JeKa installed](https://jeka-dev.github.io/jeka/installation/) and network access: JeKa downloads the JDK, the dependencies and Node.js.

Build all :
```shell
jeka cleanPack
```

Run the Spring Boot application :
```shell
cd springboot-multi-modules.springbootapp
jeka project: runJar
```

You can request a formula computation via [rest API](http://localhost:8080/formula?input=17): it returns a number.

You can also display in browser the [Hello World Javascript application](http://localhost:8080).

From this directory, run the Swing application, which opens a window :
```shell
cd springboot-multi-modules.swingapp
jeka project: runJar
```


## What is inside ?

This project contains two applications providing the same functionality : compute a magic formula according an input number.
One application is a standalone Swing application while the other is web2 application powered by Springboot.

The formula computation is provided by _core_ modules that in turns depends on  _utils_ as described below.

![map](modules.png) 

* __core__ : Library that actually compute the "magic formula". It uses in turn the __utils__ lib to accomplish some parts of the computing.

* __swingapp__ : Standalone swing application exposing _magic formula_. Jeka produces a fat jar containing all needed dependencies.

* __springbootapp__ : Springboot application exposing _magic formula_. Jeka triggers client part ([web](springboot-multi-modules.springbootapp/web)) build to include it in _springbootapp.jar_ 

* __web__ : Web graphical interface embedded in _springbootapp_. This is a pure web project, built with _node.js/npm/webpack_ without any trace of Jeka.

* [jeka-src/MasterBuild.java](jeka-src/MasterBuild.java) : Contains only the JeKa commands that drive the overall build (`cleanPack`).

* __build-common__ : Contains common build code used by all other modules. Note that this could have also been included in the _utils_ module, which is the most downstream module, instead of inside a specific one.

## Links

* [Multi-module projects](https://jeka-dev.github.io/jeka/reference/multi-modules/)
* [Spring Boot plugin](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.springboot)
* [Node.js plugin](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.nodejs)
