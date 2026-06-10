package com.example.secureJwt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class SSLConfig {
    @Bean
    public Resource keyStore() throws IOException, InterruptedException {
        Path keyStorePath = Paths.get("src/main/resources/keystore.p12");

        if (!Files.exists(keyStorePath)) {
            Files.createDirectories(keyStorePath.getParent());

            // Команда для создания сертификата
            String command = String.format(
                    "keytool -genkeypair -alias tomcat -keyalg RSA -keysize 2048 -storetype PKCS12 " +
                            "-keystore %s -validity 3650 -storepass yourpassword -keypass yourpassword " +
                            "-dname \"CN=localhost, OU=Development, O=MyCompany, L=Moscow, ST=Moscow, C=RU\"",
                    keyStorePath.toAbsolutePath()
            );

            Process process = Runtime.getRuntime().exec(command);
            process.waitFor();
        }

        return new FileSystemResource(keyStorePath.toFile());
    }
}
