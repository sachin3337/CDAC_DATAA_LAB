package demo3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Scrabing {
		static void delay(int ms) {
			try {
				Thread.sleep(ms);
			}catch(InterruptedException e){
				e.printStackTrace();
			}
		}
	
		public static void main(String[] args) {
			String url = "https://nilesh-g.github.io/learn-web/HTML/demo08.html";
		    WebDriver driver = new ChromeDriver();
		    driver.get(url);
		    delay(2000);
		    String title = driver.getTitle();
		    System.out.println("Page Title: " + title);

		    for(WebElement h3ele : driver.findElements(By.tagName("h3"))) {
		    	System.out.println("h3 text : "+ h3ele.getText());
		    }
		    System.out.println();
		    System.out.println();
		    
		    
		    WebElement olEle = driver.findElement(By.tagName("ol"));
		    
		    
		    for(WebElement liEle : olEle.findElements(By.tagName("li"))) {
		    	System.out.println("li text : "+ liEle.getText());
		    }
		    
		    System.out.println();
		    System.out.println();
		    
		    for(WebElement liElem : driver.findElements(By.xpath("/html/body/ol[2]/li"))) {
		         System.out.println("OL[2] Item: " + liElem.getText());
		      }
		    
		    System.out.println();
		    delay(2000);
		    driver.quit();
		    
		    
		    
}
}