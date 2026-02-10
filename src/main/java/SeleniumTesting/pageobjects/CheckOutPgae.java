package SeleniumTesting.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumTesting.AbstractComponents.AbstractComponents;

public class CheckOutPgae extends AbstractComponents {
	WebDriver driver;

	public CheckOutPgae(WebDriver driver) {
		super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
		
	}

	@FindBy(css="[placeholder='Select Country']")
	WebElement Country;
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement SelectCountry;
	@FindBy(css=".action__submit")
	WebElement submit;
	By results= By.cssSelector(".ta-results");
	
	public void selecctcountry(String CountryName)
	{
		Actions a=new Actions(driver);
		a.sendKeys(Country, CountryName).build().perform();
		waitelementtobeapprear(results);
		SelectCountry.click();
	}
	public ConfirmationPage submitOrder()
	{
		submit.click();
		ConfirmationPage confirm= new ConfirmationPage(driver);
		return confirm;
	}
	
	
}
