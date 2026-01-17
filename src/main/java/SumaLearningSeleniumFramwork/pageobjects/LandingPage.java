package SumaLearningSeleniumFramwork.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		// initialization
		this.driver = driver;
		PageFactory.initElements(driver, this); // initialize page factory

	}

	// WebElement userEmails = driver.findElement(By.id("userEmail"));
	@FindBy(id = "userEmail")
	WebElement userEmails;

	@FindBy(id = "userPassword")
	WebElement passwordElem;

	@FindBy(id = "login")
	WebElement submit;

	@FindBy(css ="[class*='flyInOut']")
	WebElement errorMessage;
	
	public ProductCatalog loginApplication(String email, String pass) {
		userEmails.sendKeys(email);
		passwordElem.sendKeys(pass);
		submit.click();
		ProductCatalog productCatalog = new ProductCatalog(driver);
		return productCatalog;

	}
	
	public String getErrorMessage() {
		waitForWebelementToBeAppear(errorMessage);
		return errorMessage.getText();
		
	}


	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}

}
