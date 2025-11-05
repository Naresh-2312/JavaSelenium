package selpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver Greythr = new ChromeDriver();
		Greythr.get("https://usbiomedical.greythr.com/uas/portal/auth/login");
		Greythr.manage().window().maximize();
		Greythr.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(Greythr.getTitle());
		Greythr.findElement(By.xpath("//input[@placeholder='Employee No']")).sendKeys("707804");
		
		Greythr.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Rana@030426");
		Greythr.findElement(By.cssSelector("button[type='submit']")).click();
	}
}
	





 