package com.subhom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.subhom.bean.DBConn;

@SpringBootApplication
public class ReadingPropertiesValueApplication implements CommandLineRunner {
	@Autowired
	private DBConn db;

	public static void main(String[] args) {
		SpringApplication.run(ReadingPropertiesValueApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
        System.out.println(db);
    }

}
