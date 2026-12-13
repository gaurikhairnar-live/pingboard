
# Pingboard - Database Design Decisions

## 1. Why is check_results a separate table?

A single monitor can generate thousands of monitoring checks over time. Keeping all these records in a separate table avoids storing multiple values in one column and maintains First Normal Form (1NF).

## 2. Why are incidents separate from check_results?

An incident can span multiple monitoring checks. It also has its own start time and resolution time. Keeping incidents separate makes it easier to track downtime and recovery.

## 3. Why use BIGINT for check_results.id?

A monitoring system can generate a large number of check records. BIGINT provides a much larger range of values than INT and reduces the risk of ID overflow.

## 4. Why store password_hash instead of passwords?

Storing password hashes instead of plain-text passwords improves security. Even if the database is leaked, the original passwords are not directly exposed.

## 5. Why use foreign keys?

Foreign keys maintain relationships between tables and ensure referential integrity. For example, every check result should belong to an existing monitor.
