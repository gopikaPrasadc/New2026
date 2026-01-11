package test_basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowserExample {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try {
		driver.get("https://testgrid.io/blog/selenium-locators/");
		driver.navigate().to("https://medium.com/@sonaldwivedi/how-to-read-config-properties-file-in-java-6a501dc96b25");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		//et("https://medium.com/@sonaldwivedi/how-to-read-config-properties-file-in-java-6a501dc96b25");
		System.out.println("Print the title " + driver.getTitle());
		
		System.out.println("Print the URL " + driver.getCurrentUrl());
		//System.out.println("Print the PAGESOURCE" + driver.getPageSource());
		}
		finally {
			if(driver!=null){
				driver.quit();
			}
		}

	}

}
