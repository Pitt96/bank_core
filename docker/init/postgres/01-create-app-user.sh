
#!/bin/bash
set -e

echo "Creating PostgreSQL application user..."

psql \
  --username "$POSTGRES_USER" \
  --dbname "$POSTGRES_DB" \
  -v ON_ERROR_STOP=1 \
  -v app_user="$POSTGRES_APP_USER" \
  -v app_password="$POSTGRES_APP_PASSWORD" <<'SQL'

CREATE ROLE :"app_user"
    WITH LOGIN
    PASSWORD :'app_password';

GRANT CONNECT ON DATABASE banking_core TO :"app_user";

GRANT USAGE, CREATE ON SCHEMA public TO :"app_user";

SQL

echo "PostgreSQL application user created successfully."
