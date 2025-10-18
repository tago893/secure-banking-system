# Secure Banking System - Full Stack Application

A comprehensive, production-ready banking system built with Spring Boot MVC architecture, featuring AWS integration, security, and a modern web interface.

## 🏗️ Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │────│   Controller    │────│    Service      │
│  (HTML/CSS/JS)  │    │     Layer       │    │     Layer       │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                              │                        │
                              ▼                        ▼
                    ┌─────────────────┐    ┌─────────────────┐
                    │   Security      │    │   Repository    │
                    │   & Auth        │    │     Layer       │
                    └─────────────────┘    └─────────────────┘
                                                      │
                                                      ▼
                                          ┌─────────────────┐
                                          │   Database      │
                                          │  (PostgreSQL)   │
                                          └─────────────────┘
                                                      │
                                                      ▼
                                          ┌─────────────────┐
                                          │   AWS Services  │
                                          │  KMS │ SQS │RDS │
                                          └─────────────────┘
```

## 🚀 Features

### Core Banking Operations
- ✅ **Account Management**: Create, activate/deactivate accounts
- ✅ **Transactions**: Deposit, withdraw, transfer with validation
- ✅ **Balance Inquiries**: Real-time balance checking
- ✅ **Batch Processing**: Multiple transaction processing

### Advanced Features
- ✅ **Analytics Dashboard**: Real-time statistics and insights
- ✅ **Top Spenders Analysis**: Track actual spending (not balance)
- ✅ **Transaction History**: Advanced filtering and search
- ✅ **Data Export**: CSV export for reporting
- ✅ **Account Search**: Find accounts by ID patterns

### Security & Compliance
- ✅ **Authentication**: Role-based access (User/Admin)
- ✅ **Data Encryption**: AWS KMS integration
- ✅ **Audit Logging**: Complete transaction trails
- ✅ **Input Validation**: Comprehensive request validation
- ✅ **Error Handling**: Graceful error management

### Technical Excellence
- ✅ **MVC Architecture**: Clean separation of concerns
- ✅ **RESTful APIs**: Standard HTTP methods and status codes
- ✅ **Responsive UI**: Works on desktop, tablet, mobile
- ✅ **Real-time Updates**: Live dashboard statistics
- ✅ **Exception Handling**: Global error management

## 🛠️ Technology Stack

### Backend
- **Java 17**: Modern Java features
- **Spring Boot 3.2**: Latest framework version
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database abstraction
- **Hibernate**: ORM framework
- **Spring Actuator**: Monitoring and health checks

### Frontend
- **HTML5**: Semantic markup
- **CSS3**: Modern styling with Grid/Flexbox
- **Vanilla JavaScript**: No external dependencies
- **Responsive Design**: Mobile-first approach

### Database & Cloud
- **PostgreSQL**: Production database
- **H2**: Testing database
- **AWS KMS**: Encryption key management
- **AWS SQS**: Asynchronous message processing
- **AWS RDS**: Managed database service

### Development & Testing
- **Maven**: Build and dependency management
- **JUnit 5**: Unit and integration testing
- **Spring Boot Test**: Testing framework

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
## 🎯 
Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+ (optional, can use wrapper)
- PostgreSQL 12+ (for production)

### Running the Application

#### Option 1: Using Maven (Recommended)
```bash
# Clone the repository
git clone <repository-url>
cd secure-banking-backend

# Run with Maven
mvn spring-boot:run
```

#### Option 2: Using JAR
```bash
# Build the application
mvn clean package

# Run the JAR
java -jar target/secure-banking-backend-1.0.0.jar
```

#### Option 3: Development Mode
```bash
# For Windows
run-app.bat

