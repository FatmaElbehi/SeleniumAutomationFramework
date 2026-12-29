package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;
	
	WebDriverWait wait;

	
	private By usernameTextBox = By.name("username");
	private By passwordTextBox = By.xpath("//input[@placeholder='Password']");
	private By loginBtn = By.xpath("//button[normalize-space()='Login']");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public void enterUsername(String username) {
		WebElement element = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(usernameTextBox)
		    );
		
		element.clear();
		element.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordTextBox).clear();		
		driver.findElement(passwordTextBox).sendKeys(password);			
	}
	
	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}
}
