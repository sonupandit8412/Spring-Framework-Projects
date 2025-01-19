package com.nt.test;

import java.io.*;
import java.lang.reflect.Constructor;
import java.util.*;

import com.nt.comps.Courier;
import com.nt.factory.FlipKart;

public class FlipKartFactory {

	 private static Properties props;
	    static {
	    	System.out.println("FlipcartFactory.staticBlock");
	    	   
	    try {
			InputStream is=new FileInputStream("src/main/java/info.properties");
			props=new Properties();
		//load properties file content to java.util.propertis
			props.load(is);
	    
	    } catch (FileNotFoundException e) {
	    	e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}//static block close
	    //static factory method
	    public static FlipKart getInstance() throws Exception {
	    	System.out.println("FlipkartFactory.getInstance()");
	    	//get dependent class name
	    	String CourierClassName=props.getProperty("Courier.className");
	    	
	    	//load the dependent class
	    	Class c=Class.forName(CourierClassName);
	    	
	    	//create the object for load class
	    	Constructor<Courier> cons[]=c.getDeclaredConstructors();
	    	Courier courier=cons[0].newInstance();
	    	
	    	//create target class
	    	FlipKart fpkt=new FlipKart();
	    	
	    	//assign dependent class obj to target class
	    	fpkt.setCourier(courier);
	    	return fpkt;
	    }
}

















