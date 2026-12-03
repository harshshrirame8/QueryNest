package com.querynest.feedworker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FeedworkerApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeedworkerApplication.class, args);
	}

}
