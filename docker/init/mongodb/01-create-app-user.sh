
#!/bin/bash
set -e

echo "Creating MongoDB application user..."

mongosh \
  --host localhost \
  --port 27017 \
  --username "$MONGO_INITDB_ROOT_USERNAME" \
  --password "$MONGO_INITDB_ROOT_PASSWORD" \
  --authenticationDatabase admin \
  "$MONGO_APP_DATABASE" \
  --eval "
    db.createUser({
      user: '$MONGO_APP_USERNAME',
      pwd: '$MONGO_APP_PASSWORD',
      roles: [
        {
          role: 'readWrite',
          db: '$MONGO_APP_DATABASE'
        }
      ]
    });
  "

echo "MongoDB application user created successfully."
