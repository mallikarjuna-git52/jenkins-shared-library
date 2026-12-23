import com.devops.BuildHelper

def call(String mavenGoals = 'clean compile') {

    def helper = new BuildHelper()

    echo "Application Name: ${helper.getAppName()}"
    echo "Application Version: ${helper.getAppVersion()}"

    echo "Building Java application using Maven: ${mavenGoals}"

    sh "mvn ${mavenGoals}"
}
