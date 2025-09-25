from dotenv import load_dotenv
load_dotenv()  # Load environment variables from .env file
from logger import logger

from instrument import tracer, meter  # Ensure instrumentation is initialized

from fastapi import FastAPI

app = FastAPI(title="OpenTelemetry Demo API", version="1.0.0")

counter = meter.create_counter("name_counter", description="Counts names received")


@app.get("/")
async def hello_world(name: str = "World"):
    """Simple hello world endpoint with optional name parameter"""

    with tracer.start_as_current_span("hello-world-span", attributes={"name": name}):
      logger.info(f"Received request with name: {name}")
      counter.add(1, {"name": name})

    return {"message": f"Hello, {name}!"}



if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)