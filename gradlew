
#!/usr/bin/env sh
# Gradle wrapper bootstrapper (delegates to Gradle wrapper jar if present).
DIR="$(cd "$(dirname "$0")" && pwd)"
exec "${DIR}/gradlew" "$@"
