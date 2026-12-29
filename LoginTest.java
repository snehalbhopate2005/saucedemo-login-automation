package soucedemo;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

	public static void main(String[] args) {
		
		// Case 1: standard_user logs in
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver1.get("https://saucedemo.com");
		driver1.findElement(By.id("user-name")).sendKeys("standard_user");
		driver1.findElement(By.id("password")).sendKeys("secret_sauce");
		driver1.findElement(By.id("login-button")).click();
		
		if (driver1.getCurrentUrl().contains("inventory.html")) {
			System.out.println("PASS Case 1: standard_user logged in successfully");
		} else {
			System.out.println("FAIL Case 1: Login failed");
		}
		driver1.quit();

		// Case 2: locked_out_user is refused
		WebDriver driver2 = new ChromeDriver();
		driver2.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver2.get("https://saucedemo.com");
		driver2.findElement(By.id("user-name")).sendKeys("locked_out_user");
		driver2.findElement(By.id("password")).sendKeys("secret_sauce");
		driver2.findElement(By.id("login-button")).click();
		
		String msg2 = driver2.findElement(By.cssSelector("[data-test='error']")).getText();
		System.out.println("PASS Case 2 (locked_out_user message): " + msg2);
		driver2.quit();

		// Case 3: wrong password is refused
		WebDriver driver3 = new ChromeDriver();
		driver3.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver3.get("https://saucedemo.com");
		driver3.findElement(By.id("user-name")).sendKeys("standard_user");
		driver3.findElement(By.id("password")).sendKeys("wrong_pass");
		driver3.findElement(By.id("login-button")).click();
		
		String msg3 = driver3.findElement(By.cssSelector("[data-test='error']")).getText();
		System.out.println("PASS Case 3 (wrong password message): " + msg3);
		driver3.quit();
	}
}