package com.macd.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
	private static Connection con;
	public static Connection getMySqlConnection()
	{
		try {
			Properties props=new Properties();
			
			InputStream is = ConnectionFactory.class
			        .getClassLoader()
			        .getResourceAsStream("application.properties");


			props.load(is);
			final String URL=props.getProperty("jdbc.mysql.url");
			final String DB=props.getProperty("jdbc.mysql.db");
			final String USERNAME=props.getProperty("jdbc.mysql.username");
			final String PASSWORD=props.getProperty("jdbc.mysql.password");
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(URL+DB,USERNAME,PASSWORD);
//			System.out.println("Connected to mysql Succesfully!");
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		catch (ClassNotFoundException e) {
			System.out.println("unable to load Driver :"+e.getMessage());
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	public static Connection getPostgresConnection()
	{
		final String URL="jdbc:postgresql://localhost:5432/";
		final String DB="macd";
		final String USERNAME="root";
		final String PASSWORD="1234";
		try {
			Class.forName("org.postgresql.Driver");
			con = DriverManager.getConnection(URL+DB,USERNAME,PASSWORD);
//			System.out.println("Connected to postgres Succesfully!");
		} 
		catch (ClassNotFoundException e) {
			System.out.println("unable to load Driver :"+e.getMessage());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}	
}

/*
	getClass()
        .getClassLoader()
        .getResourceAsStream("application.properties")

*/