package com.comcast.generic.objrepository.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactVtiger {
@FindBy(css = "img[alt='Create Contact...']")
//img[@src='themes/softed/images/btnL3Add.gif']
private WebElement createcontactimg;
public contactVtiger(WebDriver driver)
{
 PageFactory.initElements(driver,this);	
}
public WebElement getCreatecontactimg() {
	return createcontactimg;
}
}
