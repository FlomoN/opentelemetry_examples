import logging

logging.basicConfig(level=logging.INFO)

# Suppress Azure Core HTTP logging by setting it to WARNING level
logging.getLogger("azure.core.pipeline.policies.http_logging_policy").setLevel(logging.WARNING)

# Suppress Azure Monitor OpenTelemetry exporter transmission logs
logging.getLogger("azure.monitor.opentelemetry.exporter.export._base").setLevel(logging.WARNING)

# You can also suppress all Azure logging if needed
# logging.getLogger("azure").setLevel(logging.WARNING)

logger = logging.getLogger(__name__)
