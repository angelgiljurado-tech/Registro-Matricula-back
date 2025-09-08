package com.example.supabase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class})
public class SupabaseTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SupabaseTestApplication.class, args);
	}

}
