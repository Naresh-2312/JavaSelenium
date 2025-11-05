package selpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionssss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.cssSelector(".a-button-text")).click();
		
//		Actions a = new Actions(driver);
//		a.moveToElement(driver.findElement(By.id("nav-link-accountList"))).build().perform();
//		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
//		a.moveToElement(driver.findElement(By.id("nav-orders"))).contextClick().perform();
//	driver.findElement(By.id("nav_cs_4")).click();
		
		
		

	}

}
