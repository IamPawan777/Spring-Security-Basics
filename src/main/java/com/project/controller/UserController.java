package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.ChangePasswordDto;
import com.project.dto.UserInformationDto;
import com.project.dto.UserLoginDto;
import com.project.entiry.UserInformation;
import com.project.service.UsersService;

@RestController
public class UserController {
	
	@Autowired
	UsersService userService;
	
	@PostMapping("/public/user/signup")
	public String signupUser(@RequestBody UserInformationDto userInformationDto) {
		return userService.signupUser(userInformationDto);
	}
	
	
	@PostMapping("/public/user/signin")
	public String signinUser(@RequestBody UserLoginDto userLoginDto) {
		return userService.signinUser(userLoginDto);
	}
	
	
//	@PreAuthorize("hasRole('ADMIN')")				// only  'ADMIN' roles can access
	@GetMapping("/public/all/info")
	public List<UserInformation> getAllInfo() {
		return userService.getAllInfo();
	}
	
	
	@PostMapping("/api/user/change/password/{userId}")
	public String changePassword(@RequestBody ChangePasswordDto changePassword, @PathVariable String userId) {
		return userService.changePassword(changePassword, userId);
	}
	
	
	@DeleteMapping("/api/user/delete/user/{userId}")
	public String deleteProfile(@PathVariable String userId) {
		return userService.deleteProfile(userId);
	}
	
	
}
