# Secure Banking Backend

A secure banking backend system built with Spring Boot, featuring AWS integration for enhanced security and reliability.

## Features

- **Account Management**: Create accounts, deposit, withdraw, and transfer funds
- **Transaction Processing**: Asynchronous transaction processing with AWS SQS
- **Security**: Data encryption using AWS KMS
- **Analytics**: Top spenders analysis and transaction filtering
- **Audit Logging**: Comprehensive audit trails for compliance
- **Database**: PostgreSQL with JPA/Hibernate

## Technology Stack

- **Backend**: Java 17, Spring Boot 3.2
- **Database**: PostgreSQL
- **Cloud Services**: AWS (RDS, KMS, SQS)
- **Build Tool**: Maven
- **Security**: Spring Security

## Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Controller    │────│    Service      │────│   Repository    │
│     Layer       │    │     Layer       │    │     Layer       │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                              │
                              ▼
                    ┌─────────────────┐
                    │   AWS Services  │
                    │  KMS │ SQS │RDS │
                    └─────────────────┘
```

## API Endpoints

### Account Management
- `POST /api/banking/accounts` - Create new account
- `GET /api/banking/accounts/{id}/balance` - Get account balance

### Transactions
- `POST /api/banking/accounts/{id}/deposit` - Deposit funds
- `POST /api/banking/accounts/{id}/withdraw` - Withdraw funds
- `POST /api/banking/transfer` - Transfer between accounts
- `GET /api/banking/transactions` - Get filtered transactions

### Analytics
- `GET /api/banking/analytics/top-spenders` - Get top spending accounts

## Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL 12+
- AWS Account with configured credentials

### Environment Variables
```bash
DB_HOST=localhost
DB_PORT=5432
DB_NAME=banking_db
DB_USERNAME=banking_user
DB_PASSWORD=your_password
AWS_REGION=us-east-1
KMS_KEY_ID=alias/banking-encryption-key
SQS_TRANSACTION_QUEUE=banking-transactions
SQS_AUDIT_QUEUE=banking-audit-logs
```

### Running the Application
```bash
# Clone the repository
git clone <repository-url>
cd secure-banking-backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

## Security Features

- **Data Encryption**: Sensitive data encrypted using AWS KMS
- **Audit Logging**: All transactions logged for compliance
- **Input Validation**: Comprehensive request validation
- **Authentication**: Spring Security integration
- **Secure Communication**: HTTPS enforcement

## AWS Integration

### KMS (Key Management Service)
- Encrypts sensitive transaction data
- Manages encryption keys securely

### SQS (Simple Queue Service)
- Asynchronous transaction processing
- Failure recovery and retry mechanisms
- Audit log message queuing

### RDS (Relational Database Service)
- Managed PostgreSQL instance
- Automated backups and scaling
- High availability configuration

## Development

### Project Structure
```
src/
├── main/
│   ├── java/com/varun/banking/
│   │   ├── controller/     # REST controllers
│   │   ├── service/        # Business logic
│   │   ├── repository/     # Data access layer
│   │   ├── model/          # JPA entities
│   │   ├── dto/            # Data transfer objects
│   │   ├── config/         # Configuration classes
│   │   └── aws/            # AWS service integrations
│   └── resources/
│       └── application.yml # Application configuration
└── test/                   # Test classes
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.