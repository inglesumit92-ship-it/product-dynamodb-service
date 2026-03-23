# product-dynamodb-service

A simple REST API project using Java 17, Spring Boot, Maven, Amazon DynamoDB, Docker, and Jenkins.

## Features
- Create product
- Get product by id
- Get all products
- Update product
- Delete product
- JSON request and response only

## Project structure
```text
product-dynamodb-service
├── src
│   ├── main
│   │   ├── java/com/example/productapi
│   │   │   ├── config
│   │   │   ├── controller
│   │   │   ├── dto
│   │   │   ├── exception
│   │   │   ├── model
│   │   │   ├── repository
│   │   │   └── service
│   │   └── resources
│   └── test
├── Dockerfile
├── Jenkinsfile
├── pom.xml
└── postman
```

## API endpoints
- `POST /api/products`
- `GET /api/products/{id}`
- `GET /api/products`
- `PUT /api/products/{id}`
- `DELETE /api/products/{id}`

## Sample JSON request
```json
{
  "id": "P1001",
  "name": "Laptop",
  "category": "Electronics",
  "price": 59999.99,
  "stock": 15
}
```

## Sample JSON response
```json
{
  "id": "P1001",
  "name": "Laptop",
  "category": "Electronics",
  "price": 59999.99,
  "stock": 15
}
```

## Prerequisites
- Java 17
- Maven 3.9+
- AWS account
- DynamoDB table named `products`
- AWS credentials configured on machine or EC2
- Docker Desktop (for local Docker run)

## AWS credentials setup
Configure credentials using one of these:
- AWS CLI: `aws configure`
- Environment variables
- IAM role on EC2

Recommended for EC2: use an **IAM role** attached to the instance.

## DynamoDB table setup
Create a table:
- Table name: `products`
- Partition key: `id` (String)

## Run locally
```bash
mvn clean package
mvn spring-boot:run
```

Application URL:
```text
http://localhost:8080
```

## Build JAR
```bash
mvn clean package
```

Generated JAR:
```text
target/product-dynamodb-service-0.0.1-SNAPSHOT.jar
```

## Run with Docker
Build image:
```bash
docker build -t product-dynamodb-service:latest .
```

Run container:
```bash
docker run -d --name product-dynamodb-container -p 8080:8080 product-dynamodb-service:latest
```

## Deploy to EC2 without Docker
Copy JAR to EC2 and run:
```bash
java -jar product-dynamodb-service-0.0.1-SNAPSHOT.jar
```

## Deploy to EC2 with Docker
Install Docker on EC2, then run:
```bash
docker build -t product-dynamodb-service:latest .
docker run -d --name product-dynamodb-container -p 8080:8080 product-dynamodb-service:latest
```

## Jenkins pipeline
The included `Jenkinsfile` does this:
1. Checkout code
2. Build the project
3. Run tests
4. Build Docker image
5. Run Docker container

## Important note for EC2
To connect to DynamoDB from EC2, attach an IAM role with DynamoDB access to the instance.

## Suggested IAM permissions
Give access to:
- `dynamodb:GetItem`
- `dynamodb:PutItem`
- `dynamodb:UpdateItem`
- `dynamodb:DeleteItem`
- `dynamodb:Scan`

## Postman collection
Postman collection is available in the `postman` folder.
