CLOUDJOURNAL – AWS-POWERED JOURNAL MANAGEMENT APPLICATION

CloudJournal is a cloud-enabled Journal Management Application developed using Java, Spring Boot, MongoDB Atlas and AWS services.

The project demonstrates how a Spring Boot application can integrate with multiple AWS services for cloud-based data storage, file uploads and serverless event processing.

--------------------------------------------------

TECHNOLOGIES USED

Backend:
- Java 17
- Spring Boot
- Spring Data MongoDB
- REST APIs
- Maven

Database and Cloud Services:
- MongoDB Atlas
- Amazon DynamoDB
- Amazon S3
- AWS Lambda
- Amazon EC2
- AWS IAM
- Amazon CloudWatch

--------------------------------------------------

FEATURES

- RESTful APIs for journal entry management.
- User management using Spring Boot.
- MongoDB Atlas integration for data persistence.
- DynamoDB integration for cloud-based NoSQL storage.
- Journal data operations using DynamoDB.
- File upload functionality using Amazon S3.
- Automatic Lambda execution through S3 event notifications.
- CloudWatch integration for monitoring Lambda execution logs.
- Deployment of the Spring Boot application on Amazon EC2.

--------------------------------------------------

AWS ARCHITECTURE

1. Amazon EC2 – Hosts the Spring Boot application.
2. MongoDB Atlas – Stores journal and user data.
3. Amazon DynamoDB – Provides NoSQL database functionality.
4. Amazon S3 – Stores uploaded files.
5. AWS Lambda – Executes automatically when configured S3 events occur.
6. Amazon CloudWatch – Collects Lambda execution logs.
7. AWS IAM – Manages permissions for accessing AWS services.

--------------------------------------------------

APPLICATION WORKFLOW

- Users interact with the application through REST APIs.
- Spring Boot processes incoming requests.
- Journal data is stored using MongoDB Atlas or DynamoDB, depending on the functionality.
- Uploaded files are stored in Amazon S3.
- S3 events trigger the configured Lambda function.
- Lambda execution logs are available in Amazon CloudWatch.

--------------------------------------------------

RUNNING THE PROJECT LOCALLY

Prerequisites:
- Java 17 or later
- Maven
- MongoDB Atlas account
- AWS account with the required IAM permissions

Step 1: Clone the repository

git clone https://github.com/gaikwadaditi2124/CloudJournal-AWS.git

Step 2: Navigate to the project directory

cd CloudJournal-AWS

Step 3: Configure environment variables

Set your MongoDB connection string using:

MONGODB_URI=your_mongodb_connection_string

Configure AWS access securely using an appropriate IAM role or AWS credential provider.

Step 4: Run the application

Windows:

.\mvnw.cmd spring-boot:run

Linux/macOS:

./mvnw spring-boot:run

Application URL:

http://localhost:8080

--------------------------------------------------

SECURITY

- Database credentials are configured through environment variables.
- AWS access is managed using IAM permissions.
- Sensitive credentials and private keys should never be committed to the repository.

--------------------------------------------------

LEARNING OUTCOMES

- Building REST APIs using Spring Boot.
- Integrating MongoDB Atlas and DynamoDB.
- Deploying Java applications on Amazon EC2.
- Implementing file uploads using Amazon S3.
- Configuring S3 event notifications with AWS Lambda.
- Monitoring serverless execution using CloudWatch.
- Managing cloud permissions using AWS IAM.
- Using Git and GitHub for version control.

--------------------------------------------------

AUTHOR

Aditi Gaikwad

Computer Engineering

GitHub: https://github.com/gaikwadaditi2124
