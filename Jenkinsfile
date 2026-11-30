
pipeline {
    agent any

    environment {
        IMAGE_NAME     = 'order-service-sit'
        CONTAINER_NAME = 'order-service-sit'
        APP_PORT       = '8083'
        API_URL        = 'http://localhost:8083/api/orders/hit/order'
        DEPLOY_TO_SIT  = 'false'
    }

    stages {

        stage('1. Checkout') {
            steps {
                checkout scm

                script {
                    echo '========== GIT BRANCH INFORMATION =========='
                    echo "GIT_BRANCH  : ${env.GIT_BRANCH}"
                    echo "BRANCH_NAME : ${env.BRANCH_NAME}"

                    // Git plugin normally supplies GIT_BRANCH.
                    def detectedBranch = env.GIT_BRANCH ?: env.BRANCH_NAME

                    // Fallback: inspect remote branches containing HEAD.
                    if (!detectedBranch) {
                        detectedBranch = sh(
                            script: '''
                                git branch -r --contains HEAD |
                                sed 's/^[* ]*//' |
                                grep -E '^origin/(Master|master)$' |
                                head -n 1 || true
                            ''',
                            returnStdout: true
                        ).trim()
                    }

                    if (!detectedBranch) {
                        error('Unable to detect Git branch. Check Jenkins SCM configuration.')
                    }

                    // Remove Git remote prefixes.
                    detectedBranch = detectedBranch
                        .replaceFirst('^refs/remotes/origin/', '')
                        .replaceFirst('^refs/heads/', '')
                        .replaceFirst('^origin/', '')
                        .trim()

                    env.DETECTED_BRANCH = detectedBranch

                    echo "DETECTED BRANCH : ${env.DETECTED_BRANCH}"

                    // Master and master are both accepted.
                    if (detectedBranch.equalsIgnoreCase('master')) {
                        env.DEPLOY_TO_SIT = 'true'
                        echo 'MASTER BRANCH DETECTED!'
                        echo 'SIT DEPLOYMENT IS ENABLED.'
                    } else {
                        env.DEPLOY_TO_SIT = 'false'
                        echo "Current branch is ${detectedBranch}."
                        echo 'SIT DEPLOYMENT IS DISABLED.'
                    }

                    echo '============================================'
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
                echo 'Running JUnit test cases...'
                sh 'mvn -B test'
            }
        }

        stage('4. Build Docker Image') {
            when {
                expression {
                    env.DEPLOY_TO_SIT == 'true'
                }
            }

            steps {
                echo "Building Docker image for ${env.DETECTED_BRANCH}..."

                sh '''
                    docker build \
                    -t ${IMAGE_NAME}:${BUILD_NUMBER} \
                    -t ${IMAGE_NAME}:latest .
                '''

                echo 'Docker image created successfully!'
            }
        }

        stage('5. Deploy to SIT') {
            when {
                expression {
                    env.DEPLOY_TO_SIT == 'true'
                }
            }

            steps {
                echo "Deploying OrderService from ${env.DETECTED_BRANCH}..."

                sh '''
                    docker rm -f ${CONTAINER_NAME} || true

                    docker run -d \
                    --name ${CONTAINER_NAME} \
                    --restart unless-stopped \
                    -p ${APP_PORT}:8083 \
                    ${IMAGE_NAME}:${BUILD_NUMBER}

                    docker ps
                '''

                echo 'OrderService container started!'
            }
        }

        stage('6. Validate Application') {
            when {
                expression {
                    env.DEPLOY_TO_SIT == 'true'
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
                                echo 'OrderService API validation successful!'
                                exit 0
                            fi
                        fi

                        echo "Waiting for application... Attempt $i"
                        sleep 5
                    done

                    echo 'API validation failed!'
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