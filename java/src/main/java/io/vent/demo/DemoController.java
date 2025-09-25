package io.vent.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.LongCounter;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;

import lombok.extern.java.Log;

@RestController
@Log
public class DemoController {

  private final Meter meter;
  private final LongCounter requestCounter;

  public DemoController() {
    // Initialize OpenTelemetry meter
    this.meter = GlobalOpenTelemetry.getMeter("demo-controller");

    // Create a counter metric
    this.requestCounter = meter
        .counterBuilder("name_counter")
        .setDescription("Total number of individual names processed")
        .setUnit("1")
        .build();
  }

  @GetMapping("/")
  public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
    // Increment the counter with attributes
    requestCounter.add(1,
        Attributes.of(
            AttributeKey.stringKey("name"), name));

    log.info(String.format("Hello endpoint called with name: %s", name));
    customMethod(name);
    return String.format("Hello %s!", name);
  }

  private void customMethod(String name) {
    log.info(String.format("Im a custom span call with name: %s", name));
    Span currSpan = Span.current();
    currSpan.setAttribute("name", name);

  }

}