# For Unix/Linux/Mac
./run-app.sh
```

### Accessing the Application
- **Web Interface**: http://localhost:8080
- **API Documentation**: http://localhost:8080/actuator
- **Health Check**: http://localhost:8080/actuator/health

### Default Credentials
- **User**: `user` / `password` (Basic operations)
- **Admin**: `admin` / `admin123` (Full access)

## 📱 Web Interface Guide

### Login & Authentication
1. Open http://localhost:8080
2. Click "Login" button
3. Enter credentials (user/password or admin/admin123)
4. Access granted based on role

### Dashboard Overview
- **Real-time Statistics**: Account counts, transaction volumes
- **Quick Actions**: Create accounts, perform transactions
- **Analytics**: Top spenders, transaction history

### Account Management
- **Create Account**: Set initial deposit, get unique account ID
- **View All Accounts**: Paginated list with search functionality
- **Account Details**: Balance, spending, transaction count
- **Admin Actions**: Activate/deactivate accounts

### Banking Operations
- **Deposit**: Add funds to any account
- **Withdraw**: Remove funds (with balance validation)
- **Transfer**: Move funds between accounts
- **Balance Inquiry**: Check current account balance

### Analytics & Reporting
- **Top Spenders**: Accounts ranked by actual spending
- **Transaction History**: Filter by account, amount, date
- **Data Export**: Download transaction reports (Admin only)

## 🔧 API Endpoints

### Authentication
All endpoints require Basic Authentication except health checks.

### Account Management
```http
POST   /api/banking/accounts                    # Create account
GET    /api/banking/accounts                    # List accounts
GET    /api/banking/accounts/{id}               # Account details
PUT    /api/banking/accounts/{id}/deactivate    # Deactivate (Admin)
PUT    /api/banking/accounts/{id}/reactivate    # Reactivate (Admin)
GET    /api/banking/accounts/search?query=      # Search accounts
```

### Banking Operations
```http
POST   /api/banking/accounts/{id}/deposit       # Deposit funds
POST   /api/banking/accounts/{id}/withdraw      # Withdraw funds
POST   /api/banking/transfer                    # Transfer funds
GET    /api/banking/accounts/{id}/balance       # Get balance
POST   /api/banking/transactions/batch          # Batch transactions
```

### Analytics & Reporting
```http
GET    /api/banking/dashboard/stats             # Dashboard statistics (Admin)
GET    /api/banking/analytics/top-spenders      # Top spenders analysis
GET    /api/banking/transactions                # Transaction history
GET    /api/banking/transactions/export         # Export CSV (Admin)
```

### Monitoring
```http
GET    /actuator/health                         # Application health
GET    /actuator/info                           # Application info
GET    /actuator/metrics                        # Application metrics
```

## 🧪 Testing

### Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=BankingServiceIntegrationTest

# Run with coverage
mvn test jacoco:report
```

### Test Coverage
- ✅ **Unit Tests**: Service layer business logic
- ✅ **Integration Tests**: Full application workflow
- ✅ **API Tests**: REST endpoint validation
- ✅ **Security Tests**: Authentication and authorization

### Manual Testing Scenarios

#### Basic Workflow
1. Create multiple accounts with different initial deposits
2. Perform deposits, withdrawals, and transfers
3. Check balances and verify calculations
4. View transaction history and analytics

#### Edge Cases
1. Try negative amounts (should be rejected)
2. Withdraw more than balance (should fail)
3. Transfer to same account (should fail)
4. Use invalid account IDs (should return errors)

#### Security Testing
1. Access endpoints without authentication
2. Try admin operations with user credentials
3. Test input validation with invalid data

## 🔒 Security Features

### Authentication & Authorization
- **Basic Authentication**: Username/password based
- **Role-based Access**: User and Admin roles
- **Endpoint Protection**: Different access levels per endpoint

### Data Protection
- **Input Validation**: Comprehensive request validation
- **SQL Injection Prevention**: JPA/Hibernate protection
- **XSS Prevention**: Proper output encoding
- **CSRF Protection**: Can be enabled for web forms

### AWS Security Integration
- **KMS Encryption**: Sensitive data encryption
- **SQS Security**: Secure message queuing
- **RDS Security**: Database encryption at rest

### Audit & Compliance
- **Transaction Logging**: Complete audit trail
- **Error Logging**: Comprehensive error tracking
- **Access Logging**: User activity monitoring

## 🚀 Production Deployment

