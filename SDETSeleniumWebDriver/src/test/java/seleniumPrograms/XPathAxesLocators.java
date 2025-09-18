package seleniumPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

/*self
parent
child
ancestor
descendent
following
preceding
following-sibling
preceding-sibling
*/

public class XPathAxesLocators {

	public static void main(String[] args) {

		//XPathaxes Locators
		//Launch Browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();
		
		//Xpath - self node locator -- > a is the slef tag here
		String text = driver.findElement(By.xpath("//a[contains(text(),'IFCI Ltd.')]/self::a")).getText();
		System.out.println(text);
		
		//Parent node locator - here td is the parent of self node a
		text=driver.findElement(By.xpath("//a[contains(text(),'IFCI Ltd.')]/parent::td")).getText();
		System.out.println(text);
		
		//Child node - in this sceanrio we dont have child node so we traverse to Ancestor and from there we travel to
		//child node
		List<WebElement> childs=driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/child::td"));
		System.out.println(childs.size());
		
		//Ancestor Node
		text=driver.findElement(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr")).getText();
		System.out.println(text);
		
		//Descendants - in this the self node deosnt have descendants. so we traverse through ancestor and get descendants
		//If * is given it gives both child and descendant
		List<WebElement> descendant = driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/descendant::td"));
		System.out.println(descendant.size());
		
		//Following - selects everything in the document after closing tag of the current node
		//Travesring from ancestor- following - gives tr 
		List<WebElement> followingnode=driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/following::tr"));
		System.out.println(followingnode.size());
		
		//Following-sibling : Select all siblings from the current node
		List<WebElement> followingsibling=driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/following-sibling::tr"));
		System.out.println(followingsibling.size());
		
		//Precedings- select all nodes that appear before the current node in the document
		List<WebElement> preceding=driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/preceding::tr"));
		System.out.println(preceding.size());
		
		//Preceding-sibling- select all siblings that appear before the current node in the document
		List<WebElement> precedingsibling=driver.findElements(By.xpath("//a[contains(text(),'IFCI Ltd.')]/ancestor::tr/preceding-sibling::tr"));
		System.out.println(precedingsibling.size());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
