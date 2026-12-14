package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUTility {
	public String getDataFromProperties() throws IOException {
		FileInputStream fis = new FileInputStream("./Test_Data/data.properties");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty("browser");
		return data;
	}
}
