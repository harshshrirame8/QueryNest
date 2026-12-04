package com.querynest.qnacore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableCaching
public class QnaCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(QnaCoreApplication.class, args);
	}

}
