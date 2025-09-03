package com.sai.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//dependent class 2
@Component("engine")
//@Primary
public class PetrolEngine implements IEngine
{
	@Override
	public void startEngine() 
	{
		System.out.println("Petrol Engine :: started ");
	}
	@Override
	public void stopEngine() 
	{
	System.out.println("Petrol Engine :: stoped ");	
	}
	public String toString()
	{
		return "Petrol Engine";
	}
}
