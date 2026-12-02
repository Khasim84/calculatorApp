
pipeline {
    agent any

    stages {

        stage('Compile') {
            steps {
                echo 'Compiling Java application...'
                sh 'javac calculatorApp.java CalculatorTest.java CalculatorWebApp.java'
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
                echo 'Building web calculator image...'
                sh 'docker build -t calculator-web:latest .'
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

                        docker tag calculator-web:latest $DOCKER_USER/calculator-web:latest

                        docker push $DOCKER_USER/calculator-web:latest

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

        stage('Deploy Web Application to EC2') {
            steps {
                sshagent(credentials: ['ec2-ssh-key']) {
                    sh '''
                        ssh -o StrictHostKeyChecking=no ec2-user@51.21.198.102 '
                            sudo docker pull khasim0101/calculator-web:latest &&
                            (sudo docker rm -f calculator-web || true) &&
                            sudo docker run -d --restart unless-stopped \
                            --name calculator-web \
                            -p 80:8081 \
                            khasim0101/calculator-web:latest
                        '
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Web calculator built, tested, pushed and deployed!'
        }

        failure {
            echo 'Pipeline failed. Check the stage logs.'
        }
    }
}
