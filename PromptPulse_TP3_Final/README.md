# PromptPulse – TP3

Projet fourni à partir du sujet officiel TP3. Il contient trois applications/projets :
- `backend/` : API REST Spring Boot, JPA et assistant Spring AI.
- `mcp-server/` : serveur MCP séparé, en lecture seule, sur le port 8081.
- `frontend/` : interface React/Vite.

## Prérequis
- Java 17 ou version compatible avec les versions Spring utilisées.
- Maven 3.9+.
- MySQL 8+.
- Node.js 20+ et npm.
- Ollama installé localement et le modèle `qwen3:0.6b`.

## Base de données
Créer la base :
```sql
CREATE DATABASE promptpulse;
```
Dans les deux fichiers `application.properties`, remplacer `CHANGE_ME` par le mot de passe MySQL. Adapter aussi le nom d'utilisateur si nécessaire.

Les entités JPA du backend créent les tables `engineers`, `llm_models`, `usage_logs` et `engineer_models`. `ddl-auto=update` est utilisé uniquement pour ce TP.
Pour insérer les données de démonstration, exécuter `backend/src/main/resources/sample-data.sql` une seule fois sur une base vide.

## Lancement
1. Démarrer MySQL.
2. Démarrer Ollama puis télécharger le modèle :
```bash
ollama pull qwen3:0.6b
ollama serve
```
3. Démarrer le MCP Server :
```bash
cd mcp-server
mvn spring-boot:run
```
Le serveur est configuré sur le port 8081 avec le endpoint MCP `/mcp`.
4. Démarrer l'API :
```bash
cd backend
mvn spring-boot:run
```
API : `http://localhost:8080`.
5. Démarrer React :
```bash
cd frontend
npm install
npm run dev
```
Ouvrir l'URL Vite affichée dans le terminal (normalement `http://localhost:5173`).

## Endpoints REST
- `GET /api/engineers`
- `GET /api/models`
- `GET /api/usages`
- `POST /api/usages`
- `GET /api/engineers/{id}/quota`
- `POST /api/ai/ask`
- `GET /api/ai/stream?question=...&conversationId=...`

Exemple de POST usage :
```json
{
  "engineerId": 1,
  "modelId": 1,
  "inputTokens": 1000,
  "outputTokens": 500,
  "purpose": "Code review"
}
```

Exemple de question IA :
```json
{
  "question": "How many tokens has Nour Ben Salem used this month?",
  "conversationId": "demo-session-1"
}
```

## Relations JPA importantes
- `Engineer` possède `@OneToMany(mappedBy="engineer")` vers `UsageLog`.
- `UsageLog` possède `@ManyToOne` vers `Engineer` avec `@JoinColumn(name="engineer_id")`.
- `LlmModel` possède `@OneToMany(mappedBy="llmModel")` vers `UsageLog`.
- `UsageLog` possède `@ManyToOne` vers `LlmModel` avec `@JoinColumn(name="model_id")`.
- `Engineer` est le côté propriétaire du `@ManyToMany`, avec `@JoinTable(name="engineer_models")`.
- `LlmModel` est le côté inverse avec `mappedBy="models"`.

Les collections sont privées et ne sont pas renvoyées directement par l'API. Les controllers utilisent des DTO pour éviter les cycles JSON.

## Notes importantes
- Le compte rendu distingue les erreurs possibles des erreurs réellement observées. Les problèmes cités sont des cas de dépannage à confirmer pendant l'exécution.
- Les versions de référence demandées par le sujet sont indiquées dans les POM. Si Maven ne trouve pas une version ou une dépendance dans votre dépôt, vérifier la disponibilité effective de Spring Boot 4.2.0 et Spring AI 2.1.0, puis adapter ensemble le BOM et les starters vers une combinaison publiée et compatible.
- L'intégration MCP dépend de la compatibilité exacte des annotations et de la configuration Streamable HTTP de Spring AI 2.1.0. Vérifier les imports Maven à la première compilation.
- La mémoire de conversation de cette version est stockée dans la table `conversation_messages` par JDBC. Elle conserve l'historique par `conversationId`; elle n'utilise pas les advisors JDBC fournis par Spring AI.
- `GET /api/ai/stream` renvoie du SSE. Le rendu dépend du format SSE renvoyé par Spring et du navigateur.
