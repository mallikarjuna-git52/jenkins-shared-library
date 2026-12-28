def call(String environment) {

    def allowedEnvironments = ['DEV', 'QA', 'PROD']

    if (!allowedEnvironments.contains(environment)) {
        error "Invalid deployment environment: ${environment}"
    }

    echo "Deploying application to ${environment}"

    def deployDirectory = "/home/user/apps/maven-practice"

    sh """
        set -e

        mkdir -p ${deployDirectory}

        cp target/maven-practice-1.0-SNAPSHOT.jar ${deployDirectory}/

        echo "Application deployed successfully!"

        ls -lh ${deployDirectory}/
    """
}
