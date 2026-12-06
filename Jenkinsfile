
pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    environment {
        MAVEN_OPTS = '-Xmx1024m'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Java') {
            steps {
                sh '''
                    echo "Checking Java version..."
                    java -version
                    echo "Checking Git version..."
                    git --version
                '''
            }
        }

        stage('Build and Test') {
            steps {
                dir('backend') {
                    sh '''
                        chmod +x mvnw
                        ./mvnw clean verify
                    '''
                }
            }

            post {
                always {
                    junit testResults: 'backend/target/surefire-reports/*.xml',
                          allowEmptyResults: true
                }
            }
        }

        stage('Archive Application') {
            steps {
                archiveArtifacts artifacts: 'backend/target/*.jar',
                                 fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Food and Beverage Marketplace pipeline completed successfully.'
        }

        failure {
            echo 'Pipeline failed. Review the stage logs for details.'
        }
    }
}
