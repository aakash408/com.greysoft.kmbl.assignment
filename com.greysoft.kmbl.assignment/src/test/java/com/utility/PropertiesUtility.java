package com.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.constants.Environment;

public class PropertiesUtility {

	public static String readProperty(Environment env, String propertyName) {
		Properties properties = new Properties();
		String resourcePath = "Configuration_Files/" + env + ".properties";
		System.out.println("PropertiesUtility: attempting to load resource -> " + resourcePath);

		// 1) Try to load from classpath (resources bundled with project)
		try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath)) {
			if (is != null) {
				properties.load(is);
				System.out.println("PropertiesUtility: loaded properties from classpath resource: " + resourcePath);
			} else {
				System.out.println("PropertiesUtility: classpath resource not found: " + resourcePath);
			}
		} catch (IOException e) {
			System.err.println("PropertiesUtility: failed to load properties from classpath resource: " + resourcePath
					+ ". " + e.getMessage());
		}

		// 2) If property not found in classpath-loaded properties, try filesystem path
		String value = null;
		if (properties.isEmpty()) {
			File propFile = new File(System.getProperty("user.dir") + File.separator + "Configuration_Files"
					+ File.separator + env + ".properties");
			System.out.println("PropertiesUtility: attempting to read file -> " + propFile.getAbsolutePath());
			if (!propFile.exists()) {
				System.err
						.println("PropertiesUtility: properties file not found on disk: " + propFile.getAbsolutePath());
			} else {
				try (FileReader fileReader = new FileReader(propFile)) {
					properties.load(fileReader);
					System.out.println(
							"PropertiesUtility: loaded properties from file system: " + propFile.getAbsolutePath());
				} catch (IOException e) {
					System.err.println(
							"PropertiesUtility: failed to load properties from file system: " + e.getMessage());
				}
			}
		}

		// Try to find the property with exact name first, then fallbacks
		value = properties.getProperty(propertyName);
		if (value == null) {
			value = properties.getProperty(propertyName.toUpperCase());
		}
		if (value == null) {
			value = properties.getProperty(propertyName.toLowerCase());
		}

		if (value == null) {
			System.err
					.println("PropertiesUtility: property '" + propertyName + "' not found in any loaded properties.");
			return null;
		}

		value = value.trim();
		System.out.println("PropertiesUtility: resolved property '" + propertyName + "' -> '" + value + "'");
		return value;
	}

	public static String readIntProperty(Environment qa, String string) {
		// TODO Auto-generated method stub
		return null;
	}

}
