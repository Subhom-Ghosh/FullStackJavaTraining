package com.subhom.client;
import java.util.List;
import javax.persistence.Query;

import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

//import com.mysql.cj.Query;
import com.subhom.entity.Adhar;
import com.subhom.entity.Candidates;
import com.subhom.entity.Customer;
import com.subhom.entity.Employee;
import com.subhom.entity.Product;
public class ClientApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("AppDB");
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx;
		tx = em.getTransaction();
		tx.begin();
		Customer c1 = new Customer("C1","Subhom","Kolkata");
		Employee e1= new Employee();
		Employee e2=new Employee();
		e1.setEname("AYAN");
		e1.setDesig("Manager");
		e1.setSal(65000.00);
		e1.setJoindt(new Date());
		e1.setWorkhr(new Date());
		
		e1.setEname("subhom");
		e1.setDesig("Leader");
		e1.setSal(55000.00);
		e1.setJoindt(new Date());
		e1.setWorkhr(new Date());
		
		//em.persist(e1);
		
		
		
		//em.persist(c1);
		Adhar  ah1 = new Adhar("ADH1","Kolkata");
		Adhar ah2=new Adhar("ADH2","Delhi");
		Candidates cand1 = new Candidates("c1","Subhom");
		Candidates cand2 = new Candidates("c2","Ayan");
		cand1.setAdhar(ah1);
		cand2.setAdhar(ah2);
		//em.persist(cand1);
		//em.persist(cand2);
		//em.persist(ah1);
		//em.persist(ah2);
		
		//Insert operation
		Product ps1 = new Product("P1","TV",5,25000.0);
		Product ps2 = new Product("P2","TAB",15,18000.0);
		//em.persist(ps1);
		//em.persist(ps2);
		//System.out.println("Delete data using HQL..........");
		/*Product p=em.find(Product.class,"P2");
		if(p!=null) {
			em.remove(p);
		}*/
		
		System.out.println("Update data");
		Product p = em.find(Product.class,"P1");
		if(p!=null) {
			p.setPname("Laptop");
			p.setPqty(25);
			p.setPrice(45000.00);
			em.merge(p);
			
		}
		System.out.println("Fetching data using HQL..........");
		String hql = "from Product";
		Query query=em.createQuery(hql);
		List<Product>plist=query.getResultList();
		plist.stream().forEach(System.out::println);
		
		tx.commit();
	}

}
