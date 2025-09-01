package amazonProject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HopPage {
	
	WebDriver driver;
    WebDriverWait wait;

	public void LoginPage(WebDriver driver) {
		this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
	
	@FindBy(xpath="//a[text()='Search']")
	WebElement SearchBox;
	
	public void SearchingProduct(String Product) {
		SearchBox.sendKeys(Product);
		SearchBox.sendKeys(Keys.ENTER);
		
	}
	

}
