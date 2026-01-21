package practiceProfiling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcast.crm.generic.webdriverutility.WebDriver_Utility;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.ProdInfoVtiger;
import com.comcast.generic.objrepository.practice.ProdVtiger;
import com.comcast.generic.objrepository.practice.ProddeleteVtiger;
import com.comcast.generic.objrepository.practice.ServiceVtiger;
import com.comcast.generic.objrepository.practice.ServiceVtigerInfo;
import com.comcast.genericBaseUtility.BaseClass;

public class SmokeExecutionTest extends BaseClass {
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

}
