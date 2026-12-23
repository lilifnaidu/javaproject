# Jenkins Java Practice Demo

A simple Java 17 + Maven + JUnit 5 project ready to push to Git and use with a Jenkins Pipeline.

## Project Structure

- `pom.xml` - Maven configuration with Java 17, JUnit 5, Surefire, and executable JAR packaging
- `src/main/java/com/example/App.java` - Simple calculator app with a `main` method
- `src/test/java/com/example/AppTest.java` - JUnit 5 unit tests
- `Jenkinsfile` - Declarative Jenkins pipeline (`Checkout` -> `Build` -> `Test` -> `Package` -> `Run`)
- `.gitignore` - Ignores `target/` and IDE files

## Push to Git

```bash
git init
git add .
git commit -m "Initial Java Maven project for Jenkins practice"
git branch -M main
git remote add origin <YOUR_GIT_REPO_URL>
git push -u origin main
```

## Jenkins Setup

1. In Jenkins, go to **Manage Jenkins -> Tools** and configure a Maven installation named `Maven` (or remove the `tools` block in `Jenkinsfile` if `mvn` is already in your Jenkins agent's `PATH`).
2. Create a **New Item** -> **Pipeline**.
3. Under **Pipeline**, set **Definition** to **Pipeline script from SCM**.
4. Select **Git**, enter your repository URL, and set the branch to `*/main`.
5. Keep **Script Path** as `Jenkinsfile` and click **Save**.
6. Click **Build Now** to run the pipeline.
