package Config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	private static Properties properties; //global reference created
	
    public static void loadConfig() throws IOException 
	{
    	properties = new Properties();//converted into object
    	String propertyfilepath = System.getProperty("user.dir")+"/src/main/java/Resources/Config.properties";
		FileInputStream fis = new FileInputStream(propertyfilepath);
		
		properties.load(fis);

	}
    public static String get(String key) {
        return properties.getProperty(key); 
    }


}
