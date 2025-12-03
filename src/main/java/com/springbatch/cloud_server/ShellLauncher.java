package com.springbatch.cloud_server;

import java.io.IOException;

public class ShellLauncher {

    public void startShell() throws IOException {
        System.out.println("Launching Spring Cloud DataFlow shell...");

        new ProcessBuilder(
                "java", "-jar", "src/main/resources/spring-cloud-dataflow-shell-2.11.4.jar"
        ).inheritIO().start();
    }
}
