package SeleniumTesting.Tests;

import static org.testng.Assert.assertTrue;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumTesting.pageobjects.CartPage;
import SeleniumTesting.pageobjects.CheckOutPgae;
import SeleniumTesting.pageobjects.ConfirmationPage;
import SeleniumTesting.pageobjects.LandingPage;
import SeleniumTesting.pageobjects.ProductCatalogue;

public class StandaloneTest {
	


	@Test
	public void submitOrder() {
		String productname="AUTOMATION 8";
		String CountryName="India";		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		LandingPage landing=new LandingPage(driver);
		landing.goTo();
		ProductCatalogue ProductCatalogue=landing.login("navya@gmail.com", "Dheryan@1605");
		List<WebElement>products=ProductCatalogue.getProductList();
		ProductCatalogue.addProductToCart(productname);
		CartPage cartselection=ProductCatalogue.goToCart();
		
		cartselection.clickcart();
		Boolean match=cartselection.verifyItemsDisplay(productname);
		Assert.assertTrue(match);
		CheckOutPgae checkout=cartselection.checkout();
		checkout.selecctcountry(CountryName);
		ConfirmationPage confirm= checkout.submitOrder();
		String message=confirm.getConfirmmessage();
Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
driver.close();
//





	}
}
