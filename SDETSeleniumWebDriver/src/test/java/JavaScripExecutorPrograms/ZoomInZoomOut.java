package JavaScripExecutorPrograms;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		//We usually do this for maximize and minimize the window
		driver.manage().window().maximize();
	
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//But we use JavascriptExecutor to zoom in and out the page
		js.executeScript("document.body.style.zoom='50%'"); //set zoom level 50%
		
		js.executeScript("document.body.stule.zoom='80%'"); //set zoom level 80%
		
		
		
		
		
		
	}

}
