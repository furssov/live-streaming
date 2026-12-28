SELECT 'CREATE DATABASE stream OWNER stream_admin'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'stream')\gexec
