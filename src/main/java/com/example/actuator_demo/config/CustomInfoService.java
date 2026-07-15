package com.example.actuator_demo.config;

import org.springframework.boot.actuate.info.Info.Builder;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class CustomInfoService implements InfoContributor {

	@Override
	public void contribute(Builder builder) {
		Map<String,Object> details = new HashMap<>();
		details.put("name", "Employee Management Application");
		details.put("version", "1.0");
		details.put("up time", System.currentTimeMillis());
		
		builder.withDetail("custom-info", details);
		
	}

}
