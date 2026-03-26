// ═══════════════════════════════════════════════════════════
// Jenkinsfile — Declarative Pipeline
// Vehicle Registration System — CI/CD Pipeline
// DevOps Project MACSE639
// Author: Divanshu Manchanda (25MCS0009)
// ═══════════════════════════════════════════════════════════

pipeline {
    agent any

    tools {
        maven 'Maven-3.9'    // Configure this in Jenkins Global Tool Configuration
        jdk 'JDK-17'         // Configure this in Jenkins Global Tool Configuration
    }

    environment {
        APP_NAME = 'vehicle-registration-system'
        APP_VERSION = '2.0.0'
        DOCKER_IMAGE = "vrs/${APP_NAME}:${APP_VERSION}"
    }

    stages {
        // ── Stage 1: Checkout Source Code ──
        stage('Checkout') {
            steps {
                echo '═══ Stage 1: Checking out source code from Git ═══'
                checkout scm
            }
        }

        // ── Stage 2: Compile ──
        stage('Compile') {
            steps {
                echo '═══ Stage 2: Compiling Java source code ═══'
                bat 'mvn clean compile'
            }
        }

        // ── Stage 3: Run Unit Tests ──
        stage('Test') {
            steps {
                echo '═══ Stage 3: Running JUnit test cases ═══'
                bat 'mvn test'
            }
            post {
                always {
                    // Publish test results
                    junit '**/target/surefire-reports/*.xml'
                }
                success {
                    echo 'All tests passed successfully!'
                }
                failure {
                    echo 'Some tests failed. Check the report.'
                }
            }
        }

        // ── Stage 4: Package (Build JAR) ──
        stage('Package') {
            steps {
                echo '═══ Stage 4: Packaging application into JAR ═══'
                bat 'mvn package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        // ── Stage 5: Build Docker Image ──
        stage('Docker Build') {
            steps {
                echo '═══ Stage 5: Building Docker image ═══'
                bat "docker build -t ${DOCKER_IMAGE} ."
            }
        }

        // ── Stage 6: Push Docker Image ──
        stage('Docker Push') {
            steps {
                echo '═══ Stage 6: Pushing Docker image to registry ═══'
                // Uncomment and configure for your registry:
                // withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                //     usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                //     bat "docker login -u ${DOCKER_USER} -p ${DOCKER_PASS}"
                //     bat "docker push ${DOCKER_IMAGE}"
                // }
                echo 'Docker push stage - configure registry credentials in Jenkins.'
            }
        }

        // ── Stage 7: Deploy ──
        stage('Deploy') {
            steps {
                echo '═══ Stage 7: Deploying application ═══'
                bat 'docker-compose up -d'
            }
        }
    }

    post {
        always {
            echo '═══ Pipeline execution completed ═══'
            cleanWs()
        }
        success {
            echo '✓ Pipeline succeeded! Application deployed successfully.'
        }
        failure {
            echo '✗ Pipeline failed! Check the logs for details.'
        }
    }
}
