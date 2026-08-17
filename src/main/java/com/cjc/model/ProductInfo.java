package com.cjc.model;

import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix="my.appp")
public class ProductInfo {
private  Integer pid;
private String pcode;
private double pversion;
private List<String> clients;
private Map<Integer, String> details;
public Map<Integer, String> getDetails() {
	return details;
}
public void setDetails(Map<Integer, String> details) {
	this.details = details;
}
@Override
public String toString() {
	return "ProductInfo [pid=" + pid + ", pcode=" + pcode + ", pversion=" + pversion + ", clients=" + clients
			+ ", details=" + details + "]";
}
public List<String> getClients() {
	return clients;
}
public void setClients(List<String> clients) {
	this.clients = clients;
}

public Integer getPid() {
	return pid;
}
public void setPid(Integer pid) {
	this.pid = pid;
}
public String getPcode() {
	return pcode;
}
public void setPcode(String pcode) {
	this.pcode = pcode;
}
public double getPversion() {
	return pversion;
}
public void setPversion(double pversion) {
	this.pversion = pversion;
}
}
