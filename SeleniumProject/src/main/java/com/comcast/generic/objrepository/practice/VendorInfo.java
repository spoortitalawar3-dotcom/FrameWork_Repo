package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VendorInfo {
	@FindBy(name = "vendorname")
	private WebElement vendname;
	public VendorInfo(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getVendname() {
		return vendname;
	}
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement vsavebtn;
	public WebElement getVsavebtn() {
		return vsavebtn;
	}
	public void createVendor(String vndname)
	{
		vendname.sendKeys(vndname);
		vsavebtn.click();
		}

}
