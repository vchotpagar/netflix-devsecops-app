package com.netflix.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NetflixDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(NetflixDemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(MovieRepository repository) {
        return args -> {
            // नंतर इंटरनेट आल्यावर "/videos/demo.mp4" ऐवजी तुमची S3 URL टाका
            String videoLink = "https://netstream-demo-videos-2026-vini.s3.ap-southeast-2.amazonaws.com/demo.mp4";

            repository.save(new Movie("Cloud Wars: AWS Edition", "Sci-Fi", "A thrilling journey of deploying microservices on Amazon EKS.", videoLink));
            repository.save(new Movie("Pipeline Heist", "Action", "Securing the CI/CD pipeline using SonarQube, OWASP, and Trivy.", videoLink));
            repository.save(new Movie("The DevOps Chronicles", "Documentary", "Real-time monitoring with Prometheus, Grafana, and Loki.", videoLink));
        };
    }
}