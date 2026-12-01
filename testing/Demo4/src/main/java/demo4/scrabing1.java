package demo4;

import java.time.Duration;

import org.openqa.selenium.firefox.FirefoxDriver;

public class scrabing1 {
	public static void main(String[] args) {
		String url = "https://nilesh-g.github.io/learn-web/JS/demo16.html";
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(20000));
		driver.get(url);
	}
}
