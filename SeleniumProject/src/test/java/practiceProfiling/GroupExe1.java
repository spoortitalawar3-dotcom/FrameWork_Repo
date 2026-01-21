package practiceProfiling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


import com.comcast.crm.generic.webdriverutility.WebDriver_Utility;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.ProdInfoVtiger;
import com.comcast.generic.objrepository.practice.ProdVtiger;
import com.comcast.generic.objrepository.practice.ProddeleteVtiger;
import com.comcast.generic.objrepository.practice.PurchaseorderVtiger;
import com.comcast.generic.objrepository.practice.ServiceVtiger;
import com.comcast.generic.objrepository.practice.ServiceVtigerInfo;
import com.comcast.generic.objrepository.practice.VendorInfo;
import com.comcast.generic.objrepository.practice.VendorVtiger;
import com.comcast.generic.objrepository.practice.purchaseinfoVtiger;
import com.comcast.genericBaseUtility.BaseClass;

public class GroupExe1 extends BaseClass{

	@Test(groups = "smoke")
	public void serviceCreation() throws Throwable  {
		int n =ju.getRandomnumber();
		String servname = eu1.getDataFromExcel("assignment1",7,1)+n;
		HomeVtiger hv=new HomeVtiger(driver);
		hv.navigateToService();
		hv.getSrvlnk().click();
	    ServiceVtiger sv=new ServiceVtiger(driver);
	    sv.getCretsrv().click();
		ServiceVtigerInfo svinf=new ServiceVtigerInfo(driver);
		svinf.getSrvnametxb().sendKeys(servname);
		WebElement ele1 = svinf.getSrvcatg();
		WebDriver_Utility wdu=new WebDriver_Utility();
		wdu.selectby(ele1,"Support");
		//driver.findElement(By.id("jscal_trigger_sales_end_date")).click();
		//(//tr[@class='headrow']/child::td)[19]
		//(//div[@class="calendar"])[7]//td[@class="button nav"][3]
		//driver.findElement(By.xpath("(//div[@class=\"calendar\"])[7]//td[@class=\"button nav\"][3]")).click();
		svinf.getSvbtn().click();
		
		String text1 = svinf.getMsg().getText();
		
		if(text1.contains(servname))
		{
			System.out.println("====pass=====");
		}
		else
			System.out.println("=====fail======");
		
	}
	  @Test(groups = "smoke")
		public void prodDelete() throws Throwable {
			int n = ju.getRandomnumber();
			String prodname = eu1.getDataFromExcel("assignment1", 4, 1)+n;
			//String optname = row.getCell(2).toString()+n;
			HomeVtiger hv=new HomeVtiger(driver);
			hv.getProdlnk().click();
			ProdVtiger pv=new ProdVtiger(driver);
			pv.getCretprod().click();
		    ProdInfoVtiger pinfo= new ProdInfoVtiger(driver);
		    pinfo.getProdname().sendKeys(prodname);
		    pinfo.getSavebtn().click();
			String prodtext =pinfo.getPrdmsg().getText();
			if(prodtext.contains(prodname))
			{
				System.out.println("====pass==");
			}
			else
				System.out.println("=====fail=====");
			hv.getProdlnk().click();
			ProddeleteVtiger pdv=new ProddeleteVtiger(driver);
			pdv.getPsrch().sendKeys(prodname);
			
			WebElement searchdd =pdv.getPsrhdrpd();
			WebDriver_Utility wu=new WebDriver_Utility();
			wu.selectby(searchdd,"Product Name");
			pdv.getPsave().click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[text()='"+prodname+"']/../../td[9]/a[text()='del']")).click();
		    wu.switchtoAlertAccept(driver);
	  }
			
	  @Test(groups = "RegionalRegression")
		public void purchaseOrder() throws Throwable  {
			int n =ju.getRandomnumber();
			String vendorname = eu1.getDataFromExcel("assignment1",7, 2)+n;
			String servname=eu1.getDataFromExcel("assignment1",7, 1)+n;
			String shippadd = eu1.getDataFromExcel("assignment1",7, 3)+n;
			String billadd=eu1.getDataFromExcel("assignment1",7, 4)+n;
			String prodname=eu1.getDataFromExcel("assignment1",7, 1)+n;
			
			//create product
			HomeVtiger hv=new HomeVtiger(driver);
			hv.getProdlnk().click();
			ProdVtiger pv=new ProdVtiger(driver);
			pv.getCretprod().click();
		    ProdInfoVtiger pinf=new ProdInfoVtiger(driver);
		    pinf.createprod(prodname);
		    hv.getMorelnk();
			Actions a=new Actions(driver);
			WebElement ele1 = driver.findElement(By.linkText("More"));
			a.moveToElement(ele1).perform();
			//create vendor
			VendorVtiger vv=new VendorVtiger(driver);
			vv.getVndlnk().click();
			vv.getCrtvndr().click();
			VendorInfo vinf=new VendorInfo(driver);
			vinf.createVendor(vendorname);
			hv.navigateToPuord();
			PurchaseorderVtiger pordv=new PurchaseorderVtiger(driver);
			pordv.getCreatepuord().click();
			purchaseinfoVtiger puinfo=new purchaseinfoVtiger(driver);
			puinfo.getSubtxtf().sendKeys(servname);
			puinfo.getAddvndr().click();
			WebDriver_Utility wu=new WebDriver_Utility();
			wu.switchnewBrowser(driver,"module=Vendors&action");
			puinfo.getSrchvndtxf().sendKeys(vendorname);
			puinfo.getSrchvndrbtn().click();
			Thread.sleep(2000);
			driver.findElement(By.linkText(vendorname)).click();
			wu.switchnewBrowser(driver,"module=PurchaseOrder&action");
			Thread.sleep(2000);
			puinfo.getShippaddress().sendKeys(shippadd);
			puinfo.getBilladdress().sendKeys(billadd);
		    puinfo.getSrchprdinpuord().click();
			wu.switchnewBrowser(driver,"module=Products&action");
			Thread.sleep(2000);
			puinfo.getSrchinbill().sendKeys(prodname);
			puinfo.getSrchbtninbill().click();
			Thread.sleep(2000);
			driver.findElement(By.linkText(prodname)).click();
			wu.switchnewBrowser(driver,"module=PurchaseOrder&action");
			puinfo.getQtytxf().sendKeys("2");
			Thread.sleep(2000);
			puinfo.getFinalsavebtn().click();
			
			
		}
		

	  

}
