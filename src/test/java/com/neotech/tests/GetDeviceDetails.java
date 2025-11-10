package com.neotech.tests;

import java.net.MalformedURLException;
import java.net.URL;

import org.junit.jupiter.api.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class GetDeviceDetails {
	@Test
	public void getDetails() throws MalformedURLException {
		AndroidDriver driver;

		// Specify the used Appium server
		URL url;

		// Instantiate the suitable Android device from your test
		UiAutomator2Options options = new UiAutomator2Options();

		// For now, we will use the local path
		String appPath = System.getProperty("user.dir") + "/src/test/resources/apps/calculator.apk";
		options.setApp(appPath);

		// if url is used
		// options.setApp("https://xyz.extension/someapplication.apk");

		url = new URL("http://localhost:4723/");

		driver = new AndroidDriver(url, options);
	
		// Let's get the device name and platform version
		System.out.println("Device name --> " + driver.getCapabilities().getCapability("deviceName").toString());
		System.out.println("Device name --> " + driver.getCapabilities().getCapability("platformVersion").toString());

		driver.quit();

	}
}
