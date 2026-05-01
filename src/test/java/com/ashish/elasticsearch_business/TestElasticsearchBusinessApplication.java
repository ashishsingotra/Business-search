package com.ashish.elasticsearch_business;

import org.springframework.boot.SpringApplication;

public class TestElasticsearchBusinessApplication {

	public static void main(String[] args) {
		SpringApplication.from(ElasticsearchBusinessApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
