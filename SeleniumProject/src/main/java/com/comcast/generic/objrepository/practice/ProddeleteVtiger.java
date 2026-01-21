package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProddeleteVtiger {
	@FindBy(name = "search_text")
	private WebElement psrch;
	
	@FindBy(name = "search_field")
	private WebElement psrhdrpd;
	
	@FindBy(xpath = "(//input[@value=' Search Now '])[1]")
	private WebElement psave;
	public ProddeleteVtiger(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getPsrch() {
		return psrch;
	}
	public WebElement getPsrhdrpd() {
		return psrhdrpd;
	}
	public WebElement getPsave() {
		return psave;
	}
	
}
