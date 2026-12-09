package com.subhom.client;

//import java.awt.print.Book;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.subhom.bean.Book;
import com.subhom.bean.Category;
import com.subhom.bean.Customer;
import com.subhom.bean.DBConn;
import com.subhom.bean.Employee;
import com.subhom.bean.Job;
import com.subhom.config.SpringConfig;

public class ClientApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ApplicationContext ac=new AnnotationConfigApplicationContext(SpringConfig.class);
Job b = (Job)ac.getBean("job");
		//Customer cst =	(Customer)ac.getBean("cs");
		System.out.println(b);
	}

}
