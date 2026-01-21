package practiceMvn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcasr.crm.objectrepositoryutility.CreatingNewOrgPage;
import com.comcasr.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcasr.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.crm.generic.webdriverutility.WebDriver_Utility;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.ProdInfoVtiger;
import com.comcast.generic.objrepository.practice.ProdVtiger;
import com.comcast.generic.objrepository.practice.ProddeleteVtiger;
import com.comcast.genericBaseUtility.BaseClass;

public class OrgTest extends BaseClass {
	 @Test
		public void orgWithIndustry() throws Throwable {
			String orgname = eu1.getDataFromExcel("assignment1", 4, 2) + ju.getRandomnumber();
			String industry =eu1.getDataFromExcel("assignment1", 10, 3);
			String type = eu1.getDataFromExcel("assignment1", 10, 4) ;    
		    HomeVtiger hv=new HomeVtiger(driver);
		    hv.getOrglnk().click();
		    
		    OrganizationsPage op=new OrganizationsPage(driver);
		    op.getCreateneworglnk().click();
		    
		    Thread.sleep(3000);   
		    
		    CreatingNewOrgPage cop = new CreatingNewOrgPage(driver);
		    cop.createOrg(orgname, industry,type,"workspace");
		    OrganizationInfoPage onp=new OrganizationInfoPage(driver);
		    
		    Thread.sleep(2000);
		    String actindustry = onp.getIndustryvrfy().getText();
		    String acttype = onp.getIndustrytypevrfy().getText();
		    System.out.println(industry);
		    System.out.println(actindustry);
		    if(actindustry.contains(industry)) {
		    	System.out.println(industry+ " is verified succefully");
		    }else {
		    	System.out.println(industry +" is not verified");
		    }
		    if(acttype.contains(type)) {
		    	System.out.println(type + " is verified succefully");
		    }else {
		    	System.out.println(type +" is not verified");
		    }

	 }
	 @Test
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
