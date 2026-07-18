package com.persistance;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.properties.AllQueries;
import com.to.UserDTO;

public class ExecuteQuery {

	private final List<UserDTO> userInfo = new ArrayList<UserDTO>();

	// ---------------------------------------
	public int updateData(Statement stmt, int id, String name) {

		//finding 
		AllQueries storedQuery = new AllQueries();
		String sqlQuery = storedQuery.doUpdate();
		int rValue = 0;

		try {
			String finalQuery = String.format(sqlQuery, name, id);
			System.out.println("E1 - Final query: " + finalQuery);
			rValue = stmt.executeUpdate(finalQuery);
			System.out.println("status returned from db: "+rValue);
		} catch (SQLException e) {
			System.out.println("E2 - Exception we get from DB while updating: " + e);
		}
		return rValue;
	}
	// ---------------------------------

	public List<UserDTO> getData(Statement stmt, int id) {

		AllQueries storedQuery = new AllQueries();
		String sqlQuery = storedQuery.getQuery();
		ResultSet rs = null;

		try {
			String finalQuery = String.format(sqlQuery, id);
			rs = stmt.executeQuery(finalQuery);

			while (rs.next()) {
				int id1 = rs.getInt("id");
				String name = rs.getString("name");
				String position = rs.getString("position");
				String phone_number = rs.getString("phone_number");
				String address = rs.getString("address");
				double salary = rs.getDouble("salary");

				userInfo.add(new UserDTO(id1, name, position, phone_number, address, salary));

			}
			
		} catch (SQLException e) {
			System.out.println("E3 - Exception we get from DB: " + e);
		}
		return userInfo;

	}

}
