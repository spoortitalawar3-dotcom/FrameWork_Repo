package com.comcast.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;



public class Database_Utility {
   Connection conn;

  public void getDbconnection() throws SQLException
  {
	  try {
		
	
	  Driver d=new Driver();
	  DriverManager.registerDriver(d);
	  
	  conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
	  } catch (Exception e) {
			
		
	  }}
	public void closeDbconnection() throws SQLException
	{
		conn.close();
	}
	public ResultSet executeConSelectQuery(String query) throws SQLException
	{
		ResultSet set=null;
		try {
		
	
		Statement stat = conn.createStatement();
		 set = stat.executeQuery(query);
		
	} catch (Exception e) {
		// TODO: handle exception
	}
		return set;
	}
	public int ExecuteNonSelectQuerry(String query) throws SQLException
	{
		int ret=0;
		try {
			
		Statement stat = conn.createStatement();
		 ret = stat.executeUpdate(query);
		} catch (Exception e) {
			// TODO: handle exception
		}
		return ret;
	}
  
}
