# Description
Simple home server software built for my Raspberry Pi.
There are currently two functionalities:
- Button presser (intended as daily life event logger)
- Stock availability tracker

# Prerequisites
- Java 25
- Maven 3.9
- PostgreSQL 18.3
- Spring Boot 4
- Liquibase 5
- Docker 

# Building & Deployment
From the root folder, run the following command to run the server:

    docker compose up -d

A container will be created for both the database (home-db) and the application (home-app).

# Project Structure
The code for each functionality is contained within its own package:
- Button presser: com.nicolas_abroad.HomeServer.buttonPress
- Stock availability tracker: com.nicolas_abroad.HomeServer.stock

# Configuration
The username and password to connect to the database can be configured in the following files:
- docker/docker-compose.yml
- src/main/resources/application.properties

# License
GNU General Public License v3.0	(GPL-3.0)

# Contact & Support
Feel free to open an issue if you find anything ;)
