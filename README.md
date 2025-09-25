# OpenTelemetry Examples

OpenTelemetry Examples with Auto Instrumentation and Azure Monitor Exporter

Every Demo has:

- An HTTP API with a hello world endpoint
- Logs being genereated during the request
- A custom metric being generated during the request
- A custom span being generated during the request
  - should carry some custom attributes like some id
- Auto instrumentation with opentelemetry

## Disclaimer: Azure Monitor OpenTelemetry Distro

The examples in this repository demonstrate a more custom (or manual) approach to setting up OpenTelemetry with Azure Monitor for educational purposes or keeping flexibility to replace exporters or customize the OpenTelemetry setup in other ways. They directly use the official OpenTelemetry Auto-Instrumentation (or Zero-Code Instrumentation) and replace the OTLP Exporter with the appropriate Azure Monitor Exporter. For a more streamlined experience, consider using the [Azure Monitor OpenTelemetry Distro](https://learn.microsoft.com/en-us/azure/azure-monitor/app/opentelemetry-enable?tabs=aspnetcore), which simplifies the setup even further.
