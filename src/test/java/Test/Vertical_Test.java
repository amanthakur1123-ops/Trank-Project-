package Test;

import org.testng.annotations.Test;

import Base.BaseTest1;
import Pages.Vertical_Module;

public class Vertical_Test extends BaseTest1 {
	
	
	@Test
	public void trading_test() throws InterruptedException {
	Vertical_Module a = new Vertical_Module(driver);
   Thread.sleep(5000);
a.trading_module_clicking();
}
	@Test
	public void retail_test() throws InterruptedException {
		Vertical_Module a = new Vertical_Module(driver);
	   Thread.sleep(5000);
	a.retail_module_clicking();
}
	@Test
	public void healthcare_test() throws InterruptedException {
		Vertical_Module a = new Vertical_Module(driver);
	   Thread.sleep(5000);
	a.healthcare_module_clicking();
	}
	@Test
	public void fintech_test() throws InterruptedException {
		Vertical_Module a = new Vertical_Module(driver);
	   Thread.sleep(5000);
	a.fintech_module_clicking();
	}
	@Test
	public void custom_test() throws InterruptedException {
		Vertical_Module a = new Vertical_Module(driver);
	   Thread.sleep(5000);
	a.custom_module_clicking();
}
}


