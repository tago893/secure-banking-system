# Local Development Setup

## Quick Start (No AWS Dependencies)

The application is configured to run locally without any AWS services. All AWS components are disabled by default.

### Prerequisites
- **Java 17+**: Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
- **Maven 3.6+**: Download from [Apache Maven](https://maven.apache.org/download.cgi) (optional but recommended)

### Option 1: Full Application (Recommended)

#### With Maven:
```bash
# Run the complete Spring Boot application
mvn spring-boot:run
```

#### With Batch Script (Windows):
```bash
# Run using the provided script
run-app.bat
```

**Access the application:**
- Web Interface: http://localhost:8080
- H2 Database Console: http://localhost:8080/h2-console
- Health Check: http://localhost:8080/actuator/health

**Login Credentials:**
- User: `user` / `password` (Basic operations)
- Admin: `admin` / `admin123` (Full access including analytics)

### Option 2: Core System Only

If you don't have Maven installed, you can test the core banking logic:

```bash
# Test core banking system
test-core.bat
```

This will compile and run the core banking classes without Spring Boot.

## Local Configuration

### Database
- **H2 In-Memory Database**: Automatically configured
- **Data Persistence**: Data is reset on application restart
- **Console Access**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:banking_db`
  - Username: `sa`
  - Password: (empty)

### AWS Services (Disabled)
All AWS services are disabled for local development:
- ✅ KMS Encryption: Disabled
- ✅ SQS Messaging: Disabled  
- ✅ RDS Database: Using H2 instead

### Security
- **Authentication**: Basic HTTP authentication
- **CSRF**: Disabled for API testing
- **CORS**: Enabled for all origins

## Features Available Locally

### ✅ Working Features
- Account creation and management
- Deposit, withdraw, transfer operations
- Balance inquiries
- Transaction history and filtering
- Top spenders analytics (corrected logic)
- Admin dashboard with statistics
- Account activation/deactivation (Admin only)
- CSV export (Admin only)
- Responsive web interface

### 🚫 Disabled Features (AWS Required)
- Data encryption (KMS)
- Asynchronous message processing (SQS)
- Audit logging to cloud
- Production database (RDS)

## Testing the Application

### Web Interface Testing
1. Open http://localhost:8080
2. Login with `admin` / `admin123`
3. Create a few accounts with different initial deposits
4. Perform various transactions (deposit, withdraw, transfer)
5. Check the analytics section for top spenders
6. View transaction history with filters
7. Test account management features

### API Testing (with curl)
```bash
# Create account
curl -u admin:admin123 -X POST http://localhost:8080/api/banking/accounts \
  -H "Content-Type: application/json" \
  -d '{"timestamp": 1640995200, "initialDeposit": 100000}'

# Get dashboard stats
curl -u admin:admin123 http://localhost:8080/api/banking/dashboard/stats

# Deposit funds
curl -u admin:admin123 -X POST http://localhost:8080/api/banking/accounts/ACC1/deposit \
  -H "Content-Type: application/json" \
  -d '{"timestamp": 1640995200, "accountId": "ACC1", "amount": 50000}'
```

## Troubleshooting

### Common Issues

#### Port 8080 Already in Use
```yaml
# Add to application.yml
server:
  port: 8081
```

#### Java Version Issues
- Ensure Java 17+ is installed
- Check with: `java -version`
- Update JAVA_HOME if needed

#### Maven Not Found
- Install Maven or use the core system test
- Alternative: Use your IDE's built-in Maven

#### H2 Console Not Accessible
- Ensure application is running
- Check URL: http://localhost:8080/h2-console
- Use JDBC URL: `jdbc:h2:mem:banking_db`

### Performance Tips
- **First Run**: May take longer due to dependency downloads
- **Subsequent Runs**: Much faster startup
- **Memory**: Application uses ~200MB RAM
- **CPU**: Minimal CPU usage for local testing

## Development Workflow

### Making Changes
1. **Backend Changes**: Modify Java files, restart application
2. **Frontend Changes**: Modify files in `src/main/resources/static/`, refresh browser
3. **Configuration**: Update `application.yml`, restart application

### Database Changes
- **Schema**: Automatically recreated on restart (H2)
- **Data**: Lost on restart (in-memory database)
- **Persistence**: Switch to file-based H2 for persistence

### Adding Features
1. Update models/entities
2. Add repository methods
3. Implement service logic
4. Create/update REST endpoints
5. Update web interface
6. Add tests

## Next Steps

### Enable AWS Services
1. Set up AWS account and services
2. Update `application.yml` with AWS configuration
3. Set `banking.aws.enabled: true`
4. Configure environment variables

### Production Deployment
1. Switch to PostgreSQL database
2. Enable AWS services
3. Configure proper security
4. Set up monitoring and logging
5. Deploy to cloud platform

### Enhanced Features
1. Add user management
2. Implement JWT authentication
3. Add real-time notifications
4. Create mobile app
5. Add reporting dashboard

---

**Happy Banking! 🏦**