package Selenium_concepts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class P10_DropDown {

	static WebDriver driver;
	public static void main(String[]args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//driver//chromedriver.exe");
	     driver=new ChromeDriver();
	
	    // dropdownbychild();
	    // dropdownbyTagname();
	        nameofalldropdowns();
	     //countalldropdowns();
}
	public static void dropdownbychild() {
		
	driver.get("https://www.mercurytravels.co.in/");
		
		//driver.navigate().to("https://www.mercurytravels.co.in/");
		driver.manage().window().maximize();
		
	//	WebElement duration=driver.findElement(By.xpath("//select[@name='nights' and not(@id='duration')]"));
   //	WebElement duration=driver.findElement(By.xpath("//select[@name='nights' and (@id='duration_d')]"));
		
		List<WebElement> durationlist=driver.findElements(By.xpath("//select[@id='duration_d']//child::option"));
		
		for(WebElement duration:durationlist) {
			System.out.println(duration.getText());
		}
	}
	
	public static void dropdownbyTagname() throws InterruptedException {
		
      driver.get("https://www.mercurytravels.co.in/");
		
		driver.manage().window().maximize();
		Thread.sleep(4000);
		WebElement duration=driver.findElement(By.xpath("//select[@id='duration_d']"));
		Thread.sleep(4000);
		List<WebElement> durationlist=duration.findElements(By.tagName("option"));
		
		for(WebElement durationn:durationlist) {
			System.out.println(durationn.getText());
		}
	}
	
	public static void nameofalldropdowns() throws InterruptedException {
		
	      driver.get("https://www.mercurytravels.co.in/");
			
			driver.manage().window().maximize();
			
			
			Thread.sleep(4000);
			//List<WebElement> durationlist=driver.findElements(By.xpath("//option"));
			List<WebElement> durationlist=driver.findElements(By.tagName("option"));
			System.out.println(durationlist.size());
			
			int noOfdropdown =1;
			
			for(WebElement name:durationlist)
			{
				if(name.isDisplayed()) {
					
				System.out.println(noOfdropdown+":-"+name.getText());
				noOfdropdown++;
				}
			}
	}
	
			public static void countalldropdowns() throws InterruptedException {
				
			      driver.get("https://www.mercurytravels.co.in/");
					
					driver.manage().window().maximize();
					Thread.sleep(4000);
					//List<WebElement> durationlist=driver.findElements(By.xpath("//option"));
					List<WebElement> durationlist=driver.findElements(By.tagName("option"));
				
					int noOfdropdown =1;
					
					for(WebElement name:durationlist)
					{
						if(!name.isDisplayed()) {
							
						//System.out.println(noOfdropdown+":-"+name.getText());
						noOfdropdown++;
						}
					}
					System.out.println("Total elements are:-"+durationlist.size());
					System.out.println("Hidden elements are:-"+noOfdropdown);
					System.out.println("displayed elements are:-"+(durationlist.size()-noOfdropdown));
					
		}
}