package com.cjc;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SPringBootCOmponentScanApplication {

	public static void main(String[] args) {
	org.springframework.context.ApplicationContext ac=	 SpringApplication.run(SPringBootCOmponentScanApplication.class, args);
	/* Object obj= ac.getBean("product"); */
		/*
		 * System.out.println(obj);
		 * 
		 * Object obj1= ac.getBean("mvr"); System.out.println(obj1);
		 */
		/*
		 * Object obj1= ac.getBean("productInfo"); System.out.println(obj1);
		 */
		//
	Object obj1 = ac.getBean("productInfo");
	System.out.println("Product information from Feature 2: " + obj1);
	}

}
