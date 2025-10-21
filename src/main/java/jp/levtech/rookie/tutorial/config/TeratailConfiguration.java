package jp.levtech.rookie.tutorial.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@EnableConfigurationProperties(TeratailConfigurationProperties.class)
public class TeratailConfiguration {

    @Bean
    public RestClient restClient(final TeratailConfigurationProperties properties) {
		return RestClient.builder()
				.baseUrl(properties.getBaseUrl())
				.defaultHeader("Authorization", properties.getAccessToken())
				.build();
	};

}
