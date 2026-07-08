package com.aicommerce.supportagent;

import org.springframework.boot.SpringApplication;

public class TestAiCommerceSupportAgentApplication {

	public static void main(String[] args) {
		SpringApplication.from(AiCommerceSupportAgentApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
