package packagename.FlipkartProjectMaven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import amazonProject.HopPage;

public class HopSearch {
	
	protected WebDriver driver;
	
	@Test
	public void PaymentFlow() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hopscotch.in/");
		driver.manage().window().maximize();
		HopPage h1 = new HopPage();
		h1.SearchingProduct("Shoe");
	}

}
