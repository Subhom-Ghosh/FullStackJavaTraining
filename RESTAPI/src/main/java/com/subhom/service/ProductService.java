package com.subhom.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.subhom.model.Product;
import com.subhom.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository prepo;

	public void addData(Product p) {
		prepo.save(p);// TABLE CREATED AND DATA SAVED
	}

	public List<Product> getData() {
		return prepo.findAll();
	}

	public Product getPidData(String pid) {
		return prepo.findById(pid).orElse(null);
	}

	public void deleteData(String pid) {
		Product pt = prepo.findById(pid).orElse(null);
		if (pt != null) {
			prepo.delete(pt);
		}
	}

	public Product updateData(String pid, Product p) {
		Product pds = prepo.findById(pid).orElse(null);

		if (pds != null) {

			pds.setPname(p.getPname());
			pds.setPqty(p.getPqty());
			pds.setPrice(p.getPrice());
			prepo.save(pds);
		}
		return pds;
	}
}
