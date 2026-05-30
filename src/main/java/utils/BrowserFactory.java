package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;


public class BrowserFactory {

    static WebDriver driver;

    public static WebDriver initializeDriver(String browserName) {

        switch (browserName.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "internetexplorer":
                driver = new InternetExplorerDriver();
                break;

            default:
                System.out.println("Invalid browser");
                break;
        }

        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
        return driver;
    }
}