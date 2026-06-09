package ams.cms.logger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import ams.cms.utility.Utils;
/*
 * Author by Sunny Soni
 */

public class AMSLogger
{
	private static String FILE_NAME;
	//private static final String FILE_PATH = "D:\\am_dev_project\\log\\";
	private static final String FILE_PATH = "/usr/app/Paths/AMS/ams/backofficelog/";
	
	private Class<?> cls;
	
	private static AMSLogger instance;
	
	private AMSLogger(Class<?> cls) 
	{
		this.cls = cls;
	}
	
	public static AMSLogger getInstance(Class<?> clsInfo) 
	{
		instance = new AMSLogger(clsInfo);
		return instance;
	}
	
	public Class<?> getCls() {
		return cls;
	}

	public void setCls(Class<?> cls) {
		this.cls = cls;
	}

	public void writeInfoLog(Object msg) 
	{
	//	writeLogs(msg, cls, "[Info]");
		System.out.println(msg);
	}
	public void writeExceptionLog(Object msg) 
	{
	//	writeLogs(msg, cls, "[Exception]");
		System.out.println(msg);
	}
	private void writeLogs(Object msg, Class<?> cls, String msgType) 
	{
		try
		{
			System.out.println();
			checkFileSize();
			
			boolean isFolderExist =	createFolderIfNotExist();
			if (isFolderExist)
			{
				File file = new File(FILE_PATH+FILE_NAME);
				
				Object obj = cls.newInstance();
				
				BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
				
				LocalDateTime curreDateTime = LocalDateTime.now();
				String format = curreDateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
				
				writer.append(format);
				writer.append(" ");
				writer.append(msgType.toUpperCase());
				writer.append(" [");
				writer.append(obj.getClass().getName()+"]  [");
				writer.append(obj.getClass().getSimpleName()+".java] - ");
				writer.append(msg+"\n");
				writer.close();
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void checkFileSize() 
	{
		boolean isRequiredToCreateNewFile = false;
		try 
		{
			File file = new File(FILE_PATH + FILE_NAME);
			if (file.exists()) 
			{
				long bytes = file.length();
				long kilobytes = (bytes / 1024);
	            long megabytes = (kilobytes / 1024);
	            if (10 < megabytes)
	            {
	            	isRequiredToCreateNewFile = true;
	            }
			}
			else
			{
				isRequiredToCreateNewFile = true;
			}
			if (isRequiredToCreateNewFile)
			{
				setNewFile();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setNewFile() {
		String strFileName = "ams-logger_"+Utils.getCurrentDate().getTime();
		System.out.println("File Name::"+strFileName);
		FILE_NAME = strFileName;
	}
	
	private boolean createFolderIfNotExist() 
	{
		try 
		{
			File file = new File(FILE_PATH);
			if(!file.exists())
			{
				file.mkdirs();
			}
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public static void deleteExistingLogFile() 
	{
		try 
		{
			File file =	new File(FILE_PATH);
			if (file.exists()) 
			{
				File[] files = file.listFiles();
				
				if (files.length == 0)
				{
					return;
				}
				
				for (File f:files) 
				{
					if (f.isFile() && f.exists())
					{
						f.delete();
					}
					else
					{
						//System.out.println("cant delete a file due to open or error");
					}
				}
			}
			else
			{
				//System.out.println("Folder not exist");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
