-- See if the Lab 6 schema exists
SHOW DATABASES LIKE 'lab6_BasemAlBalkhi';

-- Switch to Lab 6 schema
USE lab6_BasemAlBalkhi;

-- List tables in it
SHOW TABLES;

-- See the saved lotto runs
SELECT id, run_no, numbers, created_at
FROM lotto_run
ORDER BY id DESC
LIMIT 20;