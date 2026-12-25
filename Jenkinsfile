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
                sh 'echo "Building the project..."'
                sh 'echo "Running build commands..."'
                sh 'echo "Build completed successfully!"'
                // Add your build commands here
            }
        }
        stage('Test') {
            steps {
                sh 'echo "Running tests..."'
                sh 'echo "Tests completed successfully!"'
                // Add your test commands here
            }
        }
    }
}