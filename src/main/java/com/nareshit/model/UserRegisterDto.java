
package com.nareshit.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRegisterDto {

	private Long id;
	
	private String firstname;
	
	private String lastname;
	
	@NotBlank(message = "email cannot blank")
	@Schema(description = "email",example = "enter the email")
	@Column(name = "email")
	private String email;
	
	@NotBlank(message = "password cannot blank")
	@Schema(description = "password",example = "enter the password")
	@Column(name = "password")
	private String password; 
	
	private long contactId; 
	
}
