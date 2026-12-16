# EcoWaste REST API Documentation

Gateway base URL: http://localhost:8080

## Customer Service

GET    /customers
GET    /customers/{id}
POST   /customers
PUT    /customers/{id}
DELETE /customers/{id}

Customer fields:
name, email, phone, address

Customer authentication is required.
Browser write requests may require a CSRF token.

## Waste Request Service

GET    /requests
POST   /requests
PUT    /requests/{id}
DELETE /requests/{id}
PUT    /requests/{id}/complete

Request fields:
customerId, customerName, wasteType,
address, collectionDate, status

## Collection Service

GET    /collections
POST   /collections
PUT    /collections/{id}
DELETE /collections/{id}

Collection fields:
requestId, customerName, address,
vehicleNumber, driverName, collectionDate, status

Completing a collection synchronizes the associated
waste request status.

## Architecture

Controller -> Service -> Repository -> Database

Each business microservice maintains its own database.
