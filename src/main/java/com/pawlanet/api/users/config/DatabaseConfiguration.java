package com.pawlanet.api.users.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.pawlanet.api.users.services.impl.AuditorAwareImpl;

@EnableJpaAuditing
@Configuration
public class DatabaseConfiguration {

//	@Bean
//	@Primary
//	@ConfigurationProperties("spring.datasource")
//	public DataSource dataSource() {
//		return DataSourceBuilder.create().build();
//	}

	@Bean
	@Primary
	public AuditorAware<String> auditorProvider() {
		return new AuditorAwareImpl();
	}
}
