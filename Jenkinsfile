pipeline {
    agent any
    options { skipDefaultCheckout(true) }
    triggers { githubPush() }
    environment {
        HUB   = 'andycapo'
        BACK  = 'andycapo/khalifakhoubaib_2acc1_gestionprojets_back'
        FRONT = 'andycapo/khalifakhoubaib_2acc1_gestionprojets_front'
        NS    = 'gestion-projets'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/khoubaibk3-pixel/DevOps-AppGestionDesProjets.git'
            }
        }
        stage('Build and Test') {
            steps {
                dir('backend') {
                    sh 'chmod +x mvnw'
                    sh './mvnw clean verify'
                }
            }
        }
        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh './mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=gestion-projets -Dsonar.projectName=gestion-projets -Dsonar.host.url=$SONAR_HOST_URL -Dsonar.token=$SONAR_AUTH_TOKEN -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml'
                    }
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 3, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t $BACK:$BUILD_NUMBER -t $BACK:latest ./backend'
                sh 'docker build -t $FRONT:$BUILD_NUMBER -t $FRONT:latest ./frontend'
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'U', passwordVariable: 'P')]) {
                    sh 'echo "$P" | docker login -u "$U" --password-stdin'
                    sh 'docker push $BACK:$BUILD_NUMBER && docker push $BACK:latest'
                    sh 'docker push $FRONT:$BUILD_NUMBER && docker push $FRONT:latest'
                }
            }
        }
        stage('Deploy to Kubernetes') {
            steps {
                sh 'kubectl create namespace $NS --dry-run=client -o yaml | kubectl apply -f -'
                sh 'kubectl apply -n $NS -f k8s/'
                sh 'kubectl set image deployment/backend backend=$BACK:$BUILD_NUMBER -n $NS'
                sh 'kubectl set image deployment/frontend frontend=$FRONT:$BUILD_NUMBER -n $NS'
            }
        }
        stage('Verify Deployment') {
            steps {
                sh 'kubectl rollout status deployment/mysql -n $NS --timeout=180s'
                sh 'kubectl rollout status deployment/backend -n $NS --timeout=240s'
                sh 'kubectl rollout status deployment/frontend -n $NS --timeout=120s'
                sh 'kubectl get pods,svc,pvc -n $NS'
                sh 'kubectl run smoke-$BUILD_NUMBER -n $NS --rm -i --restart=Never --image=curlimages/curl -- curl -sf http://backend:8080/actuator/health'
            }
        }
    }
}
