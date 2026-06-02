#!/bin/sh
# Maven wrapper script
MAVEN_HOME=/tmp/apache-maven-3.9.6
if [ ! -d "$MAVEN_HOME" ]; then
  echo "Downloading Maven..."
  curl -sL "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip" -o /tmp/maven.zip
  unzip -q /tmp/maven.zip -d /tmp/
fi
export PATH="$MAVEN_HOME/bin:$PATH"
exec mvn "$@"
