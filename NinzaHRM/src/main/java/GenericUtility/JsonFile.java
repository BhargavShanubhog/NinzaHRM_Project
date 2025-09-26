package GenericUtility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonFile {

	public String getData(String key) throws Throwable {
		JSONParser parse = new JSONParser();
		Object obj = parse.parse(new FileReader("./TestData/NinzaHRM.json"));
		JSONObject h = (JSONObject) obj;
		String data = (String) h.get(key);
		System.out.println("f:" + data);
		return data;

	}
}
