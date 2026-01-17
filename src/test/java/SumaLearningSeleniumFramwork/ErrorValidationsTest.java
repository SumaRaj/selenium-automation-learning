package SumaLearningSeleniumFramwork;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import SumaLearningSeleniumFramwork.pageobjects.CartPage;
import SumaLearningSeleniumFramwork.pageobjects.CheckoutPage;
import SumaLearningSeleniumFramwork.pageobjects.ConfirmationPage;
import SumaLearningSeleniumFramwork.pageobjects.LandingPage;
import SumaLearningSeleniumFramwork.pageobjects.ProductCatalog;
import TestComponents.BaseTest;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"})
	public void LoginErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

				
		landingPage.loginApplication("Suma@gml.com", "SumaTest1");
		landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email  password.", landingPage.getErrorMessage());

	}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		String productName = "ADIDAS ORIGINAL";
		ProductCatalog productCatalog = landingPage.loginApplication("sumatest123@gmail.com", "Automation1");
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.adddProductToCart(productName);
		CartPage cartPage = productCatalog.goToCart();

		Boolean match = cartPage.VerifyProductDisplay("ADDIDA ORIGINAL1");
		Assert.assertFalse(match);

		
		

	}

}
