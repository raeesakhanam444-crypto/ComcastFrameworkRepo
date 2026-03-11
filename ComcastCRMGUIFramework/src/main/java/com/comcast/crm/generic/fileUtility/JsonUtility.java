package com.comcast.crm.generic.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws IOException, ParseException {
		FileReader fileR= new FileReader("./configAppData/appCommonData.json"); //getting java object of this file is done
		//step1: parse Json Physical file in to java Object using JsonParse class
				JSONParser parser = new JSONParser();
				Object obj =parser.parse(fileR);
				//step2: NOW using casting(downcast) convert java object into json object 
				//There is one more class called JSONobject it is excatly similar to hashmap
				JSONObject map = (JSONObject)obj; //here entire java object is converted to json object
				String data  =  (String) map.get(key);
				return data;
				
		
	}

}
