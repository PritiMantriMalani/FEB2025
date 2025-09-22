package Tests;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Base_Test;
import Config.ConfigReader;
import Listener.TestListener;
import Pages.AdminPage;
import Pages.HomePage;
import Pages.LoginPage;

@Listeners(TestListener.class)
public class AdminPageTest extends Base_Test
{
	LoginPage loginpage;
	HomePage homepage;
	AdminPage adminpage;
	@BeforeMethod
	public void setup() throws IOException
	{
		SetUp();
		loginpage = new LoginPage(driver);
	}
	@Test
	public void check_UsermanagementTabIsDisplayed() {
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		adminpage =  new AdminPage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		homepage.clickToAdminButton();
		System.out.println(adminpage.visibilityOfUsermanagementTab());
	}
	@Test
	public void check_JobTabIsDisplayed() {
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		adminpage =  new AdminPage(driver);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		homepage.clickToAdminButton();
		System.out.println(adminpage.visibilityOfJobTab());
	}
	@AfterMethod
	public void teardown() {
    	driver.quit();
    }

}
