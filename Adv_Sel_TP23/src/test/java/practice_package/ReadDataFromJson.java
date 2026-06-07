package practice_package;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJson {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		// TODO Auto-generated method stub
   JSONParser parser = new JSONParser();
   Object obj = parser.parse(new FileReader("./src/test/resources/json/Jsondata1.json"));
  JSONObject map = (JSONObject)obj;
  System.out.println(map.get("url"));
   
	}

}
