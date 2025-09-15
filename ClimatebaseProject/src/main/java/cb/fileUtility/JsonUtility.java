package cb.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws Throwable
	{
		FileReader file=new FileReader("./AppData/Commondatacb.json");
		JSONParser parser = new JSONParser();
		Object o=parser.parse(file);
		JSONObject map = (JSONObject)o;
		String data=(String)map.get(key);
		return data;
	}

}
