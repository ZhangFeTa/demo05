.PHONY: up down test clean build

up:
	docker-compose up -d
	mvn clean install -DskipTests

down:
	docker-compose down

test:
	mvn test

build:
	mvn clean package -DskipTests

clean:
	mvn clean
	docker-compose down -v
