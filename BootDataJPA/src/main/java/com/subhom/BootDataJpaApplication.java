package com.subhom;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.subhom.model.Student;
import com.subhom.service.StudentService;

@SpringBootApplication
public class BootDataJpaApplication implements CommandLineRunner {
	@Autowired
	private StudentService sservice;

	public static void main(String[] args) {
		SpringApplication.run(BootDataJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Student sd1=new Student(1,"AJOY","684848","CSE");
		Student sd2=new Student(2,"ALOKE","55845","ECE");
		//sservice.addData(sd1);
		
		System.out.println("Getting data primary key");
		Student st = sservice.getByRollno(1);
		System.out.println(st);
		System.out.println("DELETE DATA.....");
		//sservice.deleteData(2);
		System.out.println("Update Data......");
		Student upsdt=new Student(1,"Subhom","758558","IT");
		sservice.updateData(1, upsdt);
		System.out.println("Fetching Data......");
		List<Student>slist=sservice.getData();
		slist.stream().forEach(System.out::println);
	}

}
