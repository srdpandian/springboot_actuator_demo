package com.example.actuator_demo.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseAsMessage {
	
	private String status;
	private String statusCode;
	private String message;
		

}
