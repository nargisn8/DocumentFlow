package com.documentflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DocumentFlowApplication {

	public static void main(String[] args) {
		SpringApplication.run(DocumentFlowApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner testFlow(DocumentService service) {
//		return args -> {
//			System.out.println("--- Test sənədi göndərilir ---");
//			service.submitDocument("İllik Hesabat", "manager@company.com");
//			System.out.println("--- Sənəd uğurla işlənildi ---");
//		};
//	}
}