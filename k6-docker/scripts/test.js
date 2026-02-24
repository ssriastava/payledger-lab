import http from "k6/http";
import { check, sleep } from "k6";

export const options = {
  vus: 1000,
  iterations: 1000,
};

export default function () {
  const url = __ENV.TARGET_URL || "http://app:8080/api/transfers/transfer";

  // JSON payload you want to send
  const payload = JSON.stringify({
    fromAccountNumber: "623161959663",
    toAccountNumber: "916787403772",
	amount:"100"
  });

  // headers for JSON POST
  const params = {
    headers: {
      "Content-Type": "application/json",
      // "Authorization": `Bearer ${__ENV.TOKEN}`, // uncomment if needed
    },
  };

  const res = http.post(url, payload, params);

  check(res, {
    "status is 200/201": (r) => r.status === 200 || r.status === 201,
    "response time < 500ms": (r) => r.timings.duration < 500,
    "returns json": (r) => (r.headers["Content-Type"] || "").includes("application/json"),
  });

  console.log(`POST ${url} -> ${res.status} (${res.timings.duration} ms)`);
  // console.log(res.body); // uncomment to see response body

  sleep(1);
}