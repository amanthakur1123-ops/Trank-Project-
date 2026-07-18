package Test;

import org.testng.annotations.Test;

import Base.BaseTest1;
import Pages.Blog_Module;

public class Blog_Test extends BaseTest1 {
	@Test
	public void Development_test() throws InterruptedException {
		Blog_Module a = new Blog_Module(driver);
		Thread.sleep(3000);
		a.Blog_module_clicking();
	}
}