package SeleniumTesting.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import SeleniumTesting.AbstractComponents.AbstractComponents;

public class ProductCatalogue  extends AbstractComponents {
	 WebDriver driver;
	 
	 public ProductCatalogue(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	 }
	 @FindBy(css=".mb-3")
	 List<WebElement> products;
	 By productsBy=By.cssSelector(".mb-3");
	 By addToCart=By.className("fa-shopping-cart");
	 By toastmessage=By.id("toast-container");
	 
	 public List<WebElement> getProductList()
	 {
		 waitelementtobeapprear(productsBy);
		 return products;
		 
	 }
	 public WebElement getProductName(String productname)
	 {
		 WebElement prod=getProductList().stream()
			        .filter(product -> product.findElement(By.cssSelector("b"))
			        .getText().trim().equalsIgnoreCase(productname)).findFirst().orElseThrow(); 
		 return prod;
	 }
	 public void addProductToCart(String productname)
	 {
		 WebElement prod=getProductName(productname);
			prod.findElement(addToCart).click();
			waitForElementToDisappear(toastmessage);
	 }
	 
	
	 
}
	
	
