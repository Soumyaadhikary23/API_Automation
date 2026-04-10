pipeline {
    agent any

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['qa', ‘dev’, 'staging', ‘preprod'], description: 'Select environment')
        choice(name: 'GROUP', choices: ['RegressionTest', 'customerRegression', 'storeFrontRegression'], description: 'Select test group')
        string(name: 'BRANCH', defaultValue: 'master', description: 'Git branch')
    }

    stages {

        stage('Check Setup') {
            steps {
                sh '''
                    java -version
                    mvn -version
                '''
            }
        }

         stage('Build Docker Image') {
            steps {
                sh "docker build -t eatsure-api-qa-automation:${BUILD_NUMBER} ."
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    def command = "mvn clean test"

                    // LINK ENV
                    command += " -Denvironment=${params.ENVIRONMENT}"

                    // LINK GROUP
                    command += " -Dgroups=${params.GROUP}"

                    echo "Running: ${command}"
                    sh command
                }
            }
        }

        stage('Allure Report') {
            steps {
                allure includeProperties: false,
                       jdk: '',
                       results: [[path: 'target/allure-results']]
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/**/*', allowEmptyArchive: true
        }

        success {
            echo "✅ BUILD SUCCESS"
        }

        failure {
            echo "❌ BUILD FAILED"
        }
    }
}