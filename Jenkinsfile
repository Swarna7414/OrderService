pipeline {
    agent any

    environment {
        IMAGE_NAME = 'order-service-sit'
        CONTAINER_NAME = 'order-service-sit'
        APP_PORT = '8083'
        API_URL = 'http://localhost:8083/api/orders/hit/order'
    }

    stages {

        stage('1. Checkout') {
            steps {
                checkout scm
                echo 'Source code checked out successfully'
            }
        }

        stage('2. Build Application') {
            steps {
                sh 'mvn -B clean package -DskipTests'
            }
        }

        stage('3. Run JUnit Tests') {
            steps {
                sh 'mvn -B test'
            }
        }

        stage('4. Build Docker Image') {
            when {
                branch 'Master'
            }
            steps {
                sh '''
                    docker build \
                    -t ${IMAGE_NAME}:${BUILD_NUMBER} \
                    -t ${IMAGE_NAME}:latest .
                '''
            }
        }

        stage('5. Deploy to SIT') {
            when {
                branch 'Master'
            }
            steps {
                sh '''
                    docker rm -f ${CONTAINER_NAME} || true

                    docker run -d \
                    --name ${CONTAINER_NAME} \
                    --restart unless-stopped \
                    -p ${APP_PORT}:8083 \
                    ${IMAGE_NAME}:${BUILD_NUMBER}

                    docker ps
                '''
            }
        }

        stage('6. Validate Application') {
            when {
                branch 'Master'
            }
            steps {
                sh '''
                    for i in $(seq 1 30)
                    do
                        if response=$(curl -fsS "$API_URL")
                        then
                            echo "API Response: $response"
                            if [ "$response" = "Hitting this order controller" ]
                            then
                                echo "Order Service deployed successfully!"
                                exit 0
                            fi
                        fi

                        echo "Waiting for application..."
                        sleep 5
                    done

                    docker logs ${CONTAINER_NAME}
                    exit 1
                '''
            }
        }
    }

    post {
        always {
            junit testResults: '**/target/surefire-reports/*.xml',
                  allowEmptyResults: true
        }

        success {
            echo 'ORDER SERVICE PIPELINE COMPLETED SUCCESSFULLY!'
        }

        failure {
            echo 'PIPELINE FAILED. Check Jenkins console output.'
        }
    }
}
