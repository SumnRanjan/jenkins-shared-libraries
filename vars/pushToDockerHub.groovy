def call(String imageName, String credentialsId) {
    withCredentials([usernamePassword(
        credentialsId: credentialsId,
        usernameVariable: 'DOCKERHUB_USER',
        passwordVariable: 'DOCKERHUB_PASS'
    )]) {
        echo "Pushing image to DockerHub"
        sh 'echo $DOCKERHUB_PASS | docker login -u $DOCKERHUB_USER --password-stdin'
        sh "docker tag ${imageName}:latest \$DOCKERHUB_USER/${imageName}:latest"
        sh "docker push \$DOCKERHUB_USER/${imageName}:latest"
    }
}
