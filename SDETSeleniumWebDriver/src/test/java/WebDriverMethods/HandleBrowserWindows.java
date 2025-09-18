package WebDriverMethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowsID = driver.getWindowHandles();
		
		//Approach 1 - For one or two windows
		//Convert the Set to List so that we can use get() and using the indexing
		
		/*List<String> windowList= new ArrayList(windowsID);
		String ParentID= windowList.get(0); //Gives Parent ID
		String ChildID = windowList.get(1);  //Gives Child ID
		//Howmuch ever windows are opened the current focus will be in PArent window
		//We can use switch() to switch to child window()
		
		//Switching to child window
		driver.switchTo().window(ChildID);
		System.out.println(driver.getCurrentUrl());
		
		//Switch to Parent Window
		driver.switchTo().window(ParentID);
		System.out.println(driver.getCurrentUrl());*/
		
		//Approach 2 for multiple windows we use For loop
		for(String winID :windowsID)
		{
			String title = driver.switchTo().window(winID).getTitle();
			
			if(title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
