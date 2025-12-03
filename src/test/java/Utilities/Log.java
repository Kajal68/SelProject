package Utilities;


import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Log {
	public static WebDriver driver;
	public static Logger logger;
	public static void main(String[] args) {

		logger= LogManager.getLogger(Log.class);
	
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\PRIME\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		logger.info("Logged into Myntra");
		try {
			boolean text= driver.findElement(By.xpath("//a[contains(text(),'Women')]")).isDisplayed();
		}
		catch(Exception e) {
			System.out.print(e.getMessage());
			logger.error("Exception occured", new Exception("Element Not Found"));
		}
		finally {
			driver.quit();
			logger.info("Quitting the driver");
		}
	}
}