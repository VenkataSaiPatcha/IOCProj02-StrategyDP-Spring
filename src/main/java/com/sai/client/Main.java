package com.sai.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.Vehicle;

public class Main
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class);
		Vehicle route = ctx.getBean("vehicle",Vehicle.class);
		String journey=	route.journyDetails("Kavali","Hyderabad");
		System.out.println(journey);
	ctx.close();
	}

}
