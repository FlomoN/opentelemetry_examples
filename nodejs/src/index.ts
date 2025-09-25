import dotenv from "dotenv";
dotenv.config();

import setupOtel, { meter, tracer } from "./instrumentation";
setupOtel();

import log from "./logging";

import express from "express";

const app = express();
const port = process.env.PORT || 3000;

const nameCounter = meter.createCounter("name_counter");

app.get("/", (req, res) => {
  const span = tracer.startSpan("handling greeting");
  span.setAttribute("name", (req.query.name as string) || "World");

  nameCounter.add(1, { name: (req.query.name as string) || "World" });

  const name = req.query.name || "World";
  log.info(`Saying hello to ${name}`);
  res.send("Hello " + name);

  span.end();
});

app.listen(port, () => {
  log.info(`Example app listening on port ${port}`);
});
