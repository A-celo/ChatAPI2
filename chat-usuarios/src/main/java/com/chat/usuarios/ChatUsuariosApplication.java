package com.chat.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class ChatUsuariosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatUsuariosApplication.class, args);
    }
}
