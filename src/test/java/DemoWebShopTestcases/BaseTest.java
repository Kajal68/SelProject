package DemoWebShopTestcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;

import DemoWebShopPageObjects.CheckoutPage;
import DemoWebShopPageObjects.ComputerPage;
import DemoWebShopPageObjects.HomePage;
import DemoWebShopPageObjects.LoginPage;
import DemoWebShopPageObjects.ShoppingCartPage;
import Utilities.Log;
import Utilities.ScreenshotUtils;
import Utilities.Utility;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class BaseTest {

	protected WebDriver driver;
	protected LoginPage loginPage;
	protected HomePage homePage;
	protected ComputerPage computerPage;
	protected ShoppingCartPage shopcartPage;
	protected Properties configProperties;

	private static Logger logger = LogManager.getLogger(Log.class);

	@BeforeTest
	public void setup() {
		configProperties = Utility.readProperties();
		String browser = configProperties.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver","C:\\Users\\PRIME\\Downloads\\Driver\\chromedriver-win32\\chromedriver-win32\\chromedriver.exe");

			driver = new ChromeDriver();
	//		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(500));
			driver.manage().window().maximize();

		} else if (browser.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\PRIME\\Downloads\\msedgedriver.exe");
			driver = new EdgeDriver();
		//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(500));
			driver.manage().window().maximize();

		} else {
			throw new IllegalArgumentException("Invalid browser specified in config.properties");
		}

		driver.get(configProperties.getProperty("url"));

		System.out.println("Successfully launched browser url");

	}

	@AfterMethod
	public void captureScreenshot(ITestResult testResult) throws IOException {
		/*
		 * Take screenshot on test case success if (testResult.getStatus() ==
		 * ITestResult.SUCCESS) { ScreenshotUtils.captureScreenshot(driver); }
		 */
		if (testResult.getStatus() == ITestResult.FAILURE) {
			ScreenshotUtils.captureScreenshot(driver);
		}
	}

	@AfterTest
	public void closebrowser() {
		driver.quit();
	}

}
