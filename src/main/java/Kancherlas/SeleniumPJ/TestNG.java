package Kancherlas.SeleniumPJ;

import org.testng.annotations.*;
import org.testng.annotations.Test;

public class TestNG {
	@Test
	public void demo() {
		
		System.out.println("hi");
		
	}
	@BeforeSuite
	public void beforesuite() {
		System.out.println("I should be before suite");
	}
@BeforeClass
public void beforeclass() {
	
	System.out.println("I am before cl");
}

	@Test
public void demo1() {
		System.out.println("Finally Succeded");
	}
	}
