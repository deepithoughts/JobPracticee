package ChromeOptionsSSLScreenShots;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRuneTime {

	public static void main(String[] args) {

		ChromeOptions options=new ChromeOptions();
		
		File file=new File("C:\\Users\\nages\\OneDrive\\Desktop\\SDET Pavan Sir\\CRX Extractor\\CRXExtractor.crx");
		
		options.addExtensions(file);
	
	
		WebDriver driver=new ChromeDriver(options);
		
		driver.get("https://text-compare.com/");
	}

}
