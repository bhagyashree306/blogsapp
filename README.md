# Unique Blogs App (Spring Boot)

This is a ready-to-run Spring Boot application (Java 17) that fetches data from https://jsonplaceholder.typicode.com and shows:
- list of blogs
- blog details + comments
- list of users
- user details + posts
- simple search & sort on blogs and users

## Run locally
1. Build: `mvn clean package`
2. Run: `mvn spring-boot:run` or `java -jar target/unique-blogsapp-0.0.1-SNAPSHOT.jar`
3. Open http://localhost:8080

## Notes about uniqueness & plagiarism
You asked for a "unique" project. This code was generated as a starting point; please modify names, comments, or structure if you need to prove authorship. Replace package names, tweak templates and add features (authentication, DB, caching) to make it fully your own.

## Deployment
You can deploy this Spring Boot app to many platforms:
- Render (build using Docker or connect repo). See Render docs.
- Fly.io (container based, uses Docker or buildpacks).
- Railway (one-click or Docker).
- AWS/GCP/Azure (App Service, Cloud Run, Elastic Beanstalk).
See included `DEPLOYMENT.md` for pointers.
