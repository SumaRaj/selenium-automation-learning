package SumaLearningSeleniumFramwork;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SumaLearningSeleniumFramwork.pageobjects.CartPage;
import SumaLearningSeleniumFramwork.pageobjects.CheckoutPage;
import SumaLearningSeleniumFramwork.pageobjects.ConfirmationPage;
import SumaLearningSeleniumFramwork.pageobjects.LandingPage;
import SumaLearningSeleniumFramwork.pageobjects.OrderPage;
import SumaLearningSeleniumFramwork.pageobjects.ProductCatalog;
import TestComponents.BaseTest;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	
	public WebDriver driver;
	
 String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider="getData", groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

	
		ProductCatalog productCatalog = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.adddProductToCart(input.get("product"));
		CartPage cartPage = productCatalog.goToCart();

		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);

		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String msg = confirmationPage.verifyConfirmationMessage();
		Assert.assertTrue(msg.equalsIgnoreCase("Thankyou for the order."));
		

	}
@Test(dependsOnMethods = {"submitOrder()"})

public void OrderHistoryTest() {
	ProductCatalog productCatalog = landingPage.loginApplication("Suma@gmail.com", "SumaTest1");
	OrderPage orderPage = productCatalog.goToOrderPage();
	Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	
}


@DataProvider
public Object[][] getData() throws IOException {
/*	HashMap<String, String> map = new HashMap<String, String> ();
	map.put("email", "Suma@gmail.com");
	map.put("password", "SumaTest1");
	map.put("product", "ADIDAS ORIGINAL");
	
	HashMap<String, String> map1 = new HashMap<String, String> ();
	map1.put("email", "sumatest123@gmail.com");
	map1.put("password", "Automation1");
	map1.put("product", "ADIDAS ORIGINAL"); */
	
	List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\Data\\PurchaseOrder.json");
	
	return new Object[][]  {{data.get(0)}, {data.get(1)}}; 



//@DataProvider
//public Object[][] getData() {
//return	new Object[][] {{"Suma@gmail.com", "SumaTest1", "ADIDAS ORIGINAL"}, {"sumatest123@gmail.com","Automation1","Automation 8"}};
//}


}
}

