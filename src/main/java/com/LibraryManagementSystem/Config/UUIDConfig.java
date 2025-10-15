package com.LibraryManagementSystem.Config;

import java.util.UUID;

import org.springframework.context.annotation.Configuration;

@Configuration
public class UUIDConfig {

	public static String generateId() {
		return UUID.randomUUID().toString().replace("-", "");
	}

}
