package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blog_Module {
	private WebDriver driver;
	private Actions a;
	@FindBy(xpath = "(//a[@href=\"https://www.tranktechnologies.com/blog/\"])[1]")
    WebElement B;
	@FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/app-development/'])[2]")
	WebElement B1;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/artificial-intelligence/'])[1]")
    WebElement B2;
    @FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/blog/category/content-marketing/'])[1]")
    WebElement B3;
    @FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/blog/category/crm-development/'])[1]")
    WebElement B4;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/digital-marketing/'])[1]")
    WebElement B5;
    @FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/blog/category/ecommerce-development/'])[5]")
    WebElement B6;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/email-marketing/'])[1]")
    WebElement B7;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/graphic-design/'])[3]")
    WebElement B8;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/software-it-company/'])[1]")
    WebElement B9;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/software-development/'])[1]")
    WebElement B10;
    @FindBy(xpath =  "(//a[@href='https://www.tranktechnologies.com/blog/category/ui-ux-design/'])[5]")
    WebElement B11;
    @FindBy(xpath = "(//a[@href='https://www.tranktechnologies.com/blog/category/web-development/'])[5]")
    WebElement B12;
    public Blog_Module(WebDriver driver)
	{
		this.driver= driver;
		this.a=new Actions(driver);
		PageFactory.initElements(driver, this);
		}
//    public void Blogmouseover()
//    {
//   	 a.moveToElement(B).perform();
//    }
    public void Blog_module_clicking() throws InterruptedException {
        WebElement B_list[] = {B1, B2, B3, B4, B5, B6, B7, B8, B9, B10, B11, B12};

        B.click();
        Thread.sleep(3000);

        for (int i = 0; i < B_list.length; i++) {
            B_list[i].click();
            Thread.sleep(3000);
            driver.navigate().back();
            Thread.sleep(2000);
            System.out.println("Blog category " + (i + 1) + " opened successfully");
        }
    }
}
