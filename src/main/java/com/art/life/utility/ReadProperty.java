package com.art.life.utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadProperty {
	
	
	public static String readProperty(String dataToBeRead) throws Exception {
		
		String data="";
		try {
		String path=System.getProperty("user.dir")+"\\src\\test\\resources\\configs\\config.properties";
		FileInputStream fis=new FileInputStream(path);
		Properties property=new Properties();
		property.load(fis);
	data=property.getProperty(dataToBeRead);
		System.out.println(data);  }
		catch(Exception e)  {
			throw new RuntimeException("check the config.properties file");
		}
		return data;
		
	}

}
