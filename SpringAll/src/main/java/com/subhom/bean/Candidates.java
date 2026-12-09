package com.subhom.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value="can")
public class Candidates {
	@Value("C1")
private String candid;
@Value("Subhom")
private String candnm;
@Value("West Bengal")
private String address;
@Autowired
private Job job;
public Candidates() {
	super();
	// TODO Auto-generated constructor stub
}
public Candidates(String candid, String candnm, String address, Job job) {
	super();
	this.candid = candid;
	this.candnm = candnm;
	this.address = address;
	this.job = job;
}
public String getCandid() {
	return candid;
}
public void setCandid(String candid) {
	this.candid = candid;
}
public String getCandnm() {
	return candnm;
}
public void setCandnm(String candnm) {
	this.candnm = candnm;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public Job getJob() {
	return job;
}
public void setJob(Job job) {
	this.job = job;
}
@Override
public String toString() {
	return "Candidates [candid=" + candid + ", candnm=" + candnm + ", address=" + address + ", job=" + job + "]";
}

}
