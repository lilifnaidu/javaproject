pipeline {
    agent any

    tools {
        // Make sure "Maven" (or your configured Maven tool name) exists in Jenkins:
        // Manage Jenkins -> Tools -> Maven installations
        // If Maven is already on the agent PATH, you can remove this tools block.
        maven 'Maven'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn clean compile'
                    } else {
                        bat 'mvn clean compile'
                    }
                }
            }
        }

        stage('Test') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn test'
                    } else {
                        bat 'mvn test'
                    }
                }
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn package -DskipTests'
                    } else {
                        bat 'mvn package -DskipTests'
                    }
                }
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Run') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -jar target/jenkins-java-demo-1.0.0-SNAPSHOT.jar'
                    } else {
                        bat 'java -jar target/jenkins-java-demo-1.0.0-SNAPSHOT.jar'
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the console output and test reports.'
        }
    }
}
