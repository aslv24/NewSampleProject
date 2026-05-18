package com.hm.reader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.hm.testbase.Constants;

public class ConfigReader {

	private static File file;
	private static FileInputStream inputStream;
	private static Properties properties;
	
	static
	{
		try {
		file=new File(Constants.CONFIG_PATH);
		inputStream=new FileInputStream(file);
		properties=new Properties();
		properties.load(inputStream);
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			throw new RuntimeException("Undefined Exception");
		}
	}
	public static String get(String key)
	{
		return properties.getProperty(key);
	}
}
