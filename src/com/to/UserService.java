package com.to;

import java.util.ArrayList;
import java.util.List;

public class UserService {

	private final List<UserDTO> userInfo = new ArrayList<>();
	
//	public UserService() {
//		userInfo.add(new UserDTO())
//	}
	
	public List<UserDTO> getAllUserInfo(){
		return new ArrayList<>(userInfo);
	}
}
