README
------

### Prerequisites

*   **Java Version:** 25.0.1
    
*   **Docker:** Installed and running
    

### Setup Instructions

1.  run docker

    ```bash
    Bash docker build --platform linux/amd64 -t fecamp-backend:latest .
    Bash docker compose up -d 
    Bash docker exec -it <s3-local container name>  awslocal s3 mb s3://fecamp-bucket 
    ```
    
2.  **Development Configuration:**
    
    *   **Credentials:** For local development, user, password, and db\_name are located in application.properties (unlike the production server, which injects these as secrets/hashes).
        
    *   **Database Host:** Use db-fecamp (the container name in compose.yaml) instead of localhost or db.
        
3.  run spring boot

     ```bash
    Bash docker compose up -d
    ```
       Note: On the first run, Hibernate will automatically create all tables except for the session tables._
        
4.  Testing: Use Postman or any API client to test endpoints at: http://localhost:8000/api/...

5.  Down docker
    ``` bash
    docker compose -f docker-compose.yaml -f docker-compose.dev.yaml down
    ```

**Questions?** Contact **Pao #2 CP**
