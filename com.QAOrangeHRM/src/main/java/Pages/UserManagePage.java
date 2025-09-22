package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.SeleniumUtils;

public class UserManagePage {
	private WebDriver driver;
	@FindBy(xpath="//button[text()=' Add ']")
	private WebElement add;
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement empname;
	
	@FindBy(xpath="//input[@type='password'][1]")
	private WebElement pass;
	public UserManagePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
	}
    public boolean visibilityOfaddTab()
    	{
    		return SeleniumUtils.seleniumIsDisplayed(driver, add);
    	}
    public void clicktoAddbtn()
	{
		SeleniumUtils.seleniumclick(driver, add);
	}
    public boolean visibilityOfEmpnameTab()
	{
		return SeleniumUtils.seleniumIsDisplayed(driver, empname);
	}
    public void clicktoEmpnamebtn()
	{
		SeleniumUtils.seleniumclick(driver, empname);
	}
    public void inputEmployeename(String empdetails)
    {
    	SeleniumUtils.seleniumsendKeys(driver,empname ,empdetails);
    }
    public void inputPassword(String password)
    {
    	SeleniumUtils.seleniumsendKeys(driver, pass, password);
    }
    

}
