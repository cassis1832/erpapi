package com.arkhos.erpapi.security;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Base64;
import java.security.SecureRandom;

@Configuration
@EnableConfigurationProperties(JwtProperties.class)
public class JwtConfiguration {

    @Bean
    SecretKey jwtSecretKey(JwtProperties properties, Environment environment) {
        String configuredSecret = properties.secretBase64();
        if (configuredSecret == null || configuredSecret.isBlank()) {
            boolean localProfile = environment.acceptsProfiles(Profiles.of("local"));
            if (!localProfile) {
                throw new IllegalStateException("Configure ERP_JWT_SECRET_BASE64 com pelo menos 32 bytes aleatórios");
            }
            configuredSecret = loadOrCreateLocalSecret();
        }

        byte[] keyBytes;
        try {
            keyBytes = Base64.getDecoder().decode(configuredSecret);
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException("security.jwt.secret-base64 deve ser Base64 válido", exception);
        }

        if (keyBytes.length < 32) {
            throw new IllegalStateException("A chave JWT deve ter pelo menos 32 bytes após decodificação Base64");
        }

        return new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    private String loadOrCreateLocalSecret() {
        Path secretFile = Path.of(System.getProperty("user.home"), ".erpapi", "jwt-secret-base64");
        try {
            try {
                Files.createDirectory(secretFile.getParent(),
                        PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            } catch (FileAlreadyExistsException ignored) {
                // The local directory already exists.
            } catch (UnsupportedOperationException ignored) {
                Files.createDirectories(secretFile.getParent());
            }
            byte[] generatedKey = new byte[32];
            new SecureRandom().nextBytes(generatedKey);
            String generatedSecret = Base64.getEncoder().encodeToString(generatedKey);
            try {
                Files.writeString(secretFile, generatedSecret, StandardCharsets.US_ASCII,
                        StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            } catch (FileAlreadyExistsException ignored) {
                // Another process already created the persistent local key.
            }
            return Files.readString(secretFile, StandardCharsets.US_ASCII).trim();
        } catch (IOException exception) {
            throw new IllegalStateException("Não foi possível carregar ou criar a chave JWT local em " + secretFile,
                    exception);
        }
    }

    @Bean
    JwtEncoder jwtEncoder(SecretKey jwtSecretKey) {
        return new NimbusJwtEncoder(new ImmutableSecret<>(jwtSecretKey));
    }

    @Bean
    JwtDecoder jwtDecoder(SecretKey jwtSecretKey, JwtProperties properties) {
        NimbusJwtDecoder decoder = NimbusJwtDecoder.withSecretKey(jwtSecretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
        decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(properties.issuer()));
        return decoder;
    }
}
