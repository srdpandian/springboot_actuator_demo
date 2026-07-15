package com.example.actuator_demo.util;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseAsList {
	
	
	private String status;
	private String statusCode;
	private List<?> list;
}
