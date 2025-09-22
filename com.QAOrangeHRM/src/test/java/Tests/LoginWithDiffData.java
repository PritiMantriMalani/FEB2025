package Tests;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.Base_Test;
import Pages.LoginPage;
import Utility.ExcelUtils;

public class LoginWithDiffData extends Base_Test 
{
	LoginPage loginpage;

	String dataFilepath = System.getProperty("user.dir")+"/src/test/Testdata/Testdata.xlsx";
	@BeforeMethod
	public void setUp() throws IOException
	{
		SetUp();
		loginpage = new LoginPage(driver);
	}
	@DataProvider
	public Object[][] getDataForInvalidLogin()
	{
		ExcelUtils.loadExcel(dataFilepath);
		return ExcelUtils.getSheetData("DataDriven");
	}
	@Test(dataProvider="getDataForInvalidLogin")
	public void check_InValidLoginWithMultipleTestdata(String username,String password) throws InterruptedException
	{
		ExcelUtils.loadExcel(dataFilepath);
		loginpage = new LoginPage(driver);
		loginpage.login(username, password);
		Thread.sleep(5000);
	}
	@AfterMethod
	public void TearDown()
	{
		driver.quit();
	}
}
