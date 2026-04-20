package cognizant;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.internal.BaseClassFinder;

import cognizant.pageobject.CartPage;
import cognizant.pageobject.CheckoutPage;
import cognizant.pageobject.ConfirmationPage;
import cognizant.pageobject.LandingPage;
import cognizant.pageobject.ProductCatalogue;
import cognizant.testcomponent.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	@Test
	private void submitOrder() throws IOException, InterruptedException {
		
		String productName = "ZARA COAT 3";
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.manage().window().maximize();
		
		//driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		//LandingPage landingPage = new LandingPage(driver);
		LandingPage landingPage= launchApplication();
		//landingPage.goTO();
		ProductCatalogue productCatalogue=landingPage.loginApplication("dehankarajinkya12@gmail.com", "Aji@123456");
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		
		List<WebElement> products= productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage=productCatalogue.goToCartPage();
		
		Boolean match=cartPage.verifyproductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		String confirmMassage=confirmationPage.getConfirmationMassege();
		Assert.assertTrue(confirmMassage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();
		
		





	}
}