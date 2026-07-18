package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Vertical_Module {
	private WebDriver driver;
	private Actions a;
	
	//public Actions a = new Actions(driver);
	
	@FindBy(xpath = "(//a[text()='Verticals'])[1]")
	WebElement v;
	
	@FindBy(xpath = "//strong[text()='Trading']")
	WebElement t;
	
	@FindBy(xpath = "(//a[text()='Stock Trading'])[1]")
	WebElement t1;
	
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/algo-trading-app-development-company'])[1]")
	WebElement t2;
	
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/paper-trading-app-development-company'])[1]")
	WebElement t3;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/custom-trading-software-development-company'])[1]")
	WebElement t4;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/cfd-trading-app-development-company'])[1]")
	WebElement t5;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/webportal-trading-development'])[1]")
	WebElement t6;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/stock-trading-development-in-massachusetts'])[1]")
	WebElement t7;
	
	@FindBy(xpath = "//strong[text()='Retail and Ecommerce']")
	WebElement re ;
	
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/ecommerce-web-development-company'])[2]")
	WebElement re1 ;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/ecommerce-app-development'])[1]")
	WebElement re2;
	
	@FindBy(xpath = "//strong[text()='Healthcare']")
	WebElement h;
	
	@FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/diet-and-nutrition-app-developement'])[1]")
	WebElement h1;
	
	@FindBy(xpath =   "(//a[@href='https://www.tranktechnologies.com/health-tracking-app'])[1]")
	WebElement h2;
	
	@FindBy(xpath = "//strong[text()='Fintech']")
	WebElement f;
	
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/pos-software-development-company'])[1]")
	WebElement f1;
	
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/cryptocurrency-mobile-app-development-company'])[1]")
	WebElement f2;
	
	@FindBy(xpath = "//strong[text()=\"Custom App\"]")
	WebElement ca;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/desktop-application-development-company\"])[1]")
	WebElement ca1;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/custom-crm-development-company\"])[1]")
	WebElement ca2;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/hrm-application-development-company\"])[1]")
	WebElement ca3;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/erp-app-development-company\"])[1]")
	WebElement ca4;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/travel-mobile-app-development-company\"])[1]")
	WebElement ca5;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/e-learning-mobile-app-development-company\"])[1]")
	WebElement ca6;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/dating-app-development-company\"])[1]")
	WebElement ca7;
	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/real-estate-mobile-app-development-company\"])[1]")
	WebElement ca8;
	
	@FindBy(xpath = 	"(//a[@href=\"https://www.tranktechnologies.com/usa/custom-crm-development-company-usa\"])[1]")
	WebElement ca9;
	
	public Vertical_Module(WebDriver driver)
	{
		this.driver= driver;
		this.a=new Actions(driver);
		PageFactory.initElements(driver, this);
		
	}
 public void verticalmouseover()
 {
	 a.moveToElement(v).perform();
 }
 public void tradingmouseover()
 {
	 a.moveToElement(t).perform();
 }
 public void retailandcommercemouseover ()
 {
	 a.moveToElement(re).perform();
 }
 public void healthcare_mouseover() {
	 a.moveToElement(h).perform();
 }
 public void fintech_mouseover()
 {
	 a.moveToElement(f).perform();
 }
 public void Cutom_App_mouseover()
	 {
		 a.moveToElement(ca).perform();
	 }
 public void trading_module_clicking() throws InterruptedException{
	    WebElement t_list[]= {t1,t2,t3,t4,t5,t6,t7};
	    for (int i=0;i<t_list.length;i++)
	    {
	    	 verticalmouseover();
	         Thread.sleep(5000);
	         tradingmouseover();
	         Thread.sleep(2000);
	         t_list[i].click();
	         Thread.sleep(2000);
	         driver.navigate().back();
	    }
	}

 
 public void retail_module_clicking() throws InterruptedException{
	    WebElement re_list[]= {re1,re2};
	    for (int i=0;i<re_list.length;i++)
	    {
	        verticalmouseover();
	        Thread.sleep(5000);
	        retailandcommercemouseover();   
	        Thread.sleep(2000);
	        re_list[i].click();
	        Thread.sleep(2000);
	        driver.navigate().back(); 
	    }
	}

	public void healthcare_module_clicking() throws InterruptedException{
	    WebElement h_list[]= {h1,h2};
	    for (int i=0;i<h_list.length;i++)
	    {
	        verticalmouseover();
	        Thread.sleep(5000);
	        healthcare_mouseover();   
	        Thread.sleep(2000);
	        h_list[i].click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	    }
	}

	public void fintech_module_clicking() throws InterruptedException{
	    WebElement f_list[]= {f1,f2};
	    for (int i=0;i<f_list.length;i++)
	    {
	        verticalmouseover();
	        Thread.sleep(5000);
	        fintech_mouseover();   
	        Thread.sleep(2000);
	        f_list[i].click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	    }
	}

	public void custom_module_clicking() throws InterruptedException{
	    WebElement ca_list[]= {ca1,ca2,ca3,ca4,ca5,ca6,ca7,ca8,ca9};
	    for (int i=0;i<ca_list.length;i++)
	    {
	        verticalmouseover();
	        Thread.sleep(5000);
	        Cutom_App_mouseover();   
	        Thread.sleep(2000);
	        ca_list[i].click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	    }
	}
}
