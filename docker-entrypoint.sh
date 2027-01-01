#!/bin/sh
set -e

# Carga secretos desde archivos montados en /run/secrets/*
# Soporta dos modos:
#   1) Variables con sufijo _FILE (ej. DB_PASSWORD_FILE=/run/secrets/db_password -> exporta DB_PASSWORD)
#   2) Si MONGO_URI_FILE no existe pero sí MONGO_USER_FILE y MONGO_PASSWORD_FILE, construye MONGO_URI

load_secret_var() {
    var_name="$1"
    file_var_name="${var_name}_FILE"
    eval "file_path=\${$file_var_name:-}"
    eval "current_val=\${$var_name:-}"

    if [ -n "$file_path" ]; then
        if [ ! -r "$file_path" ]; then
            echo "[entrypoint] ERROR: No se puede leer el secreto $file_var_name ($file_path)" >&2
            exit 1
        fi
        # Lee el archivo eliminando saltos de línea finales (\r y \n)
        secret_val="$(tr -d '\r\n' < "$file_path")"
        export "${var_name}=${secret_val}"
        unset "$file_var_name"
    elif [ -n "$current_val" ]; then
        export "${var_name}=${current_val}"
    fi
}

load_secret_var DB_URL
load_secret_var DB_USER
load_secret_var DB_PASSWORD
load_secret_var MONGO_URI
load_secret_var MONGO_USER
load_secret_var MONGO_PASSWORD
load_secret_var JWT_SECRET

# Construye MONGO_URI si se entregaron MONGO_USER y MONGO_PASSWORD por separado
if [ -z "${MONGO_URI:-}" ] && [ -n "${MONGO_USER:-}" ] && [ -n "${MONGO_PASSWORD:-}" ]; then
    mongo_host="${MONGO_HOST:-mongodb}"
    mongo_port="${MONGO_PORT:-27017}"
    mongo_db="${MONGO_DB:-evaltea_pruebas}"
    export MONGO_URI="mongodb://${MONGO_USER}:${MONGO_PASSWORD}@${mongo_host}:${mongo_port}/${mongo_db}?authSource=admin"
fi

exec "$@"
