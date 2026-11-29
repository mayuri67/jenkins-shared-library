def call(String imageName, String imageTag) {

    echo "Starting Docker Build"

    sh """
        docker build -t ${imageName}:${imageTag} .
    """

    echo "Docker image created successfully"
}