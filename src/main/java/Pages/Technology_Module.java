package Pages;

import java.awt.PageAttributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Technology_Module {
	private WebDriver driver;
	private Actions a;
	
	@FindBy(xpath = "(//i[@class=\"fa fa-chevron-down\"])[3]")
	WebElement T;
	@FindBy(xpath = "//strong[text()=\"eCommerce Development\"]")
	WebElement D;	
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/magento-development\"])[1]")
	WebElement D1;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/opencart-development\"])[1]")
	WebElement D2;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/codeigniter-development\"])[1]")
	WebElement D3;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/wordpress-development\"])[1]")
	WebElement D4;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/big-commerce\"])[1]")
	WebElement D5;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/shopify-development\"])[1]")
	WebElement D6;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/cs-cart-development\"])[1]")
	WebElement D7;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/node-js-development\"])[1]")
	WebElement D8;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/nopcommerce-design-and-development-company\"])[1]")
	WebElement D9;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/woocommerce-development\"])[1]")
	WebElement D10;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/laravel-development\"])[1]")
	WebElement D11;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/prestashop-development\"])[1]")
	WebElement D12;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/drupal-development\"])[1]")
	WebElement D13;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/wix-development\"])[1]")
	WebElement D14;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/joomla-development\"])[1]")
	WebElement D15;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/react-js-development\"])[1]")
	WebElement D16;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/express-js-development\"])[1]")
	WebElement D17;
	@FindBy(xpath = "//strong[text()=\"Mobile App Development\"]")
	WebElement Ma;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/react-native-mobile-app-development\"])[1]")
	WebElement Ma1;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/enterprise-mobile-app-development\"])[1]")
	WebElement Ma2;
	@FindBy(xpath =  "(//a[@href=\"https://www.tranktechnologies.com/xamarin-mobile-app-development\"])[1]")
	WebElement Ma3;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/kotlin-mobile-app-development\"])[1]")
	WebElement Ma4;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/flutter-mobile-app-development\"])[1]")
	WebElement Ma5;
	@FindBy(xpath =  "(//a[@href=\"https://www.tranktechnologies.com/ionic-mobile-app-development\"])[1]")
	WebElement Ma6;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/swift-mobile-app-development\"])[1]")
	WebElement Ma7;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/appointment-booking-development\"])[1]")
	WebElement Ma8;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/about\"])[1]")
	WebElement A;
	public Technology_Module(WebDriver driver)
	{
		this.driver=driver;
		this.a=new Actions(driver);
		PageFactory.initElements(driver, this )	;	
	}
	public void Technologymouseover()
	{
		a.moveToElement(T).perform();
	}
	public void Developmentmouseover()
	{
		a.moveToElement(D).perform();
	}
	public void Mobileappmouseover()
	{
		a.moveToElement(Ma).perform();
	}
	public void Aboutmouseover()
	{
		a.moveToElement(A).perform();
	}
	public void Development_Module_Clicking() throws InterruptedException{
		WebElement D_list[]= {D1,D2,D3,D4,D5,D6,D7,D8,D9,D10,D11,D12,D13,D14,D15,D16,D17};
		for (int i=0;i<D_list.length;i++)
		{
			Technologymouseover();
			Thread.sleep(5000);
			Developmentmouseover();
			Thread.sleep(5000);
			D_list[i].click();
			Thread.sleep(5000);
			driver.navigate().back();
		}
	}
		public void Mobile_Module_Clicking() throws InterruptedException{
			WebElement Ma_list[]= {Ma1,Ma2,Ma3,Ma4,Ma5,Ma6,Ma7,Ma8};
			for (int i=0;i<Ma_list.length;i++)
			{
				Technologymouseover();
				Thread.sleep(5000);
				Mobileappmouseover();
				Thread.sleep(5000);
				Ma_list[i].click();
				Thread.sleep(5000);
				driver.navigate().back();
			}
		}
			public void About_Module_Clicking() throws InterruptedException{
				Aboutmouseover();
				Thread.sleep(3000);
				A.click();
				driver.navigate().back();
				System.out.println("Passed");
			}
	}

