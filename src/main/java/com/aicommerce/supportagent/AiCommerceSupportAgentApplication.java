package com.aicommerce.supportagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AiCommerceSupportAgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiCommerceSupportAgentApplication.class, args);
	}

}
