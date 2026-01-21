package com.comcasr.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
	WebDriver driver;
	@FindBy(className ="dvHeaderText")
	private WebElement headermsg;
	@FindBy(id = "dtlview_Industry")
	private WebElement industryvrfy;
	@FindBy(id = "dtlview_Type")
	private WebElement industrytypevrfy;
	@FindBy(id = "dtlview_Phone")
	private WebElement phmsgvrf;
	public WebElement getPhmsgvrf() {
		return phmsgvrf;
	}
	public WebElement getIndustryvrfy() {
		return industryvrfy;
	}
	public WebElement getIndustrytypevrfy() {
		return industrytypevrfy;
	}
	public OrganizationInfoPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public WebElement getHeadermsg() {
		return headermsg;
	}
	
	

}
