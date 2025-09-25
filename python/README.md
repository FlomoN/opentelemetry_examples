# FastAPI Demo

A minimal FastAPI application with a hello world endpoint.

## Setup

1. Install dependencies using PDM:
   ```bash
   pdm install
   ```

## Running the application

### Option 1: Using FastAPI CLI (Recommended)

```bash
# For development (with auto-reload)
pdm run fastapi dev main.py

# For production
pdm run fastapi run main.py
```

### Option 2: Using Python directly

```bash
pdm run python main.py
```

## Endpoints

- `GET /` - Hello World endpoint

  - Returns: `{"message": "Hello, World!"}`

- `GET /health` - Health check endpoint

  - Returns: `{"status": "healthy"}`

- `GET /docs` - Interactive API documentation (Swagger UI)
- `GET /redoc` - Alternative API documentation

## Testing

Once the server is running, you can test the endpoints:

```bash
# Test hello world endpoint
curl http://localhost:8000/

# Test health endpoint
curl http://localhost:8000/health
```

Or visit http://localhost:8000/docs in your browser for the interactive API documentation.

## Opentelemetry

Need to use `fastapi run` instead of `fastapi dev`, because

> Note Don’t run app in reloader/hot-reload mode as it breaks instrumentation. For example, if you use --reload or reload=True, it enables the reloader mode which breaks OpenTelemetry isntrumentation. source

- Either use `opentelemetry-bootstrap` or manually add instrumentation libraries from https://opentelemetry.io/ecosystem/registry/?language=python&component=instrumentation
