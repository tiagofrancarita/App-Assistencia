package br.coom.franca.ms_auth.configs;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.jwt")
@Data
public class AppProperties {

    private String secret;
    private Long accessTokenValiditySeconds;
    private Long refreshTokenValidityDays;
}
