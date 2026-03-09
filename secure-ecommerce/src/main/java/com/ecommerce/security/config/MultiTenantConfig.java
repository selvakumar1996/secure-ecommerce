package com.ecommerce.security.config;

import com.ecommerce.security.multitenancy.TenantAwareRoutingDataSource;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class MultiTenantConfig {

    @Bean
    public DataSource dataSource() {

        TenantAwareRoutingDataSource routingDataSource = new TenantAwareRoutingDataSource();

        Map<Object, Object> dataSources = new HashMap<>();

        // tenant1 datasource
        dataSources.put("tenant1", DataSourceBuilder.create()
                .url("jdbc:postgresql://localhost:5432/tenant1")
                .username("postgres")
                .password("1234")
                .driverClassName("org.postgresql.Driver")
                .build());

        // tenant2 datasource
        dataSources.put("tenant2", DataSourceBuilder.create()
                .url("jdbc:postgresql://localhost:5432/tenant2")
                .username("postgres")
                .password("1234")
                .driverClassName("org.postgresql.Driver")
                .build());

        routingDataSource.setTargetDataSources(dataSources);
        routingDataSource.setDefaultTargetDataSource(dataSources.get("tenant1"));

        return routingDataSource;
    }
}