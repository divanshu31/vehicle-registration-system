# Vehicle Registration System 🚗

A prototype Vehicle Registration System developed as part of the **DevOps course (MACSE639)** at VIT, Winter Semester 2025-2026.

## 👤 Author

- **Name:** Divanshu Manchanda
- **Reg. No.:** 25MCS0009
- **Course:** MACSE639 — DevOps
- **Faculty:** Prof. Sudhakar P E

## 📋 Project Overview

This system implements a Vehicle Registration workflow based on the class diagram provided in the assignment. It includes:

- **User Authentication** (Login/SignUp)
- **Vehicle Registration** with permit issuance
- **Vehicle Licensing** with examination-based eligibility
- **Finance Management** for fund pooling and allocation

## 🛠 Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Application development |
| Maven 3.9 | Build automation & dependency management |
| JUnit 5 | Unit testing |
| Docker | Containerization |
| Jenkins | CI/CD pipeline |
| Prometheus + Grafana | Monitoring |
| Git + GitHub | Version control |

## 📁 Project Structure

```
vehicle-registration-system/
├── pom.xml                    # Maven build configuration
├── Dockerfile                 # Multi-stage Docker build
├── docker-compose.yml         # Container orchestration
├── Jenkinsfile                # CI/CD pipeline
├── src/
│   ├── main/java/com/vrs/
│   │   ├── model/             # Domain model classes
│   │   │   ├── LoginSignUp.java
│   │   │   ├── VehicleRegistration.java
│   │   │   ├── VehicleLicensing.java
│   │   │   ├── Finance.java
│   │   │   ├── Examination.java
│   │   │   └── VehiclePermit.java
│   │   ├── service/           # Service layer
│   │   │   ├── AuthService.java
│   │   │   ├── RegistrationService.java
│   │   │   ├── LicensingService.java
│   │   │   └── FinanceService.java
│   │   └── Main.java          # Entry point
│   └── test/java/com/vrs/     # Unit tests
│       ├── LoginSignUpTest.java
│       ├── VehicleRegistrationTest.java
│       ├── VehicleLicensingTest.java
│       ├── FinanceTest.java
│       └── ExaminationTest.java
└── monitoring/
    └── prometheus.yml
```

## 🚀 Quick Start

### Build & Run
```bash
# Compile
mvn clean compile

# Run tests
mvn test

# Package into JAR
mvn clean package

# Run the application
java -jar target/vehicle-registration-system-2.0.0.jar
```

### Docker
```bash
# Build Docker image
docker build -t vehicle-registration-system:2.0.0 .

# Run with Docker Compose (includes monitoring)
docker-compose up -d
```

## 🌿 Branching Strategy (GitFlow)

```
main         → Production-ready code
develop      → Integration branch
feature/*    → Individual feature branches
```

### Version Tags
- `v1.0.0` — Initial prototype
- `v1.1.0` — Service layer + tests
- `v1.2.0` — Maven + Jenkins automation
- `v2.0.0` — Dockerized release

## 📊 CI/CD Pipeline (Jenkins)

The pipeline stages are:
1. **Checkout** — Pull code from Git
2. **Compile** — `mvn clean compile`
3. **Test** — `mvn test` with JUnit report publishing
4. **Package** — `mvn package` (build JAR)
5. **Docker Build** — Build container image
6. **Docker Push** — Push to container registry
7. **Deploy** — `docker-compose up -d`

## 📄 License

This project is developed for academic purposes as part of MACSE639 DevOps course at VIT.
