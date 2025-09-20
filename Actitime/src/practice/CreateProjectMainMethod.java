package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateProjectMainMethod {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.linkText("TASKS")).click();
		driver.findElement(By.xpath("//div[text()='Add New']")).click();
		driver.findElement(By.xpath("//div[text()='+ New Project']")).click();
		driver.findElement(By.id("projectPopup_projectNameField")).sendKeys("Proj1");
		driver.findElement(By.id("projectPopup_customerSelectorPlaceholder")).click();
		driver.findElement(By.linkText("Cust1")).click();
		driver.findElement(By.id("projectPopup_projectDescriptionField")).sendKeys("project 1");
		driver.findElement(By.id("projectPopup_commitBtn")).click();
		String msg = driver.findElement(By.className("innerHtml")).getText();
		System.out.println(msg);
		driver.findElement(By.id("logoutLink")).click();
		driver.quit();
	}
}
