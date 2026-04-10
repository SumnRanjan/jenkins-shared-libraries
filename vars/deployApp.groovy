def call() {
    echo "Deploying the application"
    sh '''
        docker-compose down --remove-orphans || true
        docker rm -f django_cont nginx_cont db_cont || true
        docker-compose up -d --build
    '''
}
