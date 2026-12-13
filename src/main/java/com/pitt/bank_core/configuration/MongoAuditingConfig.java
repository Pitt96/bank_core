package com.pitt.bank_core.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * Configuration class that enables automatic auditing
 * of creation and modification timestamps in MongoDB.
 */
@Configuration
@EnableMongoAuditing
public class MongoAuditingConfig {
}