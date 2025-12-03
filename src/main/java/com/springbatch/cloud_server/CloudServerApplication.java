package com.springbatch.cloud_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class CloudServerApplication {
	public static void main(String[] args) throws IOException, InterruptedException {
		SpringApplication.run(CloudServerApplication.class, args);
        ServerLauncher server = new ServerLauncher();
        server.startServer();

        System.out.println("Waiting for DataFlow server to start...");
        Thread.sleep(18000); // delay until port 9393 is ready

        if (server.isRunning()) {
            ShellLauncher shell = new ShellLauncher();
            shell.startShell();
            System.out.println("Shell started.");
        } else {
            System.out.println("Server process failed.");
        }
	}

}
