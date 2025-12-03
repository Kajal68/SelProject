 package DemoWebShopPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	@FindBy(how = How.ID, using = "Email")
	private WebElement emailInput;

	@FindBy(how = How.ID, using = "Password")
	private WebElement passwordInput;

	@FindBy(how = How.XPATH, using = "//input[@value='Log in']")
	private WebElement loginButton;

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void login(String username, String password) {
		emailInput.sendKeys(username);
		passwordInput.sendKeys(password);

	}

	public void clickOnLogIn() {
		loginButton.click();
	}
}
