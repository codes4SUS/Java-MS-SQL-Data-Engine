package com.controller;

//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.util.List;

import com.buisnesslogic.Logic;
import com.to.UserDTO;

public class Main {

	public static void main(String [] args) {
		
		Logic logic = new Logic();
		
		List<UserDTO> fetched = logic.getInfo(4);
		System.out.println("return fro getInfo: "+fetched);
		
		int updateStatus = logic.getUpdate(3,"Raju");
		System.out.println("Update Status: "+updateStatus);
	}
}
