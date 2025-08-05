package com.labourmgnt.labourmgnt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class LabourmgntApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabourmgntApplication.class, args);
	}

}
