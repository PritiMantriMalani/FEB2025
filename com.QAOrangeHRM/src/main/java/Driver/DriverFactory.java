package Driver;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Config.ConfigReader;

public class DriverFactory 

{
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static WebDriver initDriver() throws IOException
	{
		String browser = ConfigReader.get("browser");//we call here classname.methodname(ConfigReader.get)
		if(browser.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			boolean isheadless = Boolean.parseBoolean(ConfigReader.get("headless"));//string is converted into boolean
			if(isheadless)// true or false (headless mode means browser is minimize test cases execute in back side)
			{
				options.addArguments("--headless=new");//program run in headless mode
			}
			driver.set(new ChromeDriver(options));
		}
		else if (browser.equalsIgnoreCase("edge"))
		{
			
		}
		return getDriver();
	}

	public static WebDriver getDriver() {
		
		return driver.get();
	}

}
