pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    environment {
        AWS_REGION = 'ap-southeast-2'
        ECR_REPO_NAME = 'netflix-demo-repo'
        IMAGE_TAG = "${BUILD_NUMBER}"
    }

    stages {
        stage('1. Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('2. Maven Build & Test') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Server') {
            sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=netflix-demo'
                }
            }
        }

        stage('4. OWASP Dependency Check') {
            steps {
                dependencyCheck additionalArguments: '--scan ./ --format XML', odcInstallation: 'OWASP-Check'
                dependencyCheckPublisher pattern: '**/dependency-check-report.xml'
            }
        }

        stage('5. Trivy File System Scan') {
            steps {
                sh 'trivy fs --severity HIGH,CRITICAL . > trivy-fs-report.txt'
            }
        }

        stage('6. Build Docker Image & Trivy Image Scan') {
            steps {
                script {
                    AWS_ACCOUNT_ID = sh(script: "aws sts get-caller-identity --query Account --output text", returnStdout: true).trim()
                    ECR_URI = "${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com/${ECR_REPO_NAME}"
                    sh "docker build -t ${ECR_URI}:${IMAGE_TAG} ."
                    sh "trivy image --severity HIGH,CRITICAL ${ECR_URI}:${IMAGE_TAG} > trivy-image-report.txt"
                }
            }
        }

        stage('7. Push Image to Amazon ECR (Sydney)') {
            steps {
                script {
                    AWS_ACCOUNT_ID = sh(script: "aws sts get-caller-identity --query Account --output text", returnStdout: true).trim()
                    ECR_URI = "${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com/${ECR_REPO_NAME}"
                    sh "aws ecr get-login-password --region ${AWS_REGION} | docker login --username AWS --password-stdin ${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com"
                    sh "docker push ${ECR_URI}:${IMAGE_TAG}"
                }
            }
        }
    }
}