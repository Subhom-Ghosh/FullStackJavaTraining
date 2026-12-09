package com.subhom;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;



@SpringBootApplication
public class BootJdbcApplication implements CommandLineRunner{
	@Autowired
	private JdbcTemplate template;
	private String insert_sql="insert into account values('101','AYAN',25000.00)";
	private String select_sql="select * from account";
	public static void main(String[] args) {
		SpringApplication.run(BootJdbcApplication.class, args);
	}
	@Override
	
	
	public void run(String... args) throws Exception {
int n = template.update(insert_sql);
System.out.println("The NUMBER OF ROWS AFFECTED"+n);
List aclist = template.queryForList(select_sql);
aclist.stream().forEach(System.out::println);
	}
}
