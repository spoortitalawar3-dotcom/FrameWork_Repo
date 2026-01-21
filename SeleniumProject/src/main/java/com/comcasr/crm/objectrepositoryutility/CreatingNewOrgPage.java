package com.comcasr.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrgPage {
	@FindBy(name = "accountname")
	private WebElement orgnametxfd;
	@FindBy(name="ship_street")
	private WebElement shipaddtxf;
	@FindBy(xpath = "(//input[@type='button'])[1]")
	private WebElement savebtn;
	@FindBy(name = "industry")
	private WebElement industryselect;
	@FindBy(name = "accounttype")
	private WebElement typeindustryselect;
	@FindBy(id="phone")
	private WebElement phnotxtf;
	public WebElement getPhnotxtf() {
		return phnotxtf;
	}
	public CreatingNewOrgPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getOrgnametxfd() {
		return orgnametxfd;
	}
	public WebElement getShipaddtxf() {
		return shipaddtxf;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void createOrg(String orgname)
	{
		orgnametxfd.sendKeys(orgname);
		shipaddtxf.sendKeys("workspace");
		savebtn.click();
	}
	public void createOrg(String orgname,String industrytxf)
	{
		orgnametxfd.sendKeys(orgname);
		Select s=new Select(industryselect);
		s.selectByVisibleText(industrytxf);
		savebtn.click();
	}
	public void createOrgwithPhno(String orgname,String phno,String shippadd)
	{
		orgnametxfd.sendKeys(orgname);
		phnotxtf.sendKeys(phno);
		shipaddtxf.sendKeys(shippadd);
		savebtn.click();
	}
	
	public void createOrg(String orgname,String industrytxf,String typeindustry,String shippadd)
	{
		orgnametxfd.sendKeys(orgname);
		Select s=new Select(industryselect);
		s.selectByVisibleText(industrytxf);
		Select s2=new Select(typeindustryselect);
		s2.selectByValue(typeindustry);
		shipaddtxf.sendKeys(shippadd);
		savebtn.click();
	}
	public WebElement getIndustryselect() {
		return industryselect;
	}
	public WebElement getTypeindustryselect() {
		return typeindustryselect;
	}


}
