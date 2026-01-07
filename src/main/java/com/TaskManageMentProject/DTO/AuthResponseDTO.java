package com.TaskManageMentProject.DTO;

public class AuthResponseDTO {
	public String token;
	public String message;
	
	public AuthResponseDTO() {}   // Manually creation of NoArgsConstructor i.e, without using any Annotation
	
	public AuthResponseDTO(String token,String message) {   // Manually creation of AllArgsConstructor i.e, without using any Annotation
		this.token=token;
		this.message=message;
	}

}
