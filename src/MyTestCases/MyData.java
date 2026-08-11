package MyTestCases;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyData {

	WebDriver driver = new ChromeDriver();

	String mywebsite = "https://automationteststore.com/";
  
	Random rand = new Random();

	public void beforeTestSetup() {

		driver.get(mywebsite);
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

}
