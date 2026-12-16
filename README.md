# EcoWaste - Smart Waste Collection System

## Overview

A microservices-based waste management system developed
using Java, Spring Boot, REST APIs and H2 databases.

## Architecture

- API Gateway: Port 8080
- Customer Service: Port 8081
- Waste Request Service: Port 8082
- Collection Service: Port 8083

## Requirements

- Java 17 or compatible JDK
- Maven Wrapper
- Windows PowerShell

## Running the application

Open a separate terminal in each project directory.

Configure the required customer authentication environment
variables before starting the relevant services.
Inspect application.properties for the variable names.

Run the following command in each project:

.\mvnw.cmd spring-boot:run

Start customer-service first, followed by
waste-request-service, collection-service and api-gateway.

Dashboard:
http://localhost:8080/dashboard.html

## Features

- Customer management
- Waste request management
- Collection scheduling
- Automatic request status synchronization
- Dashboard statistics
- Customer authentication
- API Gateway routing
- Layered architecture
- Separate service databases

## Security limitations

The gateway is configured for local development.
Gateway-wide authentication has not been implemented.
Do not expose the system publicly without security review.

## Verification

Compilation does not replace runtime integration testing.
Test all services and dashboard functionality before submission.
