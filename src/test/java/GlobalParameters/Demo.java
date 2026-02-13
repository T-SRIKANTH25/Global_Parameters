package GlobalParameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Demo {

	public static void main(String[] args) throws IOException {
		
		//Properties class in Java is used to manage a set of key-value pairs, often loaded from a .properties file.
		//Creates a Properties object to store key-value pairs from the file.
		Properties prop=new Properties();
		
		//Opens the file data.properties for reading.
		FileInputStream fis=new FileInputStream("data.properties");
		
		//Reads key-value pairs from the file into the Properties object.
		prop.load(fis);
		
		//It will print the properties
		System.out.println(prop.getProperty("url"));
		
		//Closes the file stream to free system resources.
		fis.close();
		
		//If the file doesn’t exist, this line will throw a FileNotFoundException.
		
		

	}

}
