package Tests;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base.Base_Test;
import Config.ConfigReader;
import Pages.AdminPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.UserManagePage;
import Utility.ExcelUtils;
import junit.framework.Assert;

public class Login_Test extends Base_Test
{
	LoginPage loginpage;
	HomePage homepage;
	AdminPage adminpage;
	UserManagePage usermanagepage;
	SoftAssert soft;
	String dataFilepath = System.getProperty("user.dir")+"/src/test/Testdata/Testdata.xlsx";
	
	@Test(priority = 1, enabled=true)
	public void check_LogInPageTitle()
	{
		loginpage = new LoginPage(driver);
		ExcelUtils.loadExcel(dataFilepath);
		String actualTitle = loginpage.getLogInPageTitle();
		String expectedTitle = ExcelUtils.getData("LoginCred", 1, 2);
		Assert.assertEquals(actualTitle, expectedTitle);
	}
	@Test(priority = 2, enabled=true)
	public void check_ValidLogin() throws InterruptedException
	{
		loginpage = new LoginPage(driver);
		Thread.sleep(3000);//Hard Assertion(Assert.assert are all hard Assertion)
		boolean actualusernamefield = loginpage.IsUsernameDispaled();
		Assert.assertTrue(actualusernamefield);
		boolean actualpasswordfield = loginpage.IsPasswordDispaled();
		Assert.assertTrue(actualpasswordfield);
		boolean actualloginbtnfield = loginpage.IsLoginbtnDispaled();
		Assert.assertTrue(actualloginbtnfield);
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		Thread.sleep(3000);
	}
	
	//@Test(priority = 3, enabled=true)
	public void check_InValidLogin() throws InterruptedException
	{
		loginpage = new LoginPage(driver);
		Thread.sleep(3000);
		boolean actualusernamefield = loginpage.IsUsernameDispaled();
		Assert.assertTrue(actualusernamefield);
		boolean actualpasswordfield = loginpage.IsPasswordDispaled();
		Assert.assertFalse(actualpasswordfield);
		boolean actualloginbtnfield = loginpage.IsLoginbtnDispaled();
		Assert.assertFalse(actualloginbtnfield);
		loginpage.login(ConfigReader.get("password"), ConfigReader.get("username"));
		Thread.sleep(3000);
	}
	@Test(priority = 4, enabled=true)
	public void check_ValidLogin_SoftAssert() throws InterruptedException
	{
		loginpage = new LoginPage(driver);
		soft = new SoftAssert();
		boolean actualusernamefield = loginpage.IsUsernameDispaled();
		soft.assertTrue(actualusernamefield);
		boolean actualpasswordfield = loginpage.IsPasswordDispaled();
		soft.assertFalse(actualpasswordfield);
		boolean actualloginbtnfield = loginpage.IsLoginbtnDispaled();
		soft.assertFalse(actualloginbtnfield);//if Assert.assertFalse(actualloginbtnfield);
		//is hard assertion and execution stop here dont go forward
		soft.assertAll("Assertion Execute");
		loginpage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		Thread.sleep(3000);

	}
	@Test(priority = 5, enabled=true)
	public void check_ValidLogin_Excel ()
	{
		loginpage = new LoginPage(driver);
		ExcelUtils.loadExcel(dataFilepath);
		String username = ExcelUtils.getData("LoginCred", 1, 0);
		String password = ExcelUtils.getData("LoginCred", 1, 1);
		loginpage.login(username, password);
	}
	@Test(priority = 6, enabled=false)
	public void addemployeedetails() {
		ExcelUtils.loadExcel(dataFilepath);
		loginpage = new LoginPage(driver);
		homepage =new HomePage(driver);
		adminpage = new AdminPage(driver);
		usermanagepage = new UserManagePage(driver);
		ExcelUtils.loadExcel(dataFilepath);
		String username = ExcelUtils.getData("LoginCred", 1, 0);
		String password = ExcelUtils.getData("LoginCred", 1, 1);
		loginpage.login(username, password);
		homepage.clickToAdminButton();
		usermanagepage.clicktoAddbtn();
		usermanagepage.visibilityOfEmpnameTab();
		usermanagepage.clicktoEmpnamebtn();
		String empname = ExcelUtils.getData("Empdetails", 1, 0);
		usermanagepage.inputEmployeename(empname);
		String pass = ExcelUtils.getData("Empdetails", 1, 1);
		usermanagepage.inputPassword(pass);
	}
	@AfterMethod
	public void TearDown()
	{
		driver.quit();
	}
}
