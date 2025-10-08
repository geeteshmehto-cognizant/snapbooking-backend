package com.cts.snapbookingConfigServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class SnapbookingConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SnapbookingConfigServerApplication.class, args);
	}

}
