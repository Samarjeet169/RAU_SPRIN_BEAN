package com.cjc.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("mvr")
public class Myviewresolver {
@Value("${my.app.preffix}")
	private String preffix;
@Value("${my.app.suffix}")
	private String suffix;
	@Override
	public String toString() {
		return "Myviewresolver [preffix=" + preffix + ", suffix=" + suffix + "]";
	}
	
}
