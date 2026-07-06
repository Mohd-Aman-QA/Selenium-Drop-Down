package Selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class P12_SelectParticularDropdown {


	public static void main(String[]args) {
		System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//driver//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.mercurytravels.co.in/");
		
		driver.navigate().to("https://www.mercurytravels.co.in/");
		driver.manage().window().maximize();
		
		WebElement typesofholidays=driver.findElement(By.xpath("//select[@name='theme']"));

		Select dropdown1=new Select(typesofholidays);
		
		dropdown1.selectByVisibleText("Wildlife");
		
		WebElement foption=  dropdown1.getFirstSelectedOption();
		String selectedoption=foption.getText();
		
		if(selectedoption.equalsIgnoreCase("Wildlife")) {
			System.out.println("Wildlife is selected");
		}
		else {
			System.out.println("Wildlife is not selected");
	
		}
	}
}
