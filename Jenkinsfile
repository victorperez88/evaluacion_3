pipeline {
    agent any

    options {
        timestamps()
        ansiColor('xterm')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B -DskipTests package'
            }
            post {
                success { echo '✅ Build OK' }
                failure { error('❌ Build Failed') }
            }
        }

        stage('Unit Tests') {
            steps {
                sh 'mvn -B -DskipITs test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Integration Tests') {
            steps {
                sh 'mvn -B verify'
            }
            post {
                always {
                    junit 'target/failsafe-reports/*.xml'
                }
            }
        }

        stage('Generate HTML Reports') {
            steps {
                sh 'mvn site'
            }
            post {
                always {
                    publishHTML([
                        allowMissing: true,
                        keepAll: true,
                        reportDir: 'target/site',
                        reportFiles: 'index.html',
                        reportName: 'Maven HTML Reports'
                    ])
                }
            }
        }
    }

    post {
        success {
            echo '🎉 CI EXITOSO!'
        }
        failure {
            echo '💥 CI FALLIDO!'
        }
    }
}