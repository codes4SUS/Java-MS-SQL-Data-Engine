package com.properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AllQueries {
	
	Properties props = new Properties();
    String sqlQuery=null;
    
    public String getQuery() {
        
       
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            
         
            sqlQuery = props.getProperty("SELECT_SQL");
            
//            System.out.println("SQL Query: " + sqlQuery);
            
        } catch (IOException e) {
            System.err.println("Error: Could not find or read config.properties file.");
            e.printStackTrace();
        }
        return sqlQuery;
    }
    
    public String doUpdate() {
        
        
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            
         
            sqlQuery = props.getProperty("UPDATE_SQL");
            
//            System.out.println("SQL Query: " + sqlQuery);
            
        } catch (IOException e) {
            System.err.println("Error: Could not find or read config.properties file.");
            e.printStackTrace();
        }
        return sqlQuery;
    }
}