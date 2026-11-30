pipeline {
    agent any

    environment {
        IMAGE_NAME     = 'order-service-sit'
        CONTAINER_NAME = 'order-service-sit'
        APP_PORT       = '8083'
        API_URL        = 'http://localhost:8083/api/orders/hit/order'
    }

    stages {

        stage('1. Checkout') {
            steps {
                checkout scm

                script {
                    env.CURRENT_BRANCH = sh(
                        script: 'git rev-parse --abbrev-ref HEAD',
                        returnStdout: true
                    ).trim()

                    echo "Current Git Branch: ${env.CURRENT_BRANCH}"
                }
            }
        }

        stage('2. Build Application') {
            steps {
                echo 'Building OrderService application...'
                sh 'mvn -B clean package -DskipTests'
            }
        }

        stage('3. Run JUnit Tests') {
            steps {
                echo 'Executing JUnit test cases...'
                sh 'mvn -B test'
            }
        }

        stage('4. Build Docker Image') {
            when {
                expression {
                    env.CURRENT_BRANCH == 'Master'
                }
            }

            steps {
                echo 'Building OrderService Docker image...'

                sh '''
                    docker build \
                    -t ${IMAGE_NAME}:${BUILD_NUMBER} \
                    -t ${IMAGE_NAME}:latest .
                '''
            }
        }

        stage('5. Deploy to SIT') {
            when {
                expression {
                    env.CURRENT_BRANCH == 'Master'
                }
            }

            steps {
                echo 'Deploying OrderService on Jenkins EC2...'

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
                expression {
                    env.CURRENT_BRANCH == 'Master'
                }
            }

            steps {
                echo 'Validating OrderService API...'

                sh '''
                    for i in $(seq 1 30)
                    do
                        if response=$(curl -fsS --max-time 5 "$API_URL")
                        then
                            echo "API Response: $response"

                            if [ "$response" = "Hitting this order controller" ]
                            then
                                echo "OrderService deployment successful!"
                                exit 0
                            fi
                        fi

                        echo "Waiting for OrderService..."
                        sleep 5
                    done

                    echo "API validation failed!"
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
            echo 'ORDER SERVICE PIPELINE FAILED!'
        }
    }
}
