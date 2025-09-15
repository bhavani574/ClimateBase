package cb.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String getDataFromPropertiesFile(String key) throws Throwable
	{
		
		FileInputStream fis=new FileInputStream("./AppData/Commondatacb.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		String data=pObj.getProperty(key);
		return data;
	}

}

