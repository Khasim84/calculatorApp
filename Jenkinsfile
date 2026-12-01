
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

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker tag calculator:latest $DOCKER_USER/calculator:latest
                        docker push $DOCKER_USER/calculator:latest
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Compilation, tests, image build and Docker Hub push completed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}
