import logger from "pino";

const log = logger({
  level: process.env.LOG_LEVEL || "info",
});

export default log;
