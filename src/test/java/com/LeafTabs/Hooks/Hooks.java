package com.LeafTabs.Hooks;
import com.LeafTabs.utils.BrowserFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BrowserFactory  {
	
	@Before
	public void BrowserInitalization(){
		loadEnvProperties();
	    String browserName = prop.getProperty("browserName");
	    initializeDriver(browserName);
	}
	
	@After
	public void closeBrowser() {
		if(driver!=null){
		driver.quit();
		}
	}
}
