🚀 Guardrails API System

📌 Overview
This project is a Spring Boot microservice that implements a guardrails system using Redis to control API usage and prevent abuse.



🧱 Tech Stack
Java 17+
Spring Boot
PostgreSQL (Docker)
Redis (Docker)



🔥 Features
1️⃣ Virality Engine
Like → +20
Comment → +50
Stored in Redis
2️⃣ Guardrails System
Max 100 bot replies per post
Max depth level = 20
Cooldown: 10 minutes per user per post
3️⃣ Notification System
Redis queue
Background worker processes events



⚙️ How to Run
1.Start PostgreSQL

2.docker run -d --name postgres-db -e POSTGRES_DB=intern -e POSTGRES_USER=admin -e POSTGRES_PASSWORD=root -p 5433:5432 postgres

3.Start Redis

4.docker run -d --name redis-server -p 6379:6379 redis

5.Run Application

6.mvn spring-boot



🧪 API Endpoints
POST /api/posts
POST /api/posts/{postId}/comments
POST /api/posts/{postId}/like



🧠 Key Concepts Used
Redis (TTL, counters, queues)
API Guardrails
Async processing



👨‍💻 Author
Piyush Marathe
