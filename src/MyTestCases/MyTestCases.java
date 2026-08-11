package MyTestCases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import javax.swing.border.TitledBorder;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


//1- go to this website https://www.automationteststore.com/ 
//2- in the home page there are four sections ( FEATURED, LATEST PRODUCTS,BESTSELLERS,SPECIALS)
//find the sum of the prices for each category 
//3-make one assertion that the payment method in the footer is displayed ( visa,mastercard,paypal) 
//4- navigat to the linkedin page and then go back to the website page 
//5- do one assertion that the page is went back 
public class MyTestCases extends MyData {

	WebDriverWait wait;
	JavascriptExecutor js;

	@BeforeTest

	public void mySetup() {

		beforeTestSetup();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;

	}

	@Test(priority = 1 , enabled = true)
	public void featured() throws InterruptedException {

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement featured = wait.until(ExpectedConditions.elementToBeClickable(By.id("featured")));
	

		List<WebElement> featuredproducts = featured.findElements(By.xpath(".//a[@class='prdocutname']"));

		System.out.println(featuredproducts.size());



		for (int i = 0; i < featuredproducts.size(); i++) {
			featured = wait.until(ExpectedConditions.elementToBeClickable(By.id("featured")));
			featuredproducts = featured.findElements(By.xpath(".//a[@class='prdocutname']"));

			featuredproducts.get(i).click();

			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Add to Cart"))).click();

			if (i == featuredproducts.size() - 1) {
				WebElement sum = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//table[@id='totals_table']//tr[1]/td[2]/span")));
				System.out.println(sum.getText());

			} else {
				wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();
			}

		}
         
     List<WebElement> removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		System.out.println(removebutton.size());

		for (int i = 0; i < removebutton.size(); i++) {
			
		
			removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		    wait.until(ExpectedConditions.elementToBeClickable(removebutton.get(0))).click();

			
		}

	}
	
	
	@Test(priority = 2,enabled = true)
	public void latest() throws InterruptedException {

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();


		WebElement latest = wait.until(ExpectedConditions.elementToBeClickable(By.id("latest")));

		List<WebElement> latestproducts = latest.findElements(By.xpath(".//a[@class='prdocutname']"));

		System.out.println(latestproducts.size());



		for (int i = 0; i < latestproducts.size(); i++) {
			latest = wait.until(ExpectedConditions.elementToBeClickable(By.id("latest")));
			latestproducts = latest.findElements(By.xpath(".//a[@class='prdocutname']"));

			latestproducts.get(i).click();

			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Add to Cart"))).click();

			if (i == latestproducts.size() - 1) {
				WebElement sum = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//table[@id='totals_table']//tr[1]/td[2]/span")));
				System.out.println(sum.getText());

			} else {
				wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();
			}

		}
         
     List<WebElement> removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		System.out.println(removebutton.size());

		for (int i = 0; i < removebutton.size(); i++) {
			
		
			removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		    wait.until(ExpectedConditions.elementToBeClickable(removebutton.get(0))).click();

			
		}

	}
	
	@Test(priority = 3 , enabled = true)
	public void bestseller() throws InterruptedException {

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();

		WebElement bestseller = wait.until(ExpectedConditions.elementToBeClickable(By.id("bestseller")));

		List<WebElement> bestsellerproducts = bestseller.findElements(By.xpath(".//a[@class='prdocutname']"));

		System.out.println(bestsellerproducts.size());


		for (int i = 0; i < bestsellerproducts.size(); i++) {
			bestseller = wait.until(ExpectedConditions.elementToBeClickable(By.id("featured")));
			bestsellerproducts = bestseller.findElements(By.xpath(".//a[@class='prdocutname']"));

			bestsellerproducts.get(i).click();

			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Add to Cart"))).click();

			if (i == bestsellerproducts.size() - 1) {
				WebElement sum = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//table[@id='totals_table']//tr[1]/td[2]/span")));
				System.out.println(sum.getText());

			} else {
				wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();
			}

		}
         
     List<WebElement> removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		System.out.println(removebutton.size());

		for (int i = 0; i < removebutton.size(); i++) {
			
		
			removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		    wait.until(ExpectedConditions.elementToBeClickable(removebutton.get(0))).click();

			
		}

		
	}
	
	
	@Test(priority = 4 , enabled = true)
	public void special() throws InterruptedException {

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();


	
		WebElement special = wait.until(ExpectedConditions.elementToBeClickable(By.id("special")));

		List<WebElement> specialproducts = special.findElements(By.xpath(".//a[@class='prdocutname']"));

		System.out.println(specialproducts.size());




		for (int i = 0; i < specialproducts.size(); i++) {
			special = wait.until(ExpectedConditions.elementToBeClickable(By.id("featured")));
			specialproducts = special.findElements(By.xpath(".//a[@class='prdocutname']"));

			specialproducts.get(i).click();

			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Add to Cart"))).click();

			if (i == specialproducts.size() - 1) {
				WebElement sum = wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//table[@id='totals_table']//tr[1]/td[2]/span")));
				System.out.println(sum.getText());

			} else {
				wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Home"))).click();
			}

		}
         
     List<WebElement> removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		System.out.println(removebutton.size());

		for (int i = 0; i < removebutton.size(); i++) {
			
		
			removebutton = driver.findElements(By.xpath("//a//i[@class='fa fa-trash-o fa-fw']"));
		    wait.until(ExpectedConditions.elementToBeClickable(removebutton.get(0))).click();

			
		}

	}
	
	@Test(priority = 5)
	public void verifyPaymentMethodDisplayed() {

	    WebElement paymentImage = driver.findElement(
	        By.xpath("//div[contains(@class,'payment')]//img[@alt='payments']")
	    );

	    assertTrue(paymentImage.isDisplayed(), "Payment methods are not displayed");

}
	
	@Test(priority = 6)
	public void test() {
		
		
		driver.navigate().to("https://www.linkedin.com/");
		
		driver.navigate().back();
		String currentUrl = driver.getCurrentUrl();
		assertTrue(currentUrl.contains("automationteststore"), "Page did not go back");
		
	}





}
