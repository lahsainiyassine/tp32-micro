# TP 32 : Pipeline CI/CD Microservices (Jenkins + GitHub + SonarQube + Docker Compose + Ngrok)

## Composants
- `server_eureka/` (port `8761`), `client/` (port `8081`), `car/` (port `8082`), `gateway/` (port `8888`)
- `sonarqube-compose.yml` : SonarQube (`http://localhost:9999`) + PostgreSQL (`car` et `client`)
- `deploy/docker-compose.yml` : orchestration des microservices
- `Jenkinsfile` : Clone → Build & Analyse SonarQube en parallèle (`SonarQube-Car`, `SonarQube-Client`) → `docker-compose up -d --build`
- Ngrok (`ngrok http http://localhost:8080`) + Webhook GitHub (`https://<URL_NGROK>/github-webhook/`)


## Captures d'écran d'exécution

### 1. Tableau de bord Spring Cloud Eureka (`http://localhost:8761`)
![Tableau de bord Spring Cloud Eureka (`http://localhost:8761`)](screenshots/01-eureka-dashboard.png)

### 2. Pipeline CI/CD parallèle `Jenkinsfile` + SonarQube + Compose
![Pipeline CI/CD parallèle `Jenkinsfile` + SonarQube + Compose](screenshots/02-pipeline-jenkins-sonarqube.png)

### 3. Tests d'intégration de tous les microservices (`mvnw test`)
![Tests d'intégration de tous les microservices (`mvnw test`)](screenshots/03-tests-maven.png)
