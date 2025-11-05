package Kancherlas.SeleniumPJ;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkart {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.incometax.gov.in/iec/foportal/");
//		driver.findElement(By.cssSelector(".mobilelogbuttonchange")).click();
		driver.close();
		
		
		
		
		
		
		 
		
		

	}
	

}
