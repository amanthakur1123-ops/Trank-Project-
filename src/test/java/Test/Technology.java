package Test;

import org.testng.annotations.Test;

import Base.BaseTest1;
import Pages.Technology_Module;

public class Technology {
	public class Technology_Test extends BaseTest1 {
		@Test
		public void Development_test() throws InterruptedException {
        Technology_Module a =new Technology_Module(driver);
        Thread.sleep(3000);
        a.Development_Module_Clicking();
}
		@Test
		public void Mobile_test() throws InterruptedException {
		Technology_Module a= new Technology_Module (driver);
		Thread.sleep(3000);
	   a.Mobile_Module_Clicking();
	}
		@Test
		public void About_test() throws InterruptedException {
			Thread.sleep(5000);
			Technology_Module a =new Technology_Module (driver);
			Thread.sleep(3000);
			a.About_Module_Clicking();
			
		}
}
}
