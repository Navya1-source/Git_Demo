package SeleniumTesting.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumTesting.pageobjects.CartPage;

public class AbstractComponents {

	WebDriver driver;

	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(css="button[routerlink*='cart']")
	WebElement cartHeader;
	
	public void waitelementtobeapprear(By findby)
	{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	
	public void waitForElementToDisappear(By findby)
	{
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(5));
		 wait1.until(ExpectedConditions.invisibilityOfElementLocated(findby));
	}
	
	public CartPage goToCart()
	{
		cartHeader.click();
		CartPage cartselection=new CartPage(driver);
		return cartselection;
	}
	
	  
	}