### Environment Configuration
```yaml
# Production application.yml
spring:
  datasource:
    url: jdbc:postgresql://your-rds-endpoint:5432/banking_prod
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
  
aws:
  region: ${AWS_REGION}
  kms:
    key-id: ${KMS_KEY_ID}
  sqs:
    transaction-queue: ${SQS_TRANSACTION_QUEUE}
    audit-queue: ${SQS_AUDIT_QUEUE}
```

### Required Environment Variables
```bash
DB_HOST=your-rds-endpoint
DB_USERNAME=banking_user
DB_PASSWORD=secure_password
AWS_REGION=us-east-1
KMS_KEY_ID=alias/banking-encryption-key
SQS_TRANSACTION_QUEUE=banking-transactions-prod
SQS_AUDIT_QUEUE=banking-audit-logs-prod
```

### AWS Setup Checklist
- [ ] Create RDS PostgreSQL instance
- [ ] Set up KMS encryption key
- [ ] Create SQS queues for transactions and audit logs
- [ ] Configure IAM roles and policies
- [ ] Set up VPC and security groups

### Monitoring & Alerting
- **Health Checks**: Spring Actuator endpoints
- **Metrics**: Custom business metrics
- **Logging**: Structured logging with correlation IDs
- **Alerts**: Set up CloudWatch alarms

## 🔄 Development Workflow

### Project Structure
```
src/
├── main/
│   ├── java/com/varun/banking/
│   │   ├── controller/          # REST controllers
│   │   ├── service/             # Business logic
│   │   ├── repository/          # Data access
│   │   ├── model/               # JPA entities
│   │   ├── dto/                 # Data transfer objects
│   │   ├── config/              # Configuration classes
│   │   ├── aws/                 # AWS integrations
│   │   └── exception/           # Exception handling
│   ├── resources/
│   │   ├── static/              # Web interface files
│   │   └── application.yml      # Configuration
└── test/                        # Test classes
```

### Adding New Features
1. **Model**: Create/update JPA entities
2. **Repository**: Add data access methods
3. **Service**: Implement business logic
4. **Controller**: Create REST endpoints
5. **DTO**: Define request/response objects
6. **Frontend**: Update web interface
7. **Tests**: Add comprehensive tests

### Code Quality Standards
- **Clean Code**: Follow SOLID principles
- **Documentation**: Comprehensive JavaDoc
- **Testing**: Minimum 80% code coverage
- **Security**: Regular security reviews
- **Performance**: Monitor and optimize

## 📈 Performance Considerations

### Database Optimization
- **Indexing**: Proper database indexes
- **Connection Pooling**: HikariCP configuration
- **Query Optimization**: Efficient JPA queries
- **Caching**: Redis for frequently accessed data

### Application Performance
- **Async Processing**: SQS for heavy operations
- **Pagination**: Large dataset handling
- **Compression**: Response compression
- **CDN**: Static asset delivery

### Scalability
- **Horizontal Scaling**: Multiple application instances
- **Load Balancing**: Distribute traffic
- **Database Scaling**: Read replicas
- **Microservices**: Future service decomposition

## 🤝 Contributing

### Development Setup
1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Make changes and add tests
4. Commit changes (`git commit -m 'Add amazing feature'`)
5. Push to branch (`git push origin feature/amazing-feature`)
6. Open Pull Request

### Coding Standards
- Follow Java naming conventions
- Use meaningful variable and method names
- Add comprehensive JavaDoc comments
- Write unit tests for all new features
- Follow existing code style

### Pull Request Process
1. Ensure all tests pass
2. Update documentation as needed
3. Add/update API documentation
4. Request code review from maintainers
5. Address review feedback

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

### Getting Help
- **Documentation**: Check this README and code comments
- **Issues**: Create GitHub issues for bugs/features
- **Discussions**: Use GitHub discussions for questions

### Common Issues
1. **Port 8080 in use**: Change server.port in application.yml
2. **Database connection**: Verify PostgreSQL is running
3. **AWS credentials**: Check AWS configuration
4. **Authentication fails**: Verify username/password

### Performance Troubleshooting
1. Check application logs for errors
2. Monitor database connection pool
3. Verify AWS service connectivity
4. Check system resources (CPU, memory)

---

**Built with ❤️ for secure, scalable banking operations**