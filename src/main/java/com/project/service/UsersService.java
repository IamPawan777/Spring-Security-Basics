package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.dto.ChangePasswordDto;
import com.project.dto.UserInformationDto;
import com.project.dto.UserLoginDto;
import com.project.entiry.UserInformation;
import com.project.repository.UserRepository;

@Service
public class UsersService {
	@Autowired
	UserRepository userRepository;

	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();			// secure password
	
	
	public String signupUser(UserInformationDto dto) {
		//entity to DTO		
		if(userRepository.findById(dto.getEmail()).isPresent()) {
			return "Email Already Existed, Please Try Again...!";
		}
		else {
			UserInformation userInfo = new UserInformation(dto.getEmail(), dto.getPassword(), dto.getMobile(), dto.getUsername());
			
			userRepository.save(userInfo);
			dto.setPassword(encoder.encode(dto.getPassword()));
			return "User Created Successfully...!";
		}
	}
	

	public String signinUser(UserLoginDto userLoginDto) {
		UserInformation byEmailAndPassword = userRepository.findByEmailAndPassword(userLoginDto.getEmail(), userLoginDto.getPassword());		
		if(byEmailAndPassword != null) {
			return "User Login Success. WelCome "+byEmailAndPassword.getUsername();
		}
		else {
			return "Invalid Credential, Try Again..!";
		}
	}

	
	
	public String changePassword(ChangePasswordDto changePassword, String userId) {
		Optional<UserInformation> byId = userRepository.findById(userId);
		
		if(byId.isPresent()) {
			UserInformation userInformation = byId.get();
			userInformation.setPassword(changePassword.getNewPassword());
			userRepository.save(userInformation);
			
			return "User Password change Successfully";
		}
		else {
			return "User not found "+userId;
		}
	}

	
	
	public String deleteProfile(String userId) {
		Optional<UserInformation> byId = userRepository.findById(userId);
		
		if(byId.isPresent()) {
			userRepository.deleteById(userId);
			return "user deleted Successfully";
		}
		else {
			return "User not Found "+userId;
		}		
	}

	
	
	public List<UserInformation> getAllInfo() {		
		return userRepository.findAll();
	}

}
