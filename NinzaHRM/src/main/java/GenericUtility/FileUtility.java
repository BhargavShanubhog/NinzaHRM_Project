package GenericUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	public String getDataFromProperties(String key) throws Exception {
		FileInputStream fis=new FileInputStream("./TestData/NinzaHRM.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String data=pobj.getProperty(key);
		return data;
	}

}
