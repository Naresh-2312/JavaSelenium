package Kancherlas.SeleniumPJ;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;


//import org.openqa.selenium.chrome.ChromeDriver;

public class Firstseleniumclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://usbiomedical.greythr.com/uas/portal/auth/login");
		System.out.println(driver.getTitle());
		
		
		
		
		

	}

}
