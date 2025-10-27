package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import com.google.gson.Gson;
import com.ui.pojo.Configuration;
import com.ui.pojo.Environment;

public class JSONUtility {
	public static String readJson(Environment environemnt) {

		Gson gson = new Gson();
		File jsonFile = new File(System.getProperty("user.dir") + "\\Configuration_Files\\configuration.json");
		FileReader fileReader = null;
		try {
			fileReader = new FileReader(jsonFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Configuration configuration = gson.fromJson(fileReader, Configuration.class);
		Environment environment = configuration.getEnvironment().get("QA");
		return environemnt.getUrl();
		// System.out.println(environment.getUrl());
	}
}