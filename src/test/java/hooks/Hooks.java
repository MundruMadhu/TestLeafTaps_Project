package hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.BrowserFactory;

public class Hooks extends BrowserFactory 
{
	WebDriver driver;
	@Before
	public void BrowserInitalization()
	{
		BrowserFactory.initializeDriver("chrome");
	}
	
	@After
	public void BrowserClose()
	{
		driver.quit();
	}
}
