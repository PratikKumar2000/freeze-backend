package com.dating.freeze.configuration;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.neo4j.core.ReactiveNeo4jClient;
import org.springframework.data.neo4j.core.transaction.Neo4jTransactionManager;

@Configuration
public class AppConfig {
	
	@Bean
    public Neo4jTransactionManager transactionManager(ReactiveNeo4jClient neo4jClient) {
        return new Neo4jTransactionManager(neo4jDriver());
    }
	
	@Bean
    public Driver neo4jDriver() {
        return GraphDatabase.driver("bolt://localhost:7687", AuthTokens.basic("neo4j", "pratikkumar"));
    }
}
