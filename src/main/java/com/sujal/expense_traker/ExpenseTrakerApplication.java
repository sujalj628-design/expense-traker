package com.sujal.expense_traker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication

public class ExpenseTrakerApplication {
	public static void main(String[] args) {
		SpringApplication.run(ExpenseTrakerApplication.class, args);

		System.out.println("hello world");
	}

}
