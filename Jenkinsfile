
pipeline {
    agent any

    stages {

        stage('Compile') {
            steps {
                echo 'Compiling Java files...'
                sh 'javac calculatorApp.java CalculatorTest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Running automated tests...'
                sh 'java CalculatorTest'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Building calculator Docker image...'
                sh 'docker build -t calculator .'
            }
        }
    }

    post {
        success {
            echo 'Compilation, tests and Docker image build completed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}
