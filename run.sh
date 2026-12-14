#!/usr/bin/env bash
#
# Start adsb-fx (Kotlin).
#   ./run.sh              build (if needed) and run
#   ./run.sh --rebuild    force a clean rebuild first
#
# The Gradle wrapper does the work: it downloads Gradle and, if needed, the JDK 21
# the build asks for, so only a JDK to start Gradle itself has to be installed.
#
set -euo pipefail

# Work from this script's directory so gradlew and the build resolve when double-clicked.
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

# Gradle needs a JDK to start: JAVA_HOME if it points at one, else java on PATH.
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  :
elif ! command -v java >/dev/null 2>&1; then
  echo "Error: Java not found. Install a JDK 17+ (https://adoptium.net) and try again." >&2
  exit 1
fi

TASKS=(run)
if [[ "${1:-}" == "--rebuild" ]]; then
  TASKS=(clean run)
  shift
fi

echo "Starting adsb-fx… (the very first run downloads Gradle and can take a few minutes)"
exec ./gradlew --quiet --console=plain "${TASKS[@]}"
