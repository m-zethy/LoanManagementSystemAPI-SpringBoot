package com.loanmanagement.api;


// IMPORT SQL LIBRARY ===== //
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class LoanManagementApiApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(LoanManagementApiApplication.class, args);

		DataSource dataSource = context.getBean(DataSource.class);

		try (Connection connection = dataSource.getConnection()) {

			System.out.println("DATABASE CONNECTION SUCCESSFUL!");
			System.out.println("Connected database: " + connection.getCatalog());
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

}
