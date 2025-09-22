package Tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base_Test;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.PIM_Page;
import Utility.ExcelUtils;

public class PIM_PageTest extends Base_Test
{
	LoginPage loginpage;
	HomePage homepage;
	PIM_Page pim_page;
	String dataFilepath = System.getProperty("user.dir")+"/src/test/Testdata/Testdata.xlsx";
	
	@Test
	public void add_details() throws InterruptedException {
	ExcelUtils.loadExcel(dataFilepath);
	loginpage = new LoginPage(driver);
	homepage=new HomePage(driver);
	pim_page = new PIM_Page(driver);
	String username = ExcelUtils.getData("LoginCred", 1, 0);
	String password = ExcelUtils.getData("LoginCred", 1, 1);
	loginpage.login(username, password);
	homepage.clickToPIMButton();
	
	String employeename = ExcelUtils.getData("PIMPage", 1, 0);
	pim_page.inputEmployeename(employeename);

	String employeeid = ExcelUtils.getData("PIMPage", 1, 1);
	pim_page.inputEmployeeID(employeeid);

	String supervisorname = ExcelUtils.getData("PIMPage", 1, 2);
	pim_page.inputSupervisorname(supervisorname);
	
	pim_page.selectEmployeementStatus();
	pim_page.selectIncludeTab();
	pim_page.selectJobTitle();
	pim_page.selectSubUnitTab();
	Thread.sleep(10000);
	}
}
