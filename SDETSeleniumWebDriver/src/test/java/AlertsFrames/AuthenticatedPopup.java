package AlertsFrames;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatedPopup {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("http://the-internet.herokuapp.com/basic_auth");
		
		//Some URL's link ask for username and password popupbox to move to main url page
		
		//Syntax:
		//http:://username:password@the-internet.herokuapp.com/basic_auth
		
		driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		driver.manage().window().maximize();
	}

}
