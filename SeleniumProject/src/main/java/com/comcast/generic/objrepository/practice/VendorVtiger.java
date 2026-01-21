package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VendorVtiger {
	@FindBy(linkText = "Vendors")
	private WebElement vndlnk;
	@FindBy(css =  "img[alt='Create Vendor...']")
	private WebElement crtvndr;
	public WebElement getCrtvndr() {
		return crtvndr;
	}
	public VendorVtiger(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getVndlnk() {
		return vndlnk;
	}
	
}
