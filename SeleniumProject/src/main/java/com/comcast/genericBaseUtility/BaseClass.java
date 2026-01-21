package com.comcast.genericBaseUtility;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.webdriverutility.Java_Utility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriver_Utility;
import com.comcast.generic.databaseutility.Database_Utility;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.LoginVtiger;

import practice.generic.utility.ExcelUtility1;
import practice.generic.utility.FileUtility;

public class BaseClass  {
	public Database_Utility dbu=new Database_Utility();
	public FileUtility fu=new FileUtility();
	public WebDriver_Utility wdu=new WebDriver_Utility();
	public Java_Utility ju=new Java_Utility();
	public  ExcelUtility1 eu1=new ExcelUtility1();
	public  WebDriver driver=null;
	public static WebDriver edriver=null;
	
	@BeforeSuite(alwaysRun = true)
	public void configBS() throws SQLException
	{ 
		dbu.getDbconnection();
		System.out.println("database connected");
	}
	@BeforeClass(alwaysRun = true)
	public void configBC() throws Throwable
	
	{
		
		String browser = fu.getDataFromPropertyfile("Browser");
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		//driver=new ChromeDriver();
		
		edriver=driver;
		UtilityClassObject.setDriver(driver);
		System.out.println("Browser launch");
	}
	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable
	{
		LoginVtiger lv=new LoginVtiger(driver);
		String url = fu.getDataFromPropertyfile("url1");
		String un = fu.getDataFromPropertyfile("un");
		String pwd = fu.getDataFromPropertyfile("pwd");
		driver.get(url);
		Thread.sleep(2000);
		lv.logintoApp(un, pwd);
		System.out.println("login");
		
	}
	@AfterMethod(alwaysRun = true)
	public void configAM() throws Throwable
	{
		Thread.sleep(2000);
		HomeVtiger hv=new HomeVtiger(driver);
		hv.logout();
		System.out.println("logout");
	}
	@AfterClass(alwaysRun = true)
	public void configAC()
	{
	driver.quit();
	System.out.println("Browser closed");
	}
	@AfterSuite(alwaysRun = true)
	public void configAS() throws SQLException
	{
		dbu.closeDbconnection();
		System.out.println("Data base closed");
	}
}
