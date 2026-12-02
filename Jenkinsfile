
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

        stage('Deploy and Run on EC2') {
            steps {
                sshagent(credentials: ['ec2-ssh-key']) {
                    sh '''
                        ssh -o StrictHostKeyChecking=no ec2-user@51.21.198.102 \
                        "sudo docker pull khasim0101/calculator:latest && printf '1\\n2\\n3\\n4\\n5\\n+\\n' | sudo docker run -i --rm khasim0101/calculator:latest"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Compilation, tests, Docker build, Docker Hub push and EC2 deployment and execution completed!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}
