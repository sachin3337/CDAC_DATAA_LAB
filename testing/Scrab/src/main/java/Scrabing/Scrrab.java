package Scrabing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrrab {
	static void delay(int ms) {
		try {
			Thread.sleep(ms);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void main(String []args) {
		String url = "https://nilesh-g.github.io/learn-web/JS/demo16.html";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		
		String title = driver.getTitle();
		
		WebElement namaInput = driver.findElement(By.id("nameinput"));
		namaInput.sendKeys("sachin ");
		delay(2000);
	}
}
