def call(String testGoals = 'test') {
    echo "Running application tests using Maven: ${testGoals}"
    sh "mvn ${testGoals}"
}
