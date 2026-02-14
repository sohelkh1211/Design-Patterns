package com.sohel.design.patterns;

import com.sohel.design.patterns.strategy.DepositService;
import com.sohel.design.patterns.strategy.DepositStrategy;
import com.sohel.design.patterns.strategy.Request;
import lombok.AllArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Map;

@SpringBootApplication
public class PatternsApplication {

    public static void main(String[] args) {
		ConfigurableApplicationContext context =
				SpringApplication.run(PatternsApplication.class, args);

		// Strategy Design Pattern
		DepositService depositService = context.getBean(DepositService.class);
		Request request = Request.builder()
				.leadId("SBIY227438919")
				.depositType("Modify")
				.build();
		depositService.process(request);

	}

}
