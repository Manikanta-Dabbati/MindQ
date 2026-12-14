# MindQ engineering notes

## The problem

Turn study PDFs into scored quizzes with Spring Boot, React and MySQL.

## Keep generation and grading separate

The model proposes questions. Spring Boot evaluates submitted answers and stores the attempt. This gives scoring a deterministic test boundary. Provider output still requires validation.

## Implementation

[backend/src/main/java/com/mindq/mcq/service/McqService.java](../../backend/src/main/java/com/mindq/mcq/service/McqService.java)

```mermaid
flowchart LR
  React --> API --> Scoring --> MySQL
  API --> Model
```

## Verification

Use Java 21, Node 20 or newer and MySQL 8. Follow the environment example. Run mvn test in backend with the isolated database variables shown in the workflow. Run npm ci, npm test and npm run build in frontend.

## Limits

Hosted authentication and end-to-end generation are unverified. Use the recorded local walkthrough.

## Attribution and scope

The repository records the implementation and history. These notes explain the code. Individual feature ownership and independent interview performance have not been assessed. Frameworks, models and datasets retain their own terms. See existing notices. Documentation and configuration improvements were prepared with OpenAI Codex.
