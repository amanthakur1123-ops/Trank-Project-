package Test;

import org.testng.annotations.Test;

import Base.BaseTest1;
import Pages.Contact_Module;
import Pages.Technology_Module;

public class Contact extends BaseTest1 {
	@Test
	public void Contactus_test() throws InterruptedException {
		Contact_Module contactUsPage = new Contact_Module(driver);
		contactUsPage.fillContactForm(
			"Amandeep ",           // name
			"Amanqa@12gmail.com",    // email
			"123456"     ,            // OTP
			"Trank Technologies",    // company
			"+919418655412",            // phone
			"For QA eEsting Testng" // message
			
		);
	}
	@Test
	public void Port_test() throws InterruptedException {
		Thread.sleep(3000);
		Contact_Module a =new Contact_Module (driver);
		a.Port_Module_Clicking();
	}
	
	}
