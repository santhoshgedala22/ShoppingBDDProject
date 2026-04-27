package stepdef;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddtoCartTestStepDef {

	WebDriver driver;

	@Given("User access essence application")
	public void launchAndNavig() {
		driver = new ChromeDriver();
//		driver.manage().window().maximize();
		driver.get("http://localhost/ecomm/");
	}

	@When("User click on add to cart")
	public void clickAddtoCart() {
		driver.findElement(By.id("essenceCartBtn")).click();
	}

	@Then("check out button is displayed")
	public void checkOutButtonDisplayed() {
		driver.findElement(By.xpath("//a[text()='check out']")).isDisplayed();
	}

	@When("User click on check out button")
	public void clickCheckOutButton() {

//		driver.findElement(By.cssSelector(".cart-amount-summary a[href='checkout.html']")).click();
		driver.get("http://localhost/ecomm/checkout.html");

	}

	@Then("Then Billing address page is displayed")
	public void billingAddressPageDisplayed() {
		driver.findElement(By.xpath("//h5[text()='Billing Address']")).isDisplayed();
	}

	@When("user add billing address details")
	public void addBillingAddressDetails() {
		driver.findElement(By.id("first_name")).sendKeys("Thomas");
		driver.findElement(By.id("last_name")).sendKeys("Reader");
		driver.findElement(By.id("company")).sendKeys("Microsoft");
//		WebElement country = driver.findElement(By.id("country"));
//		country.click();
//		Select select = new Select(country);
//		select.selectByVisibleText("India");
		driver.findElement(By.id("street_address")).sendKeys("Andheri");
		driver.findElement(By.id("postcode")).sendKeys("400901");
		driver.findElement(By.id("city")).sendKeys("Mumbai");
		driver.findElement(By.id("state")).sendKeys("Maharastra");
		driver.findElement(By.id("phone_number")).sendKeys("9999999999");
		driver.findElement(By.id("email_address")).sendKeys("tom@testlm.com");
//		driver.findElement(By.cssSelector("a[href='#collapseTwo']")).click();
//		driver.findElement(By.id("headingTwo")).click();
	}

	@And("click place order button")
	public void clickPlaceOrderButton() {
		driver.findElement(By.xpath("//a[text()='Place Order']")).click();
	}
	
	@And("close browser")
	public void closeBrowser() {
		driver.close();
	}

}
