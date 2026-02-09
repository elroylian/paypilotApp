package app;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@ComponentScan(basePackages="app,app.bills,app.user")
public class PayPilotApplication{
	
	public static void main(String[] args) {
		SpringApplication.run(PayPilotApplication.class, args);
	}

}
