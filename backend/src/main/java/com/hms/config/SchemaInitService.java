package com.hms.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Component
public class SchemaInitService implements CommandLineRunner {

    private final DataSource dataSource;

    public SchemaInitService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection();
                Statement statement = connection.createStatement()) {

            // Create schemas for Hospital A and Hospital B
            statement.execute("CREATE SCHEMA IF NOT EXISTS hospital_a");
            statement.execute("CREATE SCHEMA IF NOT EXISTS hospital_b");

            // In a real app, we would use Liquibase/Flyway to migrate these schemas.
            // For this quickstart, we assume Hibernate ddl-auto=update will handle table
            // creation
            // BUT Hibernate ddl-auto often blindly creates tables in the default schema if
            // not careful.
            // Since we set MultiTenantConnectionProvider, Hibernate should create tables
            // in the respective schemas primarily when they are ACCESSED, or we force init.

            // Actually, ddl-auto=update with Multi-tenancy is tricky.
            // It usually only updates the default schema.
            // We might need to manually create the tables for this demo if Hibernate
            // doesn't catch it.

            String createTableSql = "CREATE TABLE IF NOT EXISTS %s.patients (" +
                    "id SERIAL PRIMARY KEY, " +
                    "full_name VARCHAR(255), " +
                    "age INT, " +
                    "gender VARCHAR(50), " +
                    "contact_number VARCHAR(50), " +
                    "photo_url TEXT, " +
                    "registration_date DATE)";

            statement.execute(String.format(createTableSql, "hospital_a"));
            statement.execute(String.format(createTableSql, "hospital_b"));

            System.out.println("Schemas hospital_a and hospital_b initialized.");
        }
    }
}
