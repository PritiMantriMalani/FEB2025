package Pages;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.SeleniumUtils;

public class LoginPage 
{
	private WebDriver driver;
	
	@FindBy(xpath="//input[@name='username']")
	private WebElement username;
	@FindBy(xpath="//input[@name='password']")
	private WebElement password;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginbtn;
	
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void inputUsername(String name)
    {
    	SeleniumUtils.seleniumsendKeys(driver, username, name);
    }
    public void inputPassword(String pass)
    {
    	SeleniumUtils.seleniumsendKeys(driver, password, pass);
    }

    public void clickToLogibtn()
    {
    	SeleniumUtils.click(driver, loginbtn);
    }
    public boolean IsUsernameDispaled()
    {
    	return SeleniumUtils.seleniumIsDisplayed(driver, username);
    }
    public boolean IsPasswordDispaled()
    {
    	return SeleniumUtils.seleniumIsDisplayed(driver, password);
    }
    public boolean IsLoginbtnDispaled()
    {
    	return SeleniumUtils.seleniumIsDisplayed(driver, loginbtn);
    }
    public String getLogInPageTitle()
    {
    	return driver.getTitle();	
    }
    public void login(String name,String pass)
    {
    	inputUsername(name);
    	inputPassword(pass);
    	clickToLogibtn();	
    }
    public void invalidlogin(String name,String pass)
    {
    	inputUsername(pass);
    	inputPassword(name);
    	clickToLogibtn();
    }
}
