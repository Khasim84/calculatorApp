# Java Calculator – End-to-End DevOps CI/CD Project

An end-to-end DevOps project that demonstrates how to build, test, containerize, and deploy a Java web application using Jenkins, Docker, Docker Hub, and AWS EC2.

The application is deployed on AWS EC2 and can be accessed through a web browser.

## 🚀 Live Application

**Application URL:** http://51.21.198.102

## 📌 Project Overview

This project demonstrates an automated CI/CD pipeline for a Java-based calculator application.

Whenever code changes are pushed to GitHub, Jenkins retrieves the latest source code, compiles the application, runs automated tests, builds a Docker image, pushes the image to Docker Hub, and deploys the updated application to an AWS EC2 instance.

The application uses Java's built-in HTTP server to provide a web interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Git & GitHub | Source code management |
| Jenkins | CI/CD automation |
| Docker | Application containerization |
| Docker Hub | Docker image storage |
| AWS EC2 | Cloud hosting and deployment |
| Linux (Amazon Linux 2023) | EC2 operating system |

## 🏗️ Architecture

```text
        Developer
            |
            | Push Code
            v
       GitHub Repository
            |
            | SCM Trigger
            v
          Jenkins
            |
            v
      Compile Java Code
            |
            v
       Run Automated Tests
            |
            v
      Build Docker Image
            |
            v
        Docker Hub
            |
            | Pull Latest Image
            v
         AWS EC2
            |
            v
      Docker Container
            |
            v
      Java Web Application
            |
            v
        Web Browser
```

## ⚙️ CI/CD Pipeline Workflow

The Jenkins pipeline automates the following stages:

**1. Source Code Management**
- Application source code is maintained in GitHub.
- Jenkins retrieves the latest code from the repository.

**2. Compile**
- Compiles Java source files using `javac`.
- Checks for compilation errors.

**3. Test**
- Executes automated tests using `CalculatorTest.java`.
- Verifies arithmetic operations and division-by-zero handling.

**4. Build Docker Image**
- Creates a Docker image containing the Java application.
- Uses Java 21 through the Eclipse Temurin base image.

**5. Push to Docker Hub**
- Authenticates with Docker Hub using Jenkins credentials.
- Pushes the latest application image to Docker Hub.

**6. Test EC2 Connection**
- Jenkins connects to the AWS EC2 instance using SSH credentials.

**7. Deploy to AWS EC2**
- Pulls the latest Docker image from Docker Hub.
- Removes the previous application container if present.
- Starts the updated container on EC2.

## 🐳 Docker Configuration

The application is containerized using a Dockerfile.

```dockerfile
FROM eclipse-temurin:21

WORKDIR /app

COPY calculatorApp.java .
COPY CalculatorTest.java .
COPY CalculatorWebApp.java .

RUN javac calculatorApp.java CalculatorTest.java CalculatorWebApp.java

RUN java CalculatorTest

EXPOSE 8081

CMD ["java", "CalculatorWebApp"]
```

### Run the application locally using Docker

Build the Docker image:

```bash
docker build -t calculator-web .
```

Run the container:

```bash
docker run -d --name calculator-web -p 8081:8081 calculator-web
```

Open the application:

```text
http://localhost:8081
```

## ☁️ AWS EC2 Deployment

The application is hosted on an AWS EC2 instance running Amazon Linux 2023.

Deployment configuration:

- Docker installed on EC2.
- Jenkins connects to EC2 through SSH.
- Docker pulls the application image from Docker Hub.
- Container runs with automatic restart enabled.
- Port 80 on EC2 maps to port 8081 inside the container.

Public access is provided through the EC2 public IPv4 address.

## 🧪 Testing

Automated tests cover:

- Addition
- Subtraction
- Multiplication
- Division
- Division by zero

Tests are executed during the Jenkins pipeline and also during Docker image creation.

## 📸 Project Screenshots

### 1. Jenkins CI/CD Pipeline

![Jenkins Pipeline](screenshots/jenkins-pipeline.png)

### 2. Jenkins Console Output

![Jenkins Console Output](screenshots/jenkins-console.png)

### 3. Jenkins Pipeline Configuration

![Jenkins Configuration](screenshots/jenkins-configuration.png)

### 4. AWS EC2 Running Instance

![AWS EC2 Instance](screenshots/aws-ec2.png)

### 5. Live Java Calculator Application

![Live Calculator Application](screenshots/live-application.png)

### 6. Docker Desktop – Running Containers

![Docker Containers](screenshots/docker-containers.png)

### 7. Docker Hub – Published Image

![Docker Hub Repository](screenshots/docker-hub.png)

## 📂 Project Structure

```text
calculatorApp/
│
├── calculatorApp.java
├── CalculatorTest.java
├── CalculatorWebApp.java
├── Dockerfile
├── Jenkinsfile
├── README.md
│
└── screenshots/
    ├── jenkins-pipeline.png
    ├── jenkins-console.png
    ├── jenkins-configuration.png
    ├── aws-ec2.png
    ├── live-application.png
    ├── docker-containers.png
    └── docker-hub.png
```

## 🎯 Key Learning Outcomes

Through this project, I gained practical experience with:

- Building a CI/CD pipeline using Jenkins.
- Managing source code with Git and GitHub.
- Automating Java compilation and testing.
- Creating and managing Docker images and containers.
- Publishing Docker images to Docker Hub.
- Connecting Jenkins to a remote AWS EC2 instance using SSH.
- Automating application deployment on a cloud server.
- Hosting and accessing a web application over the internet.

## 🔮 Future Improvements

- Configure a custom domain name.
- Enable HTTPS using SSL/TLS.
- Improve application security.
- Add monitoring and logging.
- Implement better automated testing.

## 👨‍💻 Author

**Shaik Khasim**

B.Tech – Computer Science and Engineering

GitHub: [Khasim84](https://github.com/Khasim84)

---

*This project was developed as a hands-on learning project to understand and implement an end-to-end DevOps CI/CD workflow.*
