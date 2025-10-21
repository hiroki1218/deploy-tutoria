package jp.levtech.rookie.tutorial.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Value;

@Value
@ConfigurationProperties("teratail")
public class TeratailConfigurationProperties {

//	APIの基本となるURL
	private final String baseUrl;

//	APIのアクセストークン
	private final String accessToken;
}
