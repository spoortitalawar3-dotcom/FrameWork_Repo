package com.comcast.crm.generic.webdriverutility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriver_Utility {
	public void waitForPageLoad(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	public void waitForElementPresent(WebDriver driver,WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	public void switchnewBrowser(WebDriver driver,String partialurl)
	{
		Set<String> allwin = driver.getWindowHandles();
		for (String win : allwin) {
			driver.switchTo().window(win);
			String acturl = driver.getCurrentUrl();
			if(acturl.contains(partialurl))
			{
				break;
			}
			
		}
		
	}
	public void switchnewTitle(WebDriver driver,String partialtitle)
	{
		Set<String> allwin = driver.getWindowHandles();
		for (String win : allwin) {
			driver.switchTo().window(win);
			String acturl = driver.getTitle();
			if(acturl.contains(partialtitle))
			{
				break;
			}
			
		}
		
	}
	//overloaded methods
	public void switchtoFrame(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
	}
	public void switchtoFrame(WebDriver driver,String nameid)
	{
		driver.switchTo().frame(nameid);
	}
	public void switchtoFrame(WebDriver driver,WebElement ele)
	{
		driver.switchTo().frame(ele);
	}
	public void switchtoAlertAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}	
	public void switchtoAlertCancel(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}	
	public void selectby(WebElement ele,int index)
	{
		Select s=new Select(ele);
		s.selectByIndex(index);
	}
	public void selectby(WebElement ele,String text)
	{
		Select s=new Select(ele);
		s.selectByVisibleText(text);
		
	}
	public void mousemoveonElement(WebDriver driver,WebElement ele)
	{
		Actions a=new Actions(driver);
		a.moveToElement(ele).perform();
	}
	public void doubleClick(WebDriver driver,WebElement ele)
	{
		Actions a=new Actions(driver);
		a.doubleClick(ele).perform();
	}
}
