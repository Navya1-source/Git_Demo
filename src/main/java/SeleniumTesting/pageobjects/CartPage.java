package SeleniumTesting.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

import org.openqa.selenium.By;

import SeleniumTesting.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {
	WebDriver driver;
	By cartClick=By.cssSelector(".cartSection h3");
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartselection;
	@FindBy(xpath = "(//button[@type='button'])[2]") 
	WebElement checkout;
	 
	 public CartPage(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	 public void clickcart()
	 {
		 waitelementtobeapprear(cartClick);
	  
	}
	 public Boolean verifyItemsDisplay(String productName)
	 {
		 Boolean match= cartselection.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		 return match;
	 }
	 public CheckOutPgae checkout()
	 {
		 checkout.click();
		 CheckOutPgae checkout=new CheckOutPgae(driver);
		 return checkout;
	 }
	 
}



