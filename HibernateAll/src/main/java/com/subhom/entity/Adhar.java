package com.subhom.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity

public class Adhar {
	@Id
	@Column(length=10,nullable=false)
	private String adharno;
	@Column(length=10,nullable=false)
	private String city;
	
	public Adhar() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Adhar(String adharno, String city) {
		super();
		this.adharno = adharno;
		this.city = city;
	}
	public String getAdharno() {
		return adharno;
	}
	public void setAdharno(String adharno) {
		this.adharno = adharno;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Adhar [adharno=" + adharno + ", city=" + city + "]";
	}
	
}
