package com.cjc.model;

import lombok.Data;

@Data
public class Modelinfo {
	
	private int mid;
	private String mname;
	private String colour;
	@Override
	public String toString() {
		return "Modelinfo [mid=" + mid + ", mname=" + mname + ", colour=" + colour + ", getMid()=" + getMid()
				+ ", getMname()=" + getMname() + ", getColour()=" + getColour() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getMname() {
		return mname;
	}
	public void setMname(String mname) {
		this.mname = mname;
	}
	public String getColour() {
		return colour;
	}
	public void setColour(String colour) {
		this.colour = colour;
	}

}
