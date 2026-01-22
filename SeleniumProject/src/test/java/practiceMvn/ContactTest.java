package practiceMvn;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.comcast.generic.objrepository.practice.ContactInfoVtiger;
import com.comcast.generic.objrepository.practice.HomeVtiger;
import com.comcast.generic.objrepository.practice.OpportunityInfo;
import com.comcast.generic.objrepository.practice.OpportunityVtiger;
import com.comcast.generic.objrepository.practice.OrgInfoVtiger;
import com.comcast.generic.objrepository.practice.OrgVtiger;
import com.comcast.generic.objrepository.practice.ProdInfoVtiger;
import com.comcast.generic.objrepository.practice.ProdVtiger;
import com.comcast.generic.objrepository.practice.contactVtiger;
import com.comcast.genericBaseUtility.BaseClass;

public class ContactTest extends BaseClass {
	 @Test
		public void contactcreateWithDate() throws Throwable {	
			String lastname = eu1.getDataFromExcel("assignment1",4, 2)+ ju.getRandomnumber();
	        HomeVtiger hv=new HomeVtiger(driver);
	        hv.getContlink().click();
	        contactVtiger cv=new contactVtiger(driver);
	        cv.getCreatecontactimg().click();
			System.out.println(ju.getSysytemDateYYYYDDMM());
			String startdate = ju.getSysytemDateYYYYDDMM();
			String enddate = ju.getRequiredDateYYYYDDMM(30);
			ContactInfoVtiger cinfv=new ContactInfoVtiger(driver);
			cinfv.getLstnametxtf().sendKeys(lastname);
			cinfv.getSuppdatetxtf().clear();
			cinfv.getSuppdatetxtf().sendKeys(startdate);
			cinfv.getEnddatetxf().clear();
			cinfv.getEnddatetxf().sendKeys(enddate);
			Reporter.log(startdate,true);
			Reporter.log(enddate,true);
			cinfv.getContsavebtn().click();
			String actstartdate = cinfv.getVrfystartdate().getText();
			Reporter.log(actstartdate,true);
			System.out.println(actstartdate);
			if(actstartdate.contains(startdate)) {
				System.out.println(startdate  + " date is verified");		
				}else {
					System.out.println(startdate  + " date is not verified");
				}
			String actenddate =cinfv.getVrfyenddate().getText();
			Reporter.log(actenddate,true);
			System.out.println(actenddate);
			if(actenddate.contains(enddate)) {
				System.out.println(enddate+ " date is verified");		
				}else {
					System.out.println(enddate  + " date is not verified");
			
				}}
			@Test
			public void createProduct() throws Throwable {
			
				int n = ju.getRandomnumber();
				//ExcelUtility1 eu1=new ExcelUtility1();
				String prodname =eu1.getDataFromExcel("assignment1",4, 1).toString()+n;
				HomeVtiger hv=new HomeVtiger(driver);
				hv.getProdlnk().click();
				ProdVtiger ov=new ProdVtiger(driver);
				ov.getCretprod().click();
				ProdInfoVtiger oinfo=new ProdInfoVtiger(driver);
				oinfo.createprod(prodname);
				String prodtext = oinfo.getPrdmsg().getText();
				if(prodtext.contains(prodname))
				{
					System.out.println("====pass==");
				}
				else
					System.out.println("=====fail=====");
			
		}
			@Test
			public void createOPportunity()throws Throwable {
				
				int n =ju.getRandomnumber();
				String orgname =eu1.getDataFromExcel("assignment1",1,1)+n;
				String optname =eu1.getDataFromExcel("assignment1",1,2)+n;
				HomeVtiger hv=new HomeVtiger(driver);
				hv.getOrglnk().click();
				//org should be created
				OrgInfoVtiger oit=new OrgInfoVtiger(driver);
				oit.createOrgname(orgname,"workspace");
				Thread.sleep(2000);
				OrgVtiger ov=new OrgVtiger(driver);
				
				String orgdata = ov.getHeadermsg().getText();
				System.out.println(orgdata);
				//verify orgname
				if(orgdata.contains(orgname))
				{
					System.out.println(orgname+"is created so ====PASS");
				}
				else
					System.out.println(orgname+"is created so=====FAIL");
				Thread.sleep(4000);
				
			    //opportunity
				hv.getOpplink().click();
				OpportunityVtiger oppv=new OpportunityVtiger(driver);
				oppv.getCrtopp().click();
				OpportunityInfo oinfo=new OpportunityInfo(driver);
				oinfo.getOppname().sendKeys(optname);
				oinfo.getAddwin().click();
				oinfo.switchwindow(driver,"module=Accounts");
				oinfo.getSrchtxtf().sendKeys(orgname);
				oinfo.getSrchbtn().click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
				oinfo.switchwindow(driver,"Potentials&action");
				Thread.sleep(2000);
				oinfo.getSavebtn().click();
				
				  //opptext = driver.findElement(By.id("mouseArea_Opportunity Name")).getText();
				  String headtext =oinfo.getHeadmsg().getText();
				  if(headtext.contains(optname)) { System.out.println("======pass==========");
				  } else System.out.println("===========fail=========");
				 
				
			}
			@Test
			public void sampleTest()
			{
				System.out.println("jenkin checking");
				String url = System.getProperty("url");
				String un = System.getProperty("un");
				String pwd = System.getProperty("pwd");
				System.out.println(url);
				System.out.println(un);
				System.out.println(pwd);
			}

}
