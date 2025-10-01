▶️ How to Run This Project Locally
Prerequisites

Make sure you have these installed:

Java JDK 17+

Maven

MySQL
 (or you can use H2 for quick testing)

Git (to clone the repo)

1. Clone the Repository
git clone https://github.com/YOUR-USERNAME/OnlineVotingSystemApplication.git
cd OnlineVotingSystemApplication

2. Configure the Database

Open the file:
src/main/resources/application.properties

Edit it with your local database details:

spring.datasource.url=jdbc:mysql://localhost:3306/votingdb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


➡️ Then create the database in MySQL:

CREATE DATABASE votingdb;


⚡ If you want to use H2 (in-memory DB) (so others don’t need MySQL), replace your DB settings with:

spring.datasource.url=jdbc:h2:mem:votingdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true


This way, anyone can run it without installing MySQL.

3. Build and Run the Application

From the project root, run:

mvn spring-boot:run


or

./mvnw spring-boot:run

4. Access the Application

Open browser → http://localhost:8080

You should see the home / login page

5. Default User Accounts (if you added data.sql)

Admin Login → admin / admin123

User Login → user / user123

(Update these if you changed them in your data.sql.)

✅ Now anyone who clones your repo can run it in 5 minutes.
👉 If you want, I can also write you a Docker setup (Dockerfile + docker-compose) so that literally anyone can run it with just:

docker-compose up
