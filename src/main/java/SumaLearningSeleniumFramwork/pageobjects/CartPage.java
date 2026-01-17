package SumaLearningSeleniumFramwork.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".cartSection h3")
	private List<WebElement> productTitles;

	@FindBy(css = ".totalRow button")
	WebElement checkout;

	public Boolean VerifyProductDisplay(String productName) {

		Boolean match = productTitles.stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
		return match;

	}

//driver.findElement(By.cssSelector(".totalRow button")).click();

	public CheckoutPage goToCheckout() {
		checkout.click();
		return new CheckoutPage(driver);

	}

}
