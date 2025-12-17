package advanceseleniumBASECLASS;


import org.testng.annotations.Test;

import com.comcast.crm.GenericUtility.BaseClass;


import com.comcast.crm.ObjectRepoUtility.CreateCampaignPage;
import com.comcast.crm.ObjectRepoUtility.HomePage;


public class CreateCampaignTest2 extends BaseClass{
	
	

		        @Test
				public void CreateCampaignWithMandatoryDetails() throws Throwable {
				
		        	
				
				//Reading Data from Excel Sheet
				String campname = elib.toReadDataFromExcel("Sheet2", 1, 0);
				String targetsize = elib.toReadDataFromExcel("Sheet2", 1, 1);
				
					
				// Clicking on Create Campaign Page on Home Page
				
				HomePage hpg = new HomePage(driver);   
				hpg.getCcBtn().click();
				
				// Creating Campaign
				CreateCampaignPage ccp = new CreateCampaignPage(driver);
				ccp.createCampaignWithMandatoryDetails(campname,targetsize);
				
				
				// Verify Toast Msg
				hpg.verifyToastMsg(driver, campname);
		
		        }
	}
