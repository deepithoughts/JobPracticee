package SeleniumPrograms;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Sample program to open FAcebook login
		
		//Setting up Webdriver manager and ChromeDriver
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
	}

}
