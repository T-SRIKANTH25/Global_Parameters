package GlobalParameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GlobProp {

	public static void main(String[] args) throws IOException {
		
		
		//Properties class in Java is used to manage a set of key-value pairs, often loaded from a .properties file.
				//Creates a Properties object to store key-value pairs from the file.
				Properties prop=new Properties();
				
				//Opens the file data.properties for reading.
				FileInputStream fis=new FileInputStream("data1.properties");
				
				//Reads key-value pairs from the file into the Properties object.
				prop.load(fis);
				
				/* Below are hardcoding procedure and we can't use like this so need to use properties
				 driver.get("https://omayo.blogspot.com/search?q=gv");
				 driver.findElement(By.id("username")).sendKeys("168r1a04n4@gmail.com");
				 driver.findElement(By.name("password")).sendKeys("SRIbank@MTNPS5341C");  */
				
				 // Set up WebDriver manager
		        WebDriverManager.firefoxdriver().setup();
				
		 WebDriver driver=new FirefoxDriver();  //here blank Firefox browser is launched
		    
	     driver.get(prop.getProperty("url")); //here web page is launched and main window
	     
	     driver.manage().window().maximize(); //maximize window
	     
		  driver.findElement(By.id("username")).sendKeys(prop.getProperty("email"));
		   
		  driver.findElement(By.name("password")).sendKeys(prop.getProperty("pass"));
		   
		driver.findElement(By.xpath("//button[@type='submit']")).click(); 
	    

	}

}
