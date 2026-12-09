package com.subhom.config;

import java.beans.ConstructorProperties;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@ComponentScan(basePackages="com.subhom")
@PropertySource("classpath:application.properties")
public class SpringConfig {
	

}
