package test_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.Argument;

public class WebDriverCommands {

	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://dequeuniversity.com/demo/");
		WebElement login = driver.findElement(By.xpath("//a[@class='btn white dropshadow sm']"));
		login.click();
		WebElement usernameField=driver.findElement(By.xpath("//input[@id='username']"));
		usernameField.sendKeys("test1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		usernameField.clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement rememberMe_checkbox = driver.findElement(By.xpath("//input[@id='rememberMe']"));
		rememberMe_checkbox.click();
		WebDriverWait driverwait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement nextButton = driver.findElement(By.xpath("//button[@type='submit']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", nextButton);
		nextButton.submit();
		WebElement errorMsg = driverwait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Invalid username or password.']")));
		String expected = "Invalid username or password.";
		String message = errorMsg.getText().trim();
		System.out.println(message);
		boolean right;
		if(expected.equals(message)) {
			right=true;
			System.out.print("message equals");
		}
		else {
			right =false;
			System.out.println("message not equals");
		}
		driver.quit();
		
	}
}
