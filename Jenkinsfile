node {
    try {
        stage('Build') {
            checkout scm
            sh 'mvn -B -ntp -DskipTests clean package'
        }

        stage('Test') {
            try {
                sh 'mvn -B -ntp verify'
            } finally {
                junit testResults: 'target/surefire-reports/TEST-*.xml',
                        allowEmptyResults: true
            }
        }

        stage('Deliver') {
            sh 'java -jar target/psp-regression-1.0.0.jar datos/tabla-1.txt'
            sh 'java -jar target/psp-regression-1.0.0.jar datos/tabla-3.txt'
            // La entrega de este proyecto es el JAR ejecutable generado en Build.
            archiveArtifacts artifacts: 'target/psp-regression-1.0.0.jar',
                    allowEmptyArchive: false,
                    fingerprint: true
        }
    } finally {
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar',
                allowEmptyArchive: true,
                fingerprint: true
    }
}
