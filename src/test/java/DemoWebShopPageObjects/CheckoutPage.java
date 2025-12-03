package DemoWebShopPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import  org.testng.Assert;

public class CheckoutPage {
	@FindBy(xpath = "//*[contains(text(),'Billing address')]")
	private WebElement billing_address_label;

	@FindBy(xpath = "//*[@id='billing-buttons-container']//input[@title='Continue']")
	private WebElement billing_continue;

	@FindBy(xpath = "//*[contains(text(),'Shipping address')]")
	private WebElement shipping_address_label;

	@FindBy(xpath = "//*[@id='shipping-buttons-container']//input[@title='Continue']")
	private WebElement shipping_continue;

	@FindBy(xpath = " //*[contains(text(),'Shipping method')]")
	private WebElement shipping_method_label;

	@FindBy(xpath = " //*[@id='shipping-method-buttons-container']/input")
	private WebElement shipping_method_continue;

	@FindBy(xpath = "//*[contains(text(),'Payment method')]")
	private WebElement payment_method_label;

	@FindBy(xpath = "//*[contains(text(),'Cash On Delivery (COD) (7.00)')]")
	private WebElement select_pay_option;

	@FindBy(xpath = "//*[@id='payment-method-buttons-container']/input")
	private WebElement pay_method_continue;

	@FindBy(xpath = "//*[contains(text(),'Payment information')]")
	private WebElement pay_info_label;

	@FindBy(xpath = "//*[@id='payment-info-buttons-container']/input")
	private WebElement pay_info_continue;

	@FindBy(xpath = "//*[contains(text(),'Confirm order')]")
	private WebElement confirm_order_label;

	@FindBy(xpath = "//*[@id='confirm-order-buttons-container']/input")
	private WebElement confirm_order_continue;

	@FindBy(xpath = "//*[contains(text(),'Thank you')]")
	private WebElement success_label;

	@FindBy(xpath = "//*[contains(text(),'Your order has been successfully processed!')]")
	private WebElement success_msg;

	@FindBy(xpath = "//*[contains(text(),'Order number')]")
	private WebElement order_number;

	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void verifyCheckOutPage() {

		System.out.println("Verified : " + billing_address_label.getText() + " label name");
		billing_continue.click();

		System.out.println("Verified : " + shipping_address_label.getText() + " label name");
		shipping_continue.click();

		System.out.println("Verified : " + shipping_method_label.getText() + " label name");
		shipping_method_continue.click();

		System.out.println("Verified : " + payment_method_label.getText() + " label name");
		select_pay_option.getText();
		select_pay_option.click();
		pay_method_continue.click();

		System.out.println("Verified : " + pay_info_label.getText() + " label name");
		pay_info_continue.click();

	}

	public void verifyConfirmationMsg() {

		System.out.println(confirm_order_label.getText());
		confirm_order_continue.click();
		System.out.println(success_label.getText());
		success_msg.getText();
		Assert.assertEquals(success_msg.getText(), "Your order has been successfully processed!"); 
		System.out.println("Verified : " + order_number.getText());


	}
	
	

}
