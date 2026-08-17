package com.cjc.model;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@ConfigurationProperties(prefix="my.app1")
public class Product {
private int pid;
private String pcode;
private Modelinfo mob;
@Override
public String toString() {
	return "Product [pid=" + pid + ", pcode=" + pcode + ", mob=" + mob + "]";
}
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getPcode() {
	return pcode;
}
public void setPcode(String pcode) {
	this.pcode = pcode;
}
public Modelinfo getMob() {
	return mob;
}
public void setMob(Modelinfo mob) {
	this.mob = mob;
}
}
