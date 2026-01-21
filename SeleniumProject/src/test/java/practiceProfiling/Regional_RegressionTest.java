package practiceProfiling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.comcast.crm.generic.webdriverutility.WebDriver_Utility;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.ProdInfoVtiger;
import com.comcast.generic.objrepository.practice.ProdVtiger;
import com.comcast.generic.objrepository.practice.PurchaseorderVtiger;
import com.comcast.generic.objrepository.practice.VendorInfo;
import com.comcast.generic.objrepository.practice.VendorVtiger;
import com.comcast.generic.objrepository.practice.purchaseinfoVtiger;
import com.comcast.genericBaseUtility.BaseClass;

public class Regional_RegressionTest extends BaseClass {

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
