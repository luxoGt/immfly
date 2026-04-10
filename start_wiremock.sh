#!/bin/bash

cd payment/resources
IMAGE_NAME="wiremock"

echo "Building wiremock Docker image..."
docker build -t $IMAGE_NAME .

if [ $? -ne 0 ]; then
    echo "Docker image build failed."
    exit 1
fi

CONTAINER_NAME="wiremock"
PORT_MAPPING="8081:8080"

if [ $(docker ps -a -f name=$CONTAINER_NAME | grep -w $CONTAINER_NAME | wc -l) -gt 0 ]; then
    echo "A container with the name $CONTAINER_NAME already exists. Stopping and removing it..."
    docker stop $CONTAINER_NAME
    docker rm $CONTAINER_NAME
fi

echo "Running wiremock..."
docker run  -p $PORT_MAPPING --name $CONTAINER_NAME $IMAGE_NAME
