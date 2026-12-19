# TP 32 : Pipeline CI/CD Microservices (Jenkins + GitHub + SonarQube + Docker Compose + Ngrok)

## Composants
- `server_eureka/` (port `8761`), `client/` (port `8081`), `car/` (port `8082`), `gateway/` (port `8888`)
- `sonarqube-compose.yml` : SonarQube (`http://localhost:9999`) + PostgreSQL (`car` et `client`)
- `deploy/docker-compose.yml` : orchestration des microservices
- `Jenkinsfile` : Clone → Build & Analyse SonarQube en parallèle (`SonarQube-Car`, `SonarQube-Client`) → `docker-compose up -d --build`
- Ngrok (`ngrok http http://localhost:8080`) + Webhook GitHub (`https://<URL_NGROK>/github-webhook/`)

## Capture d'écran d'exécution

Commande exécutée : `.\mvnw.cmd test (server_eureka, client, car, gateway)`

![Capture d'exécution - tp32-micro](screenshots/execution.png)
