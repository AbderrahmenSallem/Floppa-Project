#!/usr/bin/env bash
# Charge .env (gitignored) puis démarre l’API. Usage : ./scripts/run-with-env.sh
set -euo pipefail
cd "$(dirname "$0")/.."
if [[ -f .env ]]; then
  set -a
  # shellcheck disable=SC1091
  source .env
  set +a
fi
exec mvn exec:java
