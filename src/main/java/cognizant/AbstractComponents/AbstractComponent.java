package cognizant.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cognizant.pageobject.CartPage;

public class AbstractComponent {

	WebDriver driver;
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	public AbstractComponent(WebDriver driver) {
		
		this.driver=driver;
	}
	
	public void waitForElementToAppear(By findby) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		//List<WebElement> products= driver.findElements(By.cssSelector(".mb-3"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	
	public CartPage goToCartPage() {
		cartHeader.click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
		
		
	}
	
	public void waitForElementToDisappear(WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));

		
	}

}
