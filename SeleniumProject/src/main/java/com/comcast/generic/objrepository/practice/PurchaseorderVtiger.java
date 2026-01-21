package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PurchaseorderVtiger {

	@FindBy(css = "img[alt='Create Purchase Order...']")
	private WebElement createpuord;
	public PurchaseorderVtiger(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getCreatepuord() {
		return createpuord;
	}
}
