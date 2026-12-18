pipeline {
    agent any
    tools {
        maven 'maven'
    }
    stages {
        stage('Cloner le dépôt') {
            steps {
                checkout scm
            }
        }
        stage('Build and SonarQube Analysis') {
            parallel {
                stage('Car Service') {
                    steps {
                        dir('car') {
                            bat 'mvn clean install -DskipTests'
                            withSonarQubeEnv('SonarQube-Car') {
                                bat "mvn clean verify sonar:sonar -Dsonar.projectKey=car -Dsonar.projectName='car' -DskipTests"
                            }
                        }
                    }
                }
                stage('Client Service') {
                    steps {
                        dir('client') {
                            bat 'mvn clean install -DskipTests'
                            withSonarQubeEnv('SonarQube-Client') {
                                bat "mvn clean verify sonar:sonar -Dsonar.projectKey=client -Dsonar.projectName='client' -DskipTests"
                            }
                        }
                    }
                }
                stage('Gateway Service') {
                    steps {
                        dir('gateway') {
                            bat 'mvn clean install -DskipTests'
                        }
                    }
                }
                stage('Eureka Server') {
                    steps {
                        dir('server_eureka') {
                            bat 'mvn clean install -DskipTests'
                        }
                    }
                }
            }
        }
        stage('Docker Compose') {
            steps {
                dir('deploy') {
                    bat 'docker-compose up -d --build'
                }
            }
        }
    }
}
