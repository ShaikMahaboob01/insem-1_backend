pipeline {
    agent any

    environment {
        MAVEN_HOME = tool name: 'Maven3', type: 'maven'
        DOCKER_IMAGE = "hospitalmanagement/backend:latest"
        REGISTRY = "yourdockerregistry" // Change this accordingly
        REGISTRY_CREDENTIALS_ID = "docker-registry-credentials" // Jenkins credentials id for Docker registry
    }

    stages {
        stage('Checkout SCM') {
            steps {
                checkout scm
            }
        }

        stage('Build with Maven') {
            steps {
                withEnv(["PATH+MAVEN=${env.MAVEN_HOME}/bin"]) {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Docker Build & Push') {
            steps {
                script {
                    docker.withRegistry("https://${env.REGISTRY}", env.REGISTRY_CREDENTIALS_ID) {
                        def backendImage = docker.build(env.DOCKER_IMAGE, './hospital-management-backend')
                        backendImage.push()
                    }
                }
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploy stage - implement deployment commands here (e.g., SSH to server and deploy container)'
            }
        }
    }

    post {
        failure {
            echo 'Build failed!'
        }
    }
}
