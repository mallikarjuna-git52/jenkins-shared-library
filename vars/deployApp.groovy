def call(String environment) {

    def allowedEnvironments = ['DEV', 'QA', 'PROD']

    if (!allowedEnvironments.contains(environment)) {
        error "Invalid deployment environment: ${environment}"
    }

    echo "Deploying application to ${environment}"

    sh 'echo "Deployment completed successfully!"'
}
