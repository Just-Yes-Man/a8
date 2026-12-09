pipeline {
    agent any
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
