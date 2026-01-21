package com.cast.crm.generic.fileutility;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.mysql.cj.xdevapi.JsonParser;

public class JsonUtility {
	public String getDataFromJsonfile(String key) throws Throwable
	{
		//FileInputStream reads raw binary data (bytes),
		/*Byte-oriented (raw 8-bit bytes)
		 * Suitable for binary files like images, audio, or video files.
		 */
		// while FileReader reads character-based data and handles the conversion from bytes to characters using a specific encoding
		/*Character-oriented (16-bit Unicode characters)
		 * Suitable for text files (.txt, .xml, etc.).
		 */
	FileReader fr=new FileReader("./configAppData/javaobjmodel.json");
	JSONParser js=new JSONParser();
	Object obj = js.parse(fr);
	JSONObject jobj=(JSONObject) obj;
	String data = (String) jobj.get(key);
	
	return  data;
	
	}
}
