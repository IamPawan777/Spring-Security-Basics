package com.project.entiry;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UserInformation {
	@Id
	private String email;
	
	private String password;
	private String mobile;
	private String username;
}
