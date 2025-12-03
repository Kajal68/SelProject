package Utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

	public static String captureScreenshot(WebDriver driver) throws IOException {
		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String fileName= "C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\HCLSeleniumCapstoneProject\\src\\test\\resources\\Screenshots\\" 
				+ "TestFail-Screenshot-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss")) + ".png";
		
		
//		String fileName = "TestFail-Screenshot-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss")) + ".png";
		File destFile = new File(fileName);
		FileHandler.copy(scrFile, destFile);
		System.out.println("Screenshot captured at " + destFile.getAbsolutePath());
		return fileName;
	}
}
