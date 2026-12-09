package com.subhom.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity

public class Candidates {
	@Id
	@Column(length=10,nullable=false)
	private String Candid;
	@Column(length=25,nullable=false)
	private String candnm;
	@OneToOne
	@JoinColumn(name="adhar_id")
	private Adhar adhar;
	public Adhar getAdhar() {
	    return adhar;
	}
	public void setAdhar(Adhar adhar) {
	    this.adhar = adhar;
	}
	public Candidates() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Candidates(String candid, String candnm) {
		super();
		Candid = candid;
		this.candnm = candnm;
	}
	public String getCandid() {
		return Candid;
	}
	public void setCandid(String candid) {
		Candid = candid;
	}
	public String getCandnm() {
		return candnm;
	}
	public void setCandnm(String candnm) {
		this.candnm = candnm;
	}
	@Override
	public String toString() {
		return "Candidates [Candid=" + Candid + ", candnm=" + candnm + "]";
	}
	
	
}
