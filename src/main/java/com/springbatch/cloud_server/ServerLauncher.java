package com.springbatch.cloud_server;

import java.io.IOException;

public class ServerLauncher {

    private Process process;

    public void startServer() throws IOException {
        System.out.println("Launching Spring Cloud DataFlow server...");

        process = new ProcessBuilder(
                "java", "-jar", "src/main/resources/spring-cloud-dataflow-server-2.11.4.jar"
        ).inheritIO().start();
    }

    public boolean isRunning() {
        return process != null && process.isAlive();
    }
}
