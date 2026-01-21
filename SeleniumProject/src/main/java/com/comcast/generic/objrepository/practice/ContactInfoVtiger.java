package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoVtiger {

	@FindBy(name = "lastname")
	private WebElement lstnametxtf;
	@FindBy(className = "dvHeaderText")
	private WebElement contactverifymsg;
	@FindBy(xpath = "(//input[@title=\"Save [Alt+S]\"])[1]")
	private WebElement contsavebtn;
	@FindBy(name = "support_start_date")
	private WebElement suppdatetxtf;
	@FindBy(id = "dtlview_Support Start Date")
	private WebElement vrfystartdate;
	@FindBy(name = "support_end_date")
	private WebElement enddatetxf;
	@FindBy(id = "dtlview_Support End Date")
	private WebElement vrfyenddate;
	public WebElement getVrfyenddate() {
		return vrfyenddate;
	}
	public WebElement getEnddatetxf() {
		return enddatetxf;
	}
	public WebElement getSuppdatetxtf() {
		return suppdatetxtf;
	}
	public WebElement getVrfystartdate() {
		return vrfystartdate;
	}
	public WebElement getContsavebtn() {
		return contsavebtn;
	}
	public WebElement getContactverifymsg() {
		return contactverifymsg;
	}
	public ContactInfoVtiger(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getLstnametxtf() {
		return lstnametxtf;
	}
}
