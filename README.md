# CI/CD Spring Boot Project Example (Java 21 & YAML)

This project is a minimal Spring Boot application designed to demonstrate a simple **Compile / Test / Build** CI/CD pipeline using GitLab CI.

## Project Structure

The project uses Maven and follows a standard Spring Boot structure:

```
ci-cd-spring-project/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/cicd/
│   │   │       ├── CiCdSpringProjectApplication.java  # Main application class
│   │   │       └── SimpleController.java             # Simple REST Controller
│   │   └── resources/
│   │       └── application.yml                       # Configuration file (YAML)
│   └── test/
│       └── java/
│           └── com/example/cicd/
│               └── SimpleControllerTest.java         # Unit test for the controller
├── pom.xml                                         # Maven build file (Java 21)
└── .gitlab-ci.yml                                  # GitLab CI/CD pipeline definition
```

## Spring Boot Application Components

1.  **Java Version**: **Java 21** is used, as specified in `pom.xml`.
2.  **Configuration**: Uses `application.yml` for configuration.
    ```yaml
    # application.yml
    server:
      port: 8080
    app:
      message: "CI/CD Pipeline Test: Service is Up and Running with Java 21 and YAML!"
    ```
3.  **`SimpleController.java`**: The `GET /hello` endpoint now returns the message from the `application.yml`.
4.  **`SimpleControllerTest.java`**: The unit test is updated to assert the new message from the YAML configuration.

## CI/CD Pipeline (`.gitlab-ci.yml`)

The pipeline implements the requested **compile**, **test**, and **build** stages.

| Stage | Job | Image | Description |
| :--- | :--- | :--- | :--- |
| **`compile`** | `compile_job` | `maven:3.9-eclipse-temurin-21` | Compiles the source code. |
| **`test`** | `test_job` | `maven:3.9-eclipse-temurin-21` | Executes all unit tests and collects JUnit test reports. |
| **`build`** | `build_job` | `maven:3.9-eclipse-temurin-21` | Packages the application into an executable JAR file and saves it as an artifact. |

The pipeline is configured to use a **Java 21 compatible Docker image** (`maven:3.9-eclipse-temurin-21`) to match the project's requirements.

## Detailed Setup and Testing Instructions

To get this project running and test the CI/CD pipeline, follow these steps:

### Step 1: Local Setup and Verification

1.  **Download and Extract**: Download the provided `ci-cd-spring-project.zip` file and extract its contents.
2.  **Verify Locally (Optional)**: You can verify the project builds and tests locally using Maven (ensure you have Java 21 installed):
    ```bash
    cd ci-cd-spring-project
    # Compile and run tests
    mvn clean install
    # Run the application
    mvn spring-boot:run
    ```
    Once running, you can access the endpoint at `http://localhost:8080/hello`.

### Step 2: Push to GitLab

1.  **Create a New Repository**: Go to your GitLab instance and create a new, empty project (e.g., `ci-cd-spring-project`).
2.  **Initialize Git**: In your local project directory, initialize Git and connect it to your new GitLab repository:
    ```bash
    # Inside the ci-cd-spring-project directory
    git init
    git remote add origin <YOUR_GITLAB_REPO_URL>
    ```
3.  **Commit and Push**: Add all the project files, commit them, and push to GitLab:
    ```bash
    git add .
    git commit -m "Initial commit: Spring Boot project with Java 21, YAML, and GitLab CI"
    git push -u origin master # or main, depending on your GitLab default branch
    ```

### Step 3: Testing the Pipeline

1.  **Automatic Pipeline Start**: **The pipeline will start automatically upon the `git push` command.** GitLab is configured to run the pipeline on every push to any branch, which is the default behavior for a `.gitlab-ci.yml` file.
2.  **Monitor the Pipeline**:
    *   Navigate to your project in GitLab.
    *   Go to **CI/CD** -> **Pipelines**.
    *   You will see a new pipeline running. Click on it to view the stages and jobs.
3.  **Verify Stages**:
    *   The **`compile`** job will execute `mvn validate compile`.
    *   The **`test`** job will execute `mvn test`. If successful, the test results will be displayed in the pipeline summary.
    *   The **`build`** job will execute `mvn package`. Once complete, you can download the final `ci-cd-spring-project-0.0.1-SNAPSHOT.jar` from the job's **Artifacts**.

### Step 4: Triggering the Pipeline on Subsequent Pushes

*   Make a small change to any file (e.g., change the message in `application.yml`).
*   Commit the change: `git commit -am "Update application message"`
*   Push the change: `git push`
*   A new pipeline will automatically start, demonstrating the Continuous Integration (CI) aspect of the setup.
