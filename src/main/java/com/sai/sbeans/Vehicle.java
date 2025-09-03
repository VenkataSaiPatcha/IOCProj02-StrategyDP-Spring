package com.sai.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
// target class
@Component("vehicle")
public class Vehicle 
{
	@Autowired
	//@Qualifier("desiel")
	private IEngine engine;
	
	public String journyDetails(String start, String end)
	{
		if(engine instanceof DesielEngine)
		{
			new DesielEngine();
		engine.startEngine();
		engine.stopEngine();
		}
		else if(engine instanceof PetrolEngine)
		{
			new PetrolEngine();
			engine.startEngine();
			engine.stopEngine();
		}
		else 
			throw new IllegalArgumentException("Invalid  value");
		return "Journey started from :"+start+" and ended with :"+end+": with :"+engine;
	}
}
