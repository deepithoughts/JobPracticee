package AssignmentsSeleniumPrograms;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*https://testautomationpractice.blogspot.com/

1) provide some string search for it
2) count number of links
3) click on each link using for loop
4) get window ID's for every browser window
5) close specific browser window
*/

public class BrowserMethodsProgram {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) provide some string search for it
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Hello");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		//2)count number of links
		List<WebElement> NoofLinks = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div/a"));
		System.out.println("NumberofLinks :"+NoofLinks.size() );
		
		
		//3)click on each link using for loop
		for(WebElement link:NoofLinks)
		{
			System.out.println(link.getText());
			link.click();
		}
		
		//4)get window ID's for every browser window
		Set<String> windowID = driver.getWindowHandles();
		System.out.println("Switching to each browser window and getting the titles........"); 
		
		for(String id :windowID )
		{
			String title = driver.switchTo().window(id).getTitle();
			System.out.println(title);
		}
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
