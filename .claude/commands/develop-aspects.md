Provide all responses, reasoning, and comments in Russian. Develop aspects for each of the 3 Java Spring Boot microservices according to the following requirements:

1. Develop an annotation-based aspect `@LogDatasourceError`:
   a. When an exception occurs, send a message to the `service_logs` topic:
      i. Use the microservice name as the key.
      ii. Include a header with a pair `String type`, `String value`. Use `ERROR`, `WARNING`, or `INFO` as the value.
      iii. In the message (JSON format), include: `timestamp`, method signature, exception stack trace, exception message, and method input parameters, if any.
   b. If the topic is unavailable for writing or the send operation fails, save the same message to the `error_log` database table.
   c. Output the error information to the console log.
2. Develop an aspect `@HttpOutcomeRequestLog` (AfterReturning) for methods that implement HTTP request sending:
   a. Use the microservice name as the key.
   b. In the message header, set `type = INFO`.
   c. In the message, include: `timestamp`, method signature, request URI, parameters, and body.
3. Develop a Before aspect `@HttpIncomeRequestLog` with the same information as in point 2.

Apply this to all 3 microservices, update the code, and commit the changes.