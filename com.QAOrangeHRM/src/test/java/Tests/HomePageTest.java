package Tests;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base_Test;
import Config.ConfigReader;
import Pages.HomePage;
import Pages.LoginPage;

public class HomePageTest extends Base_Test {
	LoginPage loginpage;
	HomePage homepage;
	@BeforeMethod
	public void setup() throws IOException
	{
		SetUp();
		loginpage = new LoginPage(driver);
	}
	@Test(priority = 1)
	public void check_AdminTabIsDisplayed() {
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		System.out.println(homepage.visibilityOfAdminTab());
	}
	@Test(priority = 2)
	public void check_PimTabIsDisplayed() {
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		System.out.println(homepage.visibilityOfPimTab());
	}
	@Test(priority = 3)
	public void check_TimeTabIsDisplayed() {
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		System.out.println(homepage.visibilityOfTimeTab());
	}
	@AfterMethod
	public void teardown() {
    	driver.quit();
    }
}
