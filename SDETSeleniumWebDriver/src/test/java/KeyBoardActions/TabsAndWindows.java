package KeyBoardActions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.opencart.com/");
		
		//Selenium 4.0
		driver.switchTo().newWindow(WindowType.WINDOW); //Opens the page in new window
		driver.switchTo().newWindow(WindowType.TAB); // opens the page in new Tab
		
		driver.get("https://orangehrm.com/");

	}

}
