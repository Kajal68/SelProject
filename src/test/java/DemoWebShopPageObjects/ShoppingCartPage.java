package DemoWebShopPageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ShoppingCartPage {
	
	@FindBy(xpath = "//div[@class='header-links']//ul//li[3]")
	private WebElement shoppingCart;

	@FindBy(xpath = "//input[@value='Go to cart']")
	private WebElement Gotocart;

	@FindBy(xpath = "//tr//td//input[@type='checkbox']")
	private WebElement selectProduct;

	@FindBy(xpath = "//*[contains(text(),'Country:')]")
	private WebElement country_label;

	@FindBy(className = "country-input")
	private WebElement select_country;

	@FindBy(xpath = "//div[@class='terms-of-service']")
	private WebElement terms_and_condition;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	private WebElement accepts_terms;

	@FindBy(xpath = "//div[@class='checkout-buttons']")
	private WebElement checkout;

	public ShoppingCartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void scrollUp(WebDriver driver)  {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(800, 0)");
		
	}

	
	public void MouseHover(WebDriver driver) throws InterruptedException {

		Actions action = new Actions(driver);
		action.moveToElement(shoppingCart).perform();
		action.clickAndHold();
		Thread.sleep(2000);
		Gotocart.click();
		Thread.sleep(2000);
	}

	public void selectProduct() {
		selectProduct.click();
	}

	public void selectCountry() {
		System.out.println("Verified label name :  " + country_label.getText());

		Select select = new Select(select_country);
//		select.selectByValue("India");
		select.selectByVisibleText("India");

	}

	public void acceptTerms() {
		System.out.println("Verified agreement :  " + terms_and_condition.getText());
		accepts_terms.click();
	}
	
	public void clickOnCheckout() {
		checkout.click();
	}
	
}
