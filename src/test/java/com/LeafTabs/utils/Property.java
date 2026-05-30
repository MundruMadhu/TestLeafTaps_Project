package com.LeafTabs.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Property 
{
  public static Properties prop;
  public static void loadEnvProperties()
  {
	  prop=new Properties();
	  try {
		prop.load(new FileInputStream("src/test/resources/config.properties"));
	} catch (IOException e) {
		e.printStackTrace();
	}  
  }
}

/* if you use public static prop in memory one prop is exist then it share to all classes */
