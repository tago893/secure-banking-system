# Installing Maven for Banking System

## Quick Maven Installation (Windows)

### Option 1: Using Chocolatey (Recommended)
If you have Chocolatey installed:
```powershell
choco install maven
```

### Option 2: Manual Installation
1. **Download Maven**: Go to https://maven.apache.org/download.cgi
2. **Download**: `apache-maven-3.9.5-bin.zip` (or latest version)
3. **Extract**: Extract to `C:\Program Files\Apache\maven`
4. **Set Environment Variables**:
   - Add `MAVEN_HOME` = `C:\Program Files\Apache\maven`
   - Add to `PATH` = `%MAVEN_HOME%\bin`
5. **Verify**: Open new command prompt and run `mvn --version`

### Option 3: Using Scoop
If you have Scoop installed:
```powershell
scoop install maven
```

## After Maven Installation

### Run the Banking Application
```bash
# Navigate to project directory
cd secure-banking-backend

# Run the application
mvn spring-boot:run
```

### Access the Application
- **Web Interface**: http://localhost:8080
- **Login**: admin / admin123 (or user / password)
- **H2 Database Console**: http://localhost:8080/h2-console

## Alternative: Use Your IDE

### IntelliJ IDEA
1. Open the project folder
2. Wait for Maven import to complete
3. Run `SecureBankingApplication.java`

### Eclipse
1. Import as Maven project
2. Wait for dependencies to download
3. Run as Spring Boot Application

### VS Code
1. Install Java Extension Pack
2. Open project folder
3. Use Command Palette: "Java: Run Spring Boot App"

## Troubleshooting

### Maven Not Found After Installation
- Restart your command prompt/PowerShell
- Check PATH environment variable
- Verify JAVA_HOME is set to Java 17+

### Port 8080 Already in Use
Add to `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

### Java Version Issues
- Ensure Java 17+ is installed
- Set JAVA_HOME environment variable
- Check with: `java -version`

---

**Once Maven is installed, run: `mvn spring-boot:run`**