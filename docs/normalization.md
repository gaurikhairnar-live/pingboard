# PingBoard – Database Normalization

## 1. Introduction

Database normalization is the process of organizing data into tables to reduce data redundancy and avoid insertion, deletion, and update anomalies.

PingBoard uses four tables:
1. users
2. monitors
3. check_results
4. incidents

The database is designed to follow Third Normal Form (3NF).

## 2. Functional Dependencies

A functional dependency describes a relationship between attributes where one attribute uniquely determines another attribute.

| Table | Functional Dependency |
|---|---|
| users | id → email, password_hash, name, created_at |
| monitors | id → all other columns |
| check_results | id → all other columns |
| incidents | id → all other columns |

In the users table, email is also a candidate key because every email must be unique.

## 3. Normal Forms

### First Normal Form (1NF)

A table is in 1NF when:
- Every column contains atomic (single) values.
- There are no repeating groups.
- Every row can be uniquely identified.

All four PingBoard tables satisfy 1NF because each column stores a single value and each row has a primary key.

### Second Normal Form (2NF)

A table is in 2NF when:
- It is already in 1NF.
- Every non-key attribute depends on the whole candidate key, not just a part of it.

All four tables satisfy 2NF because they use single-column primary keys. Therefore, partial dependencies do not exist.

### Third Normal Form (3NF)

A table is in 3NF when:
- It is already in 2NF.
- There are no transitive dependencies of non-key attributes on a candidate key.

All four tables satisfy 3NF because their non-key attributes depend on their respective primary keys.

## 4. BCNF (Boyce-Codd Normal Form)

BCNF is a stronger version of 3NF.

A table is in BCNF when every determinant is a candidate key.

The users table satisfies BCNF because:
- id uniquely identifies each user.
- email is also unique.
- Both are candidate keys.

## 5. Controlled Denormalization

In the monitors table, two attributes are stored:

- current_status
- next_check_at

These values can be derived from other information in the database, so storing them introduces some redundancy.

However, they are intentionally stored because:
- The scheduler needs the current monitoring status quickly.
- next_check_at helps determine when the next check should run.
- Recomputing these values repeatedly from large tables could be slow.

This is called controlled denormalization, where some redundancy is deliberately introduced to improve performance.

## 6. Conclusion

The PingBoard database is designed using normalization principles up to 3NF.

The four tables maintain data consistency and reduce redundancy. Controlled denormalization is used in the monitors table to improve scheduler performance.