package com.pravin93.my_app.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("com.pravin93.my_app.domain")
@EnableJpaRepositories("com.pravin93.my_app.repos")
@EnableTransactionManagement
public class DomainConfig {
}
