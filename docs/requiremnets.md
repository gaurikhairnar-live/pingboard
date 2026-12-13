A user registers with an eamil and password.
A user can create many monitors. Each monitor watches ane URL  and has a check interval, timeout, and expected status code.
The system performs checks on each monitor. Each check records when it ran, whether it was UP or Down, the HTTP status, and the response time.
When a monitor goes DOWN, an incident is opened. When it recovers, the incident is closed. An incident has a start time and an end time.