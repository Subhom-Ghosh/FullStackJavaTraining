package com.subhom.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value="exp")
public class Expertise {
	@Value("JAVA")
private String technogy;
	@Value("6")
private String yofp;
	public Expertise() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Expertise(String technogy, String yofp) {
		super();
		this.technogy = technogy;
		this.yofp = yofp;
	}
	public String getTechnogy() {
		return technogy;
	}
	public void setTechnogy(String technogy) {
		this.technogy = technogy;
	}
	public String getYofp() {
		return yofp;
	}
	public void setYofp(String yofp) {
		this.yofp = yofp;
	}
	@Override
	public String toString() {
		return "Expertise [technogy=" + technogy + ", yofp=" + yofp + "]";
	}
	
	
}
