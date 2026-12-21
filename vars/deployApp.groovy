def call(String environment) {
    echo "Deploying application to ${environment}"
    sh 'echo "Deployment completed successfully!"'
}
