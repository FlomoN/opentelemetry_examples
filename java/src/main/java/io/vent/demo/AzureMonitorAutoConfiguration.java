package io.vent.demo;

import io.opentelemetry.instrumentation.spring.autoconfigure.OpenTelemetryAutoConfiguration;
import io.opentelemetry.sdk.autoconfigure.spi.AutoConfigurationCustomizerProvider;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.azure.monitor.opentelemetry.autoconfigure.AzureMonitorAutoConfigure;
import com.azure.monitor.opentelemetry.autoconfigure.AzureMonitorAutoConfigureOptions;

@Configuration(proxyBeanMethods = false)
@AutoConfigureBefore(OpenTelemetryAutoConfiguration.class)
public class AzureMonitorAutoConfiguration {
  @Bean
  AutoConfigurationCustomizerProvider autoConfigurationCustomizerProvider(
      @Value("${applicationinsights.connection.string:#{null}}") String connectionString,
      ObjectProvider<AzureMonitorAutoConfigureOptions> azureMonitorAutoConfigureOptions) {

    return autoConfigurationCustomizer -> AzureMonitorAutoConfigure.customize(autoConfigurationCustomizer,
        connectionString);
  }
}
