package com.eduTrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@SpringBootApplication
@EntityScan(basePackages = { "com.eduTrack.*" })
@ComponentScan(basePackages = { "com.eduTrack.*" })
@EnableTransactionManagement
public class EduTrack {

	public static void main(String[] args) {
		SpringApplication.run(EduTrack.class, args);
	}

}
