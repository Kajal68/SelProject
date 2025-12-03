package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class Utility {
	private static Properties prop;
	private static WebDriver driver;

	public static Properties readProperties() {
		prop = new Properties();
		String filePath = "C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\HCLSeleniumCapstoneProject\\src\\main\\java\\ConfigurationFiles\\config.properties";
		try (InputStream input = new FileInputStream(filePath)) {
			prop.load(input);

		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

	public static WebDriver getDriver() {
		return driver;
	}

	public static void setDriver(WebDriver driver) {
		Utility.driver = driver;
	}
}

/*
 * public static Properties readProperties(String propertiesFile) { Properties
 * props = new Properties(); InputStream input = null; try { String filePath =
 * "C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\SeleniumProjectTask\\src\\main\\java\\propertiesfiles\\config.properties";
 * 
 * input = new FileInputStream(filePath); props.load(input); } catch
 * (IOException e) { e.printStackTrace(); } finally { if (input != null) { try {
 * input.close(); } catch (IOException e) { e.printStackTrace(); } } } return
 * props; }
 */
