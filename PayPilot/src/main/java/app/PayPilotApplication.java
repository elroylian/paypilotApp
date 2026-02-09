package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
//@ComponentScan(basePackages="com.paypilot.bills.controller,com.paypilot.bills.domain,com.paypilot.bills.repository")
public class PayPilotApplication{
	
	public static void main(String[] args) {
		SpringApplication.run(PayPilotApplication.class, args);
	}

}
