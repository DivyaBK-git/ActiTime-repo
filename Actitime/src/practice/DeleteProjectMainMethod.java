package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteProjectMainMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.linkText("TASKS")).click();
		driver.findElement(By.xpath("//input[@placeholder='Start typing name ...']")).sendKeys("proj1");
		driver.findElement(By.xpath("//span[@class='highlightToken']/../../div[@class='editButton available']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@class, 'edit_project')]//div[text()='ACTIONS']")).click();
		driver.findElement(By.xpath("//div[contains(@class, 'edit_project')]//div[text()='Delete']")).click();
		driver.findElement(By.id("projectPanel_deleteConfirm_submitBtn")).click();
		String msg = driver.findElement(By.className("innerHtml")).getText();
		System.out.println(msg);
		driver.findElement(By.id("logoutLink")).click();
		driver.quit();
	}
}
