#!/bin/bash
mvn clean package -DskipTests
docker rm -f banking-lab02 2>/dev/null
docker build -t banking-web-app:lab02 -f Containerfile .
docker run -d --name banking-lab02 -p 127.0.0.1:9080:9080 banking-web-app:lab02
until curl -fs -o /dev/null http://localhost:9080/; do sleep 2; done; echo "ready"
