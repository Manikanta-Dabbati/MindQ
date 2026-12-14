![MindQ · From a study PDF to a scored quiz](docs/portfolio/banner.png)

# MindQ

Turn study PDFs into scored quizzes with Spring Boot, React and MySQL.

[View demonstration](https://manikanta-dabbati.github.io/mr-j3-portfolio/#MindQ) · [Engineering notes](docs/portfolio/CASE-STUDY.md) · [Implementation](backend/src/main/java/com/mindq/mcq/service/McqService.java)

![MindQ application screen](docs/portfolio/result.png)

*Local recording with a sample study PDF.*

## Engineering decision

Keep generation and grading separate. The model proposes questions. Spring Boot evaluates submitted answers and stores the attempt. This gives scoring a deterministic test boundary. Provider output still requires validation.

## Run and verify

Use Java 21, Node 20 or newer and MySQL 8. Follow the environment example. Run mvn test in backend with the isolated database variables shown in the workflow. Run npm ci, npm test and npm run build in frontend.

## Current limits

Hosted authentication and end-to-end generation are unverified. Use the recorded local walkthrough.

## Further reading

[Detailed setup and original documentation](docs/REFERENCE.md) · [Change history](https://github.com/Manikanta-Dabbati/MindQ/commits/main)

Paths in the original documentation are relative to the repository root.
