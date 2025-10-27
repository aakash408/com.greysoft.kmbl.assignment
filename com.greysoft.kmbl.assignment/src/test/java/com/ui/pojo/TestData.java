package com.ui.pojo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.google.gson.Gson;

public class TestData {

	public Iterator<Object[]> loginDataProvider() throws FileNotFoundException {
		Gson gson = new Gson();
		File testDataFile = new File(System.getProperty("user.dir") + "\\Test_Data\\LoginData.json");
		FileReader fileReader = new FileReader(testDataFile);
		TestData data = gson.fromJson(fileReader, TestData.class);
		List<Object[]> dataReturn = new ArrayList<Object[]>();
		for (User user : data.getData()) {
			dataReturn.add(new Object[] { user });
		}
		return dataReturn.iterator();

	}

	private User[] getData() {
		// TODO Auto-generated method stub
		return null;
	}

}
