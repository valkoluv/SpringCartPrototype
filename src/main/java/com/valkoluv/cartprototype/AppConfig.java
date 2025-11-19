package com.valkoluv.cartprototype;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"com.valkoluv.cartprototype.repository", "com.valkoluv.cartprototype.service", "com.valkoluv.cartprototype.model"})
public class AppConfig {
}
