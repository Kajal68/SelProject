package DemoWebShopPageObjects;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.TestNG;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Utilities.ExtentHtmlReporter;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;

public class HomePage extends ExtentHtmlReporter {
	WebDriver driver;
	
    @FindBy(css = "ul.top-menu > li")
    private List<WebElement> menuItems;

    public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

    public void displayMenuItems() {
        System.out.println("Total number of menu items: " + menuItems.size());
        for (WebElement menuItem : menuItems) {
            System.out.println(menuItem.getText());
        }
    }

public void scrollDown(WebDriver driver) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0, 500)");
}

public void captureScreenshot(WebDriver driver) {
    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    try {
    	String filePath = "C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\HCLSeleniumCapstoneProject\\src\\test\\resources\\TakeScreenhots\\catpuredsanp.png";
        FileUtils.copyFile(screenshot, new File(filePath));
//        test.log(Status.PASS, "Test Failed", MediaEntityBuilder.createScreenCaptureFromPath(filePath).build());

    } catch (IOException e) {
        e.printStackTrace();
    }
}

//Tried below method however it didn't worked
public void compareScreenshot() {
    File expected = new File("C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\SeleniumProjectTask\\src\\test\\resources\\TakeScreenhots\\capturedsnap.png");
    File actual = new File("C:\\Users\\PRIME\\eclipse-workspace\\SeleniumTraining\\SeleniumProjectTask\\src\\test\\resources\\TakeScreenhots\\capturedsnap.png");
    try {
        BufferedImage expectedImage = ImageIO.read(expected);
        BufferedImage actualImage = ImageIO.read(actual);
        boolean isEqual = ImageComparer(expectedImage, actualImage);
       
        Assert.assertTrue(isEqual);
    } catch (IOException e) {
        e.printStackTrace();
    }
 }   



public static boolean ImageComparer(BufferedImage img1, BufferedImage img2) {
    if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
        return false;
    }

    for (int y = 0; y < img1.getHeight(); y++) {
        for (int x = 0; x < img1.getWidth(); x++) {
            if (img1.getRGB(x, y) != img2.getRGB(x, y)) {
                return false;
            }
        }
    }
    return true;
}
}
