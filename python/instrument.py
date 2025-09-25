from opentelemetry.instrumentation import auto_instrumentation
from opentelemetry import trace, metrics

auto_instrumentation.initialize()

tracer = trace.get_tracer(__name__)
meter = metrics.get_meter(__name__)