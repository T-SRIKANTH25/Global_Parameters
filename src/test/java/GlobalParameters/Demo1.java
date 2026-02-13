package GlobalParameters;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Demo1 {

	public static void main(String[] args) throws IOException {
		
		        //Properties class in Java is used to manage a set of key-value pairs, often loaded from a .properties file.
				//Creates a Properties object to store key-value pairs from the file.
				Properties prop=new Properties();
				
				//1. Getting the properties form properties file
				
				//Opens the file data.properties for reading.
				FileInputStream fis=new FileInputStream("data.properties");
				
				//Reads key-value pairs from the file into the Properties object.
				prop.load(fis);
				
				//It will retrive the properties using getProperty() and prints
				System.out.println(prop.getProperty("url"));
				
				//2. Updating the properties to properties file
				
				//If we want to give any properties to properties file we have to use FileOutputStream
				
				//Updates the properties to properties file using setProperty();
				prop.setProperty("Result", "pass");
				
				//Opens the file data.properties for writing.
				FileOutputStream fos=new FileOutputStream("data.properties");
				
				//It will store the properties and here null represents comments if no comments will give null
				prop.store(fos, null);
				
				//Closes the file stream to free system resources.
				fis.close();
				
				//If the file doesn’t exist, this line will throw a FileNotFoundException.

	}

}
