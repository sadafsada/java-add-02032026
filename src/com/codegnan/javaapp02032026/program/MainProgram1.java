package com.codegnan.javaapp02032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram1 {
	public static void main(String[] args) {
		Connection dbConn=null;
		Statement dbStmt=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");			
			dbConn=DriverManager.getConnection("jdbc:mysql://localhost:3306/codg_jfs_050","root","Sadaf@2003");		
			dbStmt=dbConn.createStatement();
			String sql="INSERT INTO employee_information ";
			sql+="VALUES(";
			sql+="108,'aruna','aru','2020-02-03','auna@gamil.com','777777779' ";
			sql+=")";
			int noOfRowsAffected=dbStmt.executeUpdate(sql);
			if(noOfRowsAffected!=0) {
				System.out.print("record saved successfully");
			}
				
			
		}catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
		catch(SQLException sqlEX) {
			sqlEX.printStackTrace();
		}finally {
			try {
				if(dbStmt!=null) {
					dbStmt.close();
					
				}
				if(dbConn!=null) {
					dbConn.close();
					
				}
			}catch(SQLException sqlEX) {
				sqlEX.printStackTrace();
			}
		}
		
	
	}
}
