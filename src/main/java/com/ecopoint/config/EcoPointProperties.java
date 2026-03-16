package com.ecopoint.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "ecopoint")
public class EcoPointProperties {

    private Points points = new Points();
    private Ranking ranking = new Ranking();
    private Deposit deposit = new Deposit();
    private Security security = new Security();

    @Getter
    @Setter
    public static class Security {
        private String apiKey;
    }

    @Getter
    @Setter
    public static class Deposit {
        private Integer cooldownSeconds;
    }

    @Getter
    @Setter
    public static class Points {
        private Integer plastic;
        private Integer glass;
        private Integer aluminum;
    }

    @Getter
    @Setter
    public static class Ranking {
        private Integer topLimit;
    }
}