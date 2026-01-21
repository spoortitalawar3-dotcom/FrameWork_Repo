package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class purchaseinfoVtiger {
	@FindBy(name = "subject")
	private WebElement subtxtf;
	@FindBy(xpath = "(//img[@alt='Select'])[1]")
	private WebElement addvndr;
	@FindBy(id =  "search_txt")
	private WebElement srchvndtxf;
	@FindBy(name = "search")
	private WebElement srchvndrbtn;
	@FindBy(name = "ship_street")
	private WebElement shippaddress;
	@FindBy(name = "bill_street")
	private WebElement billaddress;
	@FindBy(id = "searchIcon1")
	private WebElement srchprdinpuord;
	@FindBy(id = "search_txt")
	private WebElement srchinbill;
	@FindBy(name = "search")
	private WebElement srchbtninbill;
	@FindBy(id = "qty1")
	private WebElement qtytxf;
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement finalsavebtn;
	public WebElement getFinalsavebtn() {
		return finalsavebtn;
	}
	public WebElement getQtytxf() {
		return qtytxf;
	}
	public WebElement getSrchbtninbill() {
		return srchbtninbill;
	}
	public WebElement getSrchinbill() {
		return srchinbill;
	}
	public WebElement getSrchprdinpuord() {
		return srchprdinpuord;
	}
	public WebElement getShippaddress() {
		return shippaddress;
	}
	public WebElement getBilladdress() {
		return billaddress;
	}
	public WebElement getSrchvndtxf() {
		return srchvndtxf;
	}
	public WebElement getSrchvndrbtn() {
		return srchvndrbtn;
	}
	public purchaseinfoVtiger(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getSubtxtf() {
		return subtxtf;
	}
	public WebElement getAddvndr() {
		return addvndr;
	}

}
