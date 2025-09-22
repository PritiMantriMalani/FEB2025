package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.SeleniumUtils;

public class AdminPage {
	private WebDriver driver;
	
	@FindBy(xpath="//span[text()='User Management ']")
	private WebElement usermanagement;
	@FindBy(xpath="//span[text()='Job ']")
	private WebElement job;
	
	
	public AdminPage(WebDriver driver)
	{
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	public boolean visibilityOfUsermanagementTab()
	{
		return SeleniumUtils.seleniumIsDisplayed(driver, usermanagement);
	}
	public boolean visibilityOfJobTab()
	{
		return SeleniumUtils.seleniumIsDisplayed(driver, job);
	}
	
}
