import os

# Create Spring Boot backend clone files for Streamflix clone
os.makedirs("/var/minis/workspace/StreamflixTvClone/backend/src/main/java/com/example/streamflixbackend", exist_ok=True)

app_class = """package com.example.streamflixbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@SpringBootApplication
@RestController
public class StreamflixBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamflixBackendApplication.class, args);
    }

    @GetMapping("/api/catalog")
    public List<Map<String, String>> getCatalog() {
        return List.of(
            Map.of("id", "1", "title", "Stranger Things", "overview", "Mystery in Hawkins", "poster", "https://image.tmdb.org/t/p/w500/49WJfeN0moxb9IPfGn8AIqMGskD.jpg"),
            Map.of("id", "2", "title", "The Witcher", "overview", "Monster hunter destiny", "poster", "https://image.tmdb.org/t/p/w500/cWK2v9bIgF38f28q2f9N3d0x2Q2.jpg"),
            Map.of("id", "3", "title", "Cyberpunk: Edgerunners", "overview", "Survival in Night City", "poster", "https://image.tmdb.org/t/p/w500/xXpX0k1rNfN6z4q8uV1m6n2L4s.jpg"),
            Map.of("id", "4", "title", "Arcane", "overview", "Piltover and Zaun conflict", "poster", "https://image.tmdb.org/t/p/w500/fqldf2t8ztc9aiwn3k6mlX3tvRT.jpg")
        );
    }
}
"""

with open("/var/minis/workspace/StreamflixTvClone/backend/src/main/java/com/example/streamflixbackend/StreamflixBackendApplication.java", "w") as f:
    f.write(app_class)

pom_xml = """<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>
    <groupId>com.example</groupId>
    <artifactId>streamflix-backend</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <name>streamflix-backend</name>
    <description>Streamflix TV Backend Clone</description>
    <properties>
        <java.version>17</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
"""

with open("/var/minis/workspace/StreamflixTvClone/backend/pom.xml", "w") as f:
    f.write(pom_xml)
print("Backend clone structure generated successfully.")
