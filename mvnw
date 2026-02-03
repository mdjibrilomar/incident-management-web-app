#!/bin/sh
set -e
WRAPPER_DIR="$(dirname "$0")/.mvn/wrapper"
PROPERTIES_FILE="$WRAPPER_DIR/maven-wrapper.properties"
if [ ! -f "$PROPERTIES_FILE" ]; then
  echo "Cannot find $PROPERTIES_FILE"
  exit 1
fi
MAVEN_WRAPPER_JAR="$WRAPPER_DIR/maven-wrapper.jar"
if [ ! -f "$MAVEN_WRAPPER_JAR" ]; then
  WRAPPER_URL=$(grep wrapperUrl "$PROPERTIES_FILE" | cut -d'=' -f2-)
  echo "Downloading Maven Wrapper jar from $WRAPPER_URL"
  mkdir -p "$WRAPPER_DIR"
  curl -s -L "$WRAPPER_URL" -o "$MAVEN_WRAPPER_JAR"
fi
JAVA_EXEC="java"
exec "$JAVA_EXEC" -cp "$MAVEN_WRAPPER_JAR" org.apache.maven.wrapper.MavenWrapperMain "$@"
