package com.comcasr.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	@FindBy(css = "img[alt='Create Organization...']")
	private WebElement createneworglnk;
	@FindBy(name="search_text")
	private WebElement searchtxtf;
	@FindBy(name="search_field")
	private WebElement searchddown;
	@FindBy(name="submit")
	private WebElement searchbtn;
	public WebElement getSearchbtn() {
		return searchbtn;
	}
	public WebElement getSearchtxtf() {
		return searchtxtf;
	}
	public WebElement getSearchddown() {
		return searchddown;
	}
	public OrganizationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getCreateneworglnk() {
		return createneworglnk;
	}
	
public void createOrg()
{
	createneworglnk.click();
	
	}
}
