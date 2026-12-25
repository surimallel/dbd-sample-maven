pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                mvn clean
            }
        }
        stage('Test') {
            steps {
                mvn test
            }
        }
        stage('compile') {
            steps {
                mvn compile
            }
        }
        stage('Deploy') {
            steps {
                sh 'echo Deploying...'
            }
        }
    }
}