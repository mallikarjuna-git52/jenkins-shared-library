def call(String mavenGoals = 'clean compile') {
    echo "Building Java application using Maven: ${mavenGoals}"
    sh "mvn ${mavenGoals}"
}
