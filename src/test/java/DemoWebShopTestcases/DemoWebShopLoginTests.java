package DemoWebShopTestcases;

import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import DemoWebShopPageObjects.CheckoutPage;
import DemoWebShopPageObjects.ComputerPage;
import DemoWebShopPageObjects.HomePage;
import DemoWebShopPageObjects.LoginPage;
import DemoWebShopPageObjects.ShoppingCartPage;
import Utilities.Log;
import Utilities.Utility;

public class DemoWebShopLoginTests extends BaseTest {
	public static Logger logger;

	@Test(priority = 1, description = "Login into demo web shop app")
	public void Verify_Userlogin_Into_Demo_Web_Shop_App() {
		configProperties = Utility.readProperties();
		logger = LogManager.getLogger(Log.class);
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(configProperties.getProperty("username"), configProperties.getProperty("password"));
		logger.info("Logging in with email: " + configProperties.getProperty("username") + " and password: "
				+ configProperties.getProperty("password"));
		loginPage.clickOnLogIn();
		System.out.println("Logging in with email: " + configProperties.getProperty("username") + " and password: "
				+ configProperties.getProperty("password"));

	}

	@Test(priority = 2)
	public void Verify_Menu_Items_On_Home_Page() {

		HomePage homePage = new HomePage(driver);
		homePage.displayMenuItems();
		logger.info("Successfully displayed the names of menu items and the total count of menu items.");
		System.out.println("Successfully displayed the names of menu items and the total count of menu items.");

	}

	@Test(priority = 3)
	public void Verify_Captured_Screenshot_Of_Home_Page() throws IOException {
		HomePage homePage = new HomePage(driver);
		homePage.scrollDown(driver);
		homePage.captureScreenshot(driver);
		logger.info("Successfully captured the screenshot");
		System.out.println("Successfully captured screenshot");
	}

	@Test(priority = 4)
	public void Verify_Build_your_own_expensive_computer_page() throws InterruptedException {
		ComputerPage computerPage = new ComputerPage(driver);
		computerPage.scrollDown(driver);
		computerPage.clickOnComputer();
		computerPage.selectProcessor();
		computerPage.selectRAM();
		computerPage.selectHDD();
		computerPage.selectSoftware();
		computerPage.enterQTY();
		computerPage.addToCart();
		logger.info("Successfully added product into cart");
		System.out.println("Successfully added product into cart");

	}

	@Test(priority = 5)
	public void Verify_Shopping_cart_page() throws InterruptedException {
		ShoppingCartPage shopcartPage = new ShoppingCartPage(driver);
		shopcartPage.scrollUp(driver); //
		shopcartPage.MouseHover(driver);
		shopcartPage.selectProduct();
		shopcartPage.selectCountry();
		shopcartPage.acceptTerms();
		shopcartPage.clickOnCheckout();
		logger.info("Successfully accepted terms and conditions on Shopping Cart page");
		System.out.println("Successfully accepted terms and conditions on Shopping Cart page");

	}

	@Test(priority = 6)
	public void Verify_Confirmation_order_on_Checkout_Page() {

		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.verifyCheckOutPage();
		checkout.verifyConfirmationMsg();
		logger.info("Successfully confirmed your order");
		System.out.println("Successfully confirmed your order");

	}
}
