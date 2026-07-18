package com.buisnesslogic;

//import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import com.persistance.DBConnection;
import com.persistance.ExecuteQuery;
import com.to.UserDTO;

public class Logic {
	
	public int getUpdate(int id, String name) {
		DBConnection conn = new DBConnection();
		Statement stmt = null;
		int rValue = 0;
		try {
			stmt = conn.getConnection();
			
		}catch(Exception e) {
			System.out.println("Exception came at getting connection for update: "+e);
		}finally {
			if(stmt!= null) {
				System.out.println("What is stmt: "+stmt);
				ExecuteQuery eq = new ExecuteQuery();
				rValue = eq.updateData(stmt, id,name);
			}
			
		}
		 return rValue;
	}

	public List<UserDTO> getInfo(int id) {
		
		DBConnection conn = new DBConnection();
		Statement stmt=null;
		List<UserDTO> fetchedDataList=null;
		try {
			stmt = conn.getConnection();
//			System.out.println("L1 - statement object : "+ stmt);
		}catch(Exception e){
			System.out.println("L2 - Doesn't connect to the DB because: "+e);
		}finally {
			if(stmt != null) {
				ExecuteQuery data = new ExecuteQuery();
				fetchedDataList = data.getData(stmt, id);
//				System.out.println("L3 - Fetched Data: "+fetchedData);
				
			}
		}
		
		for (UserDTO userDTO : fetchedDataList) {
			System.out.println("ID: "+userDTO.getId());
			
		}
		return fetchedDataList;
	}
}
