package com.TaskManageMentProject.Entity;

import java.time.LocalDateTime;

import com.TaskManageMentProject.Enum.Role;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_Auth")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class UserAuthentication {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true,nullable=false)
	private String userName;
	@Column(unique=true,nullable=false)
	private String userOfficialMail;
	@Column(unique=true,nullable=false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private Role role;
	
	
	//This is for checking User activity and their login time, logout time e.t.c
	private Boolean active=true;
	
	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	private LocalDateTime createdAt=LocalDateTime.now(); // This LocalDateTime() will automatically fetch my System time as soon as I got logged in

	public String getUserOfficialEmail() {
		// TODO Auto-generated method stub
		return userOfficialMail;
	}

	 

}
