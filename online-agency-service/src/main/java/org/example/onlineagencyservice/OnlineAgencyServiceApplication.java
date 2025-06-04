package org.example.onlineagencyservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class OnlineAgencyServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineAgencyServiceApplication.class, args);
	}

}
