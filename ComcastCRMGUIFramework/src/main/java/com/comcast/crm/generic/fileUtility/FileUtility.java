package com.comcast.crm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String getDataFromProperties(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("./configAppData/Commondata2.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String data = pObj.getProperty(key);
		return data;
		
	}
}
