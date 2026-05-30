package Base;

import org.openqa.selenium.WebElement;

public class SeleniumBase 
{
	public static void Click(WebElement ele){
		ele.click();
	}
	
	public static void SendKeys(WebElement ele,String text){
		ele.sendKeys(text);
	}

}
