package bookTicket;

import org.testng.annotations.Test;

import element_Repository.HomePage;
import generic_Utility.BaseClass;

public class BookTicket extends BaseClass{
	
	@Test
	public void toBookTicketTC_001Test() {
		HomePage hp = new HomePage(driver);
		hp.getFromTx().sendKeys("Bengalore");
		hp.getToTx().sendKeys("Erode");
		
	}
	
	

}
