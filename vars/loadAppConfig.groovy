import groovy.json.JsonSlurper

def call() {

    def configJson = libraryResource('com/devops/app-config.json')

    def config = new JsonSlurper().parseText(configJson)

    echo "Application Name: ${config.appName}"
    echo "Application Version: ${config.appVersion}"
    echo "Environment: ${config.environment}"
    echo "Java Version: ${config.javaVersion}"
    echo "Maven Version: ${config.mavenVersion}"
}
