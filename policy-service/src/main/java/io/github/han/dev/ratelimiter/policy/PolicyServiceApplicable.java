package io.github.han.dev.ratelimiter.policy;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class PolicyServiceApplicable {
    public static void main(String[] args) {
        SpringApplication.run(PolicyServiceApplicable.class, args);
        log.info("Policy Service Application started!");
    }
}
