import { NodeSDK } from "@opentelemetry/sdk-node";
import { getNodeAutoInstrumentations } from "@opentelemetry/auto-instrumentations-node";
import { PeriodicExportingMetricReader } from "@opentelemetry/sdk-metrics";
import {
  AzureMonitorLogExporter,
  AzureMonitorMetricExporter,
  AzureMonitorTraceExporter,
} from "@azure/monitor-opentelemetry-exporter";
import { BatchLogRecordProcessor } from "@opentelemetry/sdk-logs";
import { resourceFromAttributes } from "@opentelemetry/resources";
import { ATTR_SERVICE_NAME } from "@opentelemetry/semantic-conventions";
import { trace, metrics } from "@opentelemetry/api";

export default function setupOtel() {
  if (process.env.APPLICATIONINSIGHTS_CONNECTION_STRING) {
    console.log("Setting up OpenTelemetry with Azure Monitor");

    const traceExporter = new AzureMonitorTraceExporter({
      connectionString: process.env.APPLICATIONINSIGHTS_CONNECTION_STRING,
    });

    const metricExporter = new AzureMonitorMetricExporter({
      connectionString: process.env.APPLICATIONINSIGHTS_CONNECTION_STRING,
    });

    const logExporter = new AzureMonitorLogExporter({
      connectionString: process.env.APPLICATIONINSIGHTS_CONNECTION_STRING,
    });

    // diag.setLogger(new DiagConsoleLogger(), DiagLogLevel.INFO);

    const sdk = new NodeSDK({
      resource: resourceFromAttributes({
        [ATTR_SERVICE_NAME]: "node-otel-example",
      }),
      traceExporter: traceExporter,
      metricReader: new PeriodicExportingMetricReader({
        exporter: metricExporter,
      }),
      instrumentations: [getNodeAutoInstrumentations()],
      logRecordProcessors: [new BatchLogRecordProcessor(logExporter)],
    });
    sdk.start();
  }
}

export const tracer = trace.getTracer("example-tracer-node");

export const meter = metrics.getMeter("example-meter-node");
