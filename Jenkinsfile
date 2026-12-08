pipeline {
    agent any
    tools { jdk 'Java 21'; maven 'Maven 3' }
    stages {
        stage('Build and test') {
            steps { sh 'mvn --batch-mode clean verify' }
        }
    }
    post {
        always {
            junit 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/psp-regression-1.0.0.jar', fingerprint: true, allowEmptyArchive: true
        }
    }
}
