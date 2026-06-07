package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class baseClass {
	@BeforeSuite
	public void configBS()
	{
		System.out.println("connect toDB, Report Config");
	}
	
	@BeforeClass
	public void configBC()
	{
		System.out.println("Launch the Browser");
	}
	@BeforeMethod
	public void configBM()
	{
		System.out.println("Login");
	}
	@AfterMethod
	public void configAM()
	{
		System.out.println("logOut");
	}
	@AfterClass
	public void configAC()
	{
		System.out.println("close the Browser");
	}
	@AfterSuite
	public void configAS()
	{
		System.out.println("Close DB,report backup");
	}
}
