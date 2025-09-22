package Tests;
import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base_Test;
import Config.ConfigReader;
import Pages.LoginPage;

public class LoginTest extends Base_Test
{
	LoginPage loginpage;
	@BeforeMethod
	public void setUp() throws IOException
	{
		SetUp();
		loginpage = new LoginPage(driver);
	}
	
	@Test(priority = 1, enabled=true)
	public void check_ValidLogin()
	{
		loginpage = new LoginPage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
	}
	
	@Test(priority = 2, enabled=false)
	public void check_InValidLogin()
	{
		loginpage = new LoginPage(driver);
		loginpage.login(ConfigReader.get("password"), ConfigReader.get("username"));
	}
	
	@AfterMethod
	public void TearDown()
	{
		driver.quit();
	}
}
