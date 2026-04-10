def call(String imageName) {
    echo "Building Docker image: ${imageName}"
    sh 'whoami'
    sh 'pwd'
    sh 'ls -la'
    sh "docker build -t ${imageName}:latest ."
}
