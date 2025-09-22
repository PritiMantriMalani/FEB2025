package Base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Config.ConfigReader;
import Driver.DriverFactory;
import Utility.SeleniumUtils;

public class Base_Test 
{
    protected WebDriver driver;
    @BeforeMethod
	public void SetUp() throws IOException
	{
		ConfigReader.loadConfig();//config property load
		driver = DriverFactory.initDriver();
		SeleniumUtils.deleteAllcookies(driver);
		driver.get(ConfigReader.get("baseUrl"));//data fetch from config - get url
		//url will be launch here
		SeleniumUtils.maximizeWindow(driver);
		
		SeleniumUtils.pageLoadTimeout(driver);
	}
    @AfterMethod
    public void teardown() {
    	driver.quit();
    }

}
