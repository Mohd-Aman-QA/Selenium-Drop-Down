package Selenium_concepts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class P11_SearchValueInDropDown {

	
	public static void main(String[]args) {
		System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//driver//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.mercurytravels.co.in/");
		
		driver.navigate().to("https://www.mercurytravels.co.in/");
		driver.manage().window().maximize();
		
		WebElement typesofholidays=driver.findElement(By.xpath("//select[@name='theme']"));
		
		List<WebElement> dropdownlist=typesofholidays.findElements(By.xpath("//option"));
		
	/*	for(WebElement dropdown:dropdownlist) {
			String name=dropdown.getText();
			dropdown.click();
		}  */
		
		/*for(WebElement dropdown:dropdownlist) {
			
			String tocheck="wildlife";
			String name=dropdown.getText();
			
		if(tocheck.equalsIgnoreCase(name)) {
				dropdown.click();
				System.out.println("wildlife is available in dropdown");
			}
		} */
		 boolean found = true;
       for(WebElement dropdown:dropdownlist) {
    	   String tocheck="Wildlife";
    	   String name=dropdown.getText();
			   
    	   if(tocheck.equalsIgnoreCase(name))  {
			dropdown.click();
			found=true;
			break;
       }	
    	
    	   if(found) {
    		   System.out.println("wildlife is available in dropdown");

    	   }
    	   else {
    		   System.out.println("wildlife is not available in dropdown");

    	   }
    }
		
	

/*		 for(WebElement dropdown:dropdownlist) {
				
				String tocheck="Wildlife";
				String name=dropdown.getText();
				
				for(int i=0; i<name.length(); i++) {
					
					if(tocheck.equalsIgnoreCase(name)) {	
						dropdown.click();
						System.out.println("wildlife is available in dropdown");
					}
					
					if(dropdown.isDisplayed()) {
						System.out.println("Active : "+ dropdown.getText());
					}
					else {
						System.out.println("Inactive : "+ dropdown.getText());
					}
				}
		 }
*/		 
	}
 }

  
