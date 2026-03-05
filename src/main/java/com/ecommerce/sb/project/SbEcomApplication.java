package com.ecommerce.sb.project;

import com.ecommerce.sb.project.Model.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableCaching
public class SbEcomApplication {

	public static void main(String[] args)
	{
		SpringApplication.run(SbEcomApplication.class, args);
		System.out.println("Service Running now..!!");

//		RestTemplate restTemplate = new RestTemplate();
//		restTemplate.getForEntity("url", Product.class);
	}

}
