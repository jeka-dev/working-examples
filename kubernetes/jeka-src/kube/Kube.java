package kube;

import dev.jeka.core.api.project.JkProject;
import dev.jeka.core.api.system.JkLog;
import dev.jeka.core.api.system.JkProcess;
import dev.jeka.core.tool.*;
import dev.jeka.core.tool.builtins.project.ProjectKBean;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientBuilder;
import kube.support.Fabric8Helper;
import lombok.RequiredArgsConstructor;

// see
// - https://learnk8s.io/spring-boot-kubernetes-guide
// - https://github.com/fabric8io/kubernetes-client
// - https://github.com/fabric8io/kubernetes-client/blob/master/doc/CHEATSHEET.md
// - https://github.com/GoogleContainerTools/jib/tree/master/jib-core

@JkDep("org.projectlombok:lombok:1.18.48")

@JkDep("com.google.cloud.tools:jib-core:0.28.3")
@JkDep("io.fabric8:kubernetes-client:8.0.0")
@JkDep("io.fabric8:kubernetes-client-api:8.0.0")
@JkDep("org.yaml:snakeyaml:2.7")
@JkDep("org.slf4j:slf4j-simple:2.0.20")

@JkDep("dev.jeka:springboot-plugin")
class Kube extends KBean {

    @RequiredArgsConstructor
    enum Target {

        LOCAL("default", Resources.ofLocal()),
        STAGING("staging", Resources.ofStaging()),
        PROD("prod", Resources.ofProd());

        final String namespace;

        final Resources resources;
    }

    @JkInject
    private ProjectKBean projectKBean;

    @JkDoc("Kubernetes environment to deploy application")
    public Target target = Target.LOCAL;

    @JkDoc("The version of the application to build or deploy. " +
            "This is supposed to be injected by the CI tool and contain information as calendar and build number.")
    public String appVersion;

    @JkDoc("Build and push the application container image. This assumes that application ahs already been built.")
    public void buildImage() throws Exception {
        appImage().build(projectKBean.project);
    }

    @JkDoc("Applies the defined resources to the Kubernetes cluster")
    public void apply()  {
        JkLog.startTask("Apply to kube");
        KubernetesClient client = client();
        Resources res = resources();
        Fabric8Helper.createNamespaceIfNotExist(client, target.namespace);
        Fabric8Helper.createResourcesIfNotExist(client, target.namespace, res.immutableResources());
        JkLog.info(Fabric8Helper.render(res.mutableResources()));
        client().resourceList(res.mutableResources()).inNamespace(target.namespace).createOrReplace();
        JkLog.endTask();
    }

    @JkDoc("Displays the defined Kubernetes resources to deploy")
    public void render() {
        System.out.println(Fabric8Helper.render(resources().mutableResources()));
        System.out.println(Fabric8Helper.render(resources().immutableResources()));
    }

    @JkDoc("Removes the defined resources from the Kubernetes cluster")
    public void delete() {
        Resources res = resources();
        client().resourceList(res.allResources()).inNamespace(target.namespace).delete();
    }

    @JkDoc("Builds the application + container image + apply to the Kubernetes cluster.")
    public void buildAndApply() throws Exception {
        JkProject project = projectKBean.project;
        project.clean();
        project.pack.run();
        buildImage();
        apply();
    }

    @JkDoc("Execute a port-forward in order the application is reachable from outside k8s.")
    public void portForward() {
        JkProcess.of("kubectl", "port-forward", "service/knote", "8080:" + resources().appPort())
                .setInheritIO(true)
                .exec();
    }


    @JkPostInit(required = true)
    private void postInit(ProjectKBean projectKBean) {
        projectKBean.project.compilation.addJavaCompilerOptions("-parameters");
    }

    private Resources resources() {
        return target.resources.setAppImageTag(this.appVersion);
    }

    private Image appImage() {
        return new Image(this.appVersion);
    }

    private KubernetesClient client() {
        return new KubernetesClientBuilder().build();
    }

}
