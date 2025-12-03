package DemoWebShopPageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputerPage {
	WebDriver driver;

	@FindBy(xpath = "//h2[@class='product-title']//*[contains(text(),'Build your own expensive computer')]")
	private WebElement buildYourOwnComputer;

	@FindBy(xpath = "//div[@class='attributes']//dl//dt[1]")
	private WebElement processor_label;

	@FindBy(xpath = "//*[contains(text(),'Fast  [+100.00]')]")
	private WebElement select_processor;

	@FindBy(xpath = "//*[contains(text(),'RAM')]")
	private WebElement ram_label;

	@FindBy(xpath = "//*[contains(text(),'4GB  [+20.00]')]")
	private WebElement select_ram;

	@FindBy(xpath = "//*[contains(text(),'HDD')]")
	private WebElement hdd_label;

	@FindBy(xpath = "//*[contains(text(),'400 GB  [+100.00]')]")
	private WebElement select_hdd;

	@FindBy(xpath = "//*[contains(text(),'Software')]")
	private WebElement software_label;

	@FindBy(xpath = "//*[contains(text(),'Image Viewer  [+5.00]')]")
	private WebElement select_software;

	@FindBy(xpath = "//label[@class='qty-label']")
	private WebElement qty_label;

	@FindBy(xpath = "//input[@class='qty-input']")
	private WebElement qty_input_text;

	@FindBy(xpath = "(//input[@value='Add to cart'])[1]")
	private WebElement add_to_cart;

	public ComputerPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void scrollDown(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
	}

	public void clickOnComputer() {
		buildYourOwnComputer.click();
	}

	public void selectProcessor() {
		System.out.println("Verified label name :  " + processor_label.getText());
		System.out.println("Verified Processor :  " + select_processor.getText());
		select_processor.click();
	}

	public void selectRAM() {
		System.out.println("Verified label name :  " + ram_label.getText());
		System.out.println("Verified RAM :  " + select_ram.getText());
		select_ram.click();
	}

	public void selectHDD() {
		System.out.println("Verified label name :  " + hdd_label.getText());
		System.out.println("Verified RAM :  " + select_hdd.getText());
		select_hdd.click();
	}

	public void selectSoftware() {
		System.out.println("Verified label name :  " + software_label.getText());
		System.out.println("Verified RAM :  " + select_software.getText());
		select_software.click();
	}

	public void enterQTY() {
		System.out.println("Verified label name :  " + qty_label.getText());
		qty_input_text.click();
		qty_input_text.clear();
		qty_input_text.sendKeys("2");

	}

	public void addToCart() throws InterruptedException {

		System.out.println("Selected product add to cart : ");
		add_to_cart.click();
		Thread.sleep(5000);
	}
}
