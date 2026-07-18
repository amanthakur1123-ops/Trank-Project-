package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Contact_Module {
	
	public WebDriver driver ;
	public Actions a;
	//For testing purpose 
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/contact-us\"])[1]")
	WebElement Contactus;
	@FindBy(xpath = "(//input[@placeholder=\"Your Name\"])[2]")
	WebElement Name ;
	@FindBy(xpath = "(//input[@placeholder=\"Your Mail\"])[2]")
	WebElement Email;
	@FindBy(xpath = "(//input[@placeholder=\"Enter OTP\"])[2]")
	WebElement OTP;
	@FindBy(xpath = "(//input[@placeholder=\"Your Company\"])[2]")
	WebElement Company;
	@FindBy(xpath = "(//select[@class='form-control'])[2]")
	WebElement Service ;
	@FindBy(xpath = "(//input[@placeholder=\"Your Phone\"])[2]")
	WebElement Phone ;
	@FindBy(xpath = "(//textarea[@placeholder=\"Message\"])[2]")
	WebElement Message ;
	@FindBy(xpath = "//input[@class=\"cm-form-submit cm-prim-bg cm-white-col\"]")
	WebElement Submit;
	@FindBy(xpath = "//a[@href=\"https://www.tranktechnologies.com/portfolio\"]")
	WebElement P;
	public Contact_Module(WebDriver driver)
	{
		this.driver=driver;
		this.a=new Actions(driver);
		PageFactory.initElements(driver, this )	;	
	}
	public void Portmouseover() 
	{
		a.moveToElement(P).perform();
	}
	public void fillContactForm(String name, String email,String OTP, String company, String phone, String message) throws InterruptedException {
		Contactus.click();
		this.Name.sendKeys(name);
		this.Email.sendKeys(email);
		this.OTP.sendKeys(OTP);
		this.Company.sendKeys(company);
		Select drp = new Select(Service);
		drp.selectByVisibleText("Web Development");
		this.Phone.sendKeys(phone);
		this.Message.sendKeys(message);
		Submit.click();
		Thread.sleep(5000);
		driver.navigate().back();
	}
	public void Port_Module_Clicking() throws InterruptedException {
		Portmouseover();
		Thread.sleep(3000);
		P.click();
		Thread.sleep(3000);
		driver.navigate().back();
		System.out.println("Portfolio page opened successfully");
	}
}


