package advanceseleniumBASECLASS;




import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.GenericUtility.BaseClass;
import com.comcast.crm.GenericUtility.ExcelUtility;
import com.comcast.crm.ObjectRepoUtility.CreateCampaignPage;
import com.comcast.crm.ObjectRepoUtility.HomePage;



@Listeners(com.comcast.crm.ListernersUtility.Listeners.class)
public class CreateCampaignTest extends BaseClass {
	
		@Test
		
		public void createCampaignWithMandatoryDetails() throws Throwable {
				// Creating objects of Utilities
				ExcelUtility elib = new ExcelUtility();
				
				
				//Reading Data from Excel Sheet
				String campname = elib.toReadDataFromExcel("Sheet2", 1, 0);
				String targetsize = elib.toReadDataFromExcel("Sheet2", 1, 1);
				
								
				// Clicking on Create Campaign Page on Home Page
				HomePage hpg = new HomePage(driver);   
				hpg.getCcBtn().click();
				
				// Creating Campaign
				CreateCampaignPage ccp = new CreateCampaignPage(driver);
				ccp.createCampaignWithMandatoryDetails(campname,targetsize);
				
				hpg.getVerifyToastMsg();
				
	}
}
		
	