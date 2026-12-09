package com.subhom.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("job")
public class Job {
	@Value("J1")
private String  jobid;
	@Value("Software Engineer")
private String jobnm;
	@Value("Google")
	private String companynm;
	@Autowired
private Expertise exp;
	public Job() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Job(String jobid, String jobnm, String companynm, Expertise exp) {
		super();
		this.jobid = jobid;
		this.jobnm = jobnm;
		this.companynm = companynm;
		this.exp = exp;
	}
	public String getJobid() {
		return jobid;
	}
	public void setJobid(String jobid) {
		this.jobid = jobid;
	}
	public String getJobnm() {
		return jobnm;
	}
	public void setJobnm(String jobnm) {
		this.jobnm = jobnm;
	}
	public String getCompanynm() {
		return companynm;
	}
	public void setCompanynm(String companynm) {
		this.companynm = companynm;
	}
	public Expertise getExp() {
		return exp;
	}
	public void setExp(Expertise exp) {
		this.exp = exp;
	}
	@Override
	public String toString() {
		return "Job [jobid=" + jobid + ", jobnm=" + jobnm + ", companynm=" + companynm + ", exp=" + exp + "]";
	}
	


	
}
