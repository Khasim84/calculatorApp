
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

        stage('Test EC2 Connection') {
            steps {
                sshagent(credentials: ['ec2-ssh-key']) {
                    sh '''
                        ssh -o StrictHostKeyChecking=no ec2-user@51.21.198.102 "hostname"
                    '''
                }
            }
        }

        stage('Deploy Image to EC2') {
            steps {
                sshagent(credentials: ['ec2-ssh-key']) {
                    sh '''
                        ssh -o StrictHostKeyChecking=no ec2-user@51.21.198.102 \
                        "sudo docker pull khasim0101/calculator:latest"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Compilation, tests, Docker build, Docker Hub push, EC2 connection and image deployment completed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}
