package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.SeleniumUtils;

public class PIM_Page 
{
	private WebDriver driver;
	
	@FindBy(xpath="(//input[@placeholder='Type for hints...'])[1]")
	private WebElement employeename;
	@FindBy(xpath ="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement employeeid;
	@FindBy(xpath ="(//div[@class='oxd-select-text-input'][normalize-space()='-- Select --'])[1]")
	private WebElement employmentstatus;
	@FindBy(xpath ="(//div[contains(text(),'Current Employees Only')])[1]")
	private WebElement include;		
	@FindBy(xpath="(//input[@placeholder='Type for hints...'])[2]")
	private WebElement supervisorname;
	@FindBy(xpath ="(//div[@class='oxd-select-text-input'][normalize-space()='-- Select --'])[2]")
	private WebElement jobtitle;
	@FindBy(xpath ="(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])[4]")
	private WebElement subunit;
			
	public PIM_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void inputEmployeename(String name)
    {
    	SeleniumUtils.seleniumsendKeys(driver,employeename ,name);
    }
	public void inputEmployeeID(String id)
    {
    	SeleniumUtils.seleniumsendKeys(driver,employeeid ,id);
    }
	public void inputSupervisorname(String svname)
    {
    	SeleniumUtils.seleniumsendKeys(driver,supervisorname ,svname);
    }
	public void selectEmployeementStatus() 
	{
		SeleniumUtils.seleniumclick(driver, employmentstatus);
	List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));

	 for (WebElement opt : options) {
	     if (opt.getText().equals("Full-Time Contract")) {
	         opt.click();  
	   break;}}		
	}
	public void selectIncludeTab() 
	{
		SeleniumUtils.seleniumclick(driver, include);
	List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));

	 for (WebElement opt : options) {
	     if (opt.getText().equals("Current Employees Only")) {
	         opt.click();  
	   break;}}		
	}
	public void selectJobTitle() 
	{
		SeleniumUtils.seleniumclick(driver, jobtitle);
	List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));//"div[@role='option']//span"

	 for (WebElement opt : options) {
	     if (opt.getText().equals("Automaton Tester")) {
	         opt.click();  
	   break;}}		
	}
	public void selectSubUnitTab() 
	{
		SeleniumUtils.seleniumclick(driver, subunit);
	List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));

	 for (WebElement opt : options) {
	     if (opt.getText().equals("Engineering")) {
	         opt.click();  
	   break;}}		
	}
			
}
