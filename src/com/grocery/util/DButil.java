package com.grocery.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DButil {
      private static Connection con;
     public static Connection getConnection() {
    	 try {
    		 if(con==null) {
    			 Class.forName("oracle.jdbc.driver.OracleDriver");
    			 con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","shabu2006**");
    		 }
    	 }
    	 catch(Exception e) {
    		 System.out.println(e);
    	 }
    	 return con;
     }
}
