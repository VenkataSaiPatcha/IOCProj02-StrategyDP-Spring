package com.sai.sbeans;

import org.springframework.stereotype.Component;
//dependent class 1
@Component("desiel")
public class DesielEngine implements IEngine
{
	@Override
	public void startEngine() 
	{
		System.out.println("Desiel Engine :: started");
	}
	@Override
	public void stopEngine() 
	{
		System.out.println("Desiel Engine :: stoped");
	}
	public String toString()
	{
		return "DesielEngine";
	}
}
