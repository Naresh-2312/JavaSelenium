package Kancherlas.SeleniumPJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel2 {

public static void main(String[] args) {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&dsh=S1581051196%3A1746434970998390&emr=1&flowEntry=ServiceLogin&flowName=GlifWebSignIn&followup=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&ifkv=ASKV5MhAZEDmjSOzjknf_3SwoVjlS891WSgpMJd3AY8rQ_brYfhpNKsLNlAkYk9g2tPRt79utbKhsA&osid=1&service=mail");
	driver.findElement(By.name("identifier")).sendKeys("knb0304");
	
	
	
	
}
}
