#!/usr/bin/env sh
BASEDIR=$(dirname "$0")
if [ -f "$BASEDIR/.mvn/wrapper/maven-wrapper.jar" ]; then
  java -jar "$BASEDIR/.mvn/wrapper/maven-wrapper.jar" "$@"
else
  echo "Maven wrapper JAR missing."
fi
