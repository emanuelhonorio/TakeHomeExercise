package com.emanuelhonorio.weather.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI weatherApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Weather Forecast API")
                        .description("API to retrieve current weather and forecast by zipcode")
                        .version("1.0.0"));
    }
}