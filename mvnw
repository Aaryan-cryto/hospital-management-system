#!/bin/sh
# ----------------------------------------------------------------------------
# Maven Wrapper Script — downloads Maven locally into the project directory
# ----------------------------------------------------------------------------

set -e

MAVEN_PROJECTBASEDIR="$(cd "$(dirname "$0")" && pwd)"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

# Read the distribution URL
DISTRIBUTION_URL=$(grep distributionUrl "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2)

# Use a LOCAL directory inside the project for Maven (avoids ~/.m2 permission issues)
LOCAL_MAVEN_DIR="$MAVEN_PROJECTBASEDIR/.mvn/maven-dist"
LOCAL_REPO="$MAVEN_PROJECTBASEDIR/.mvn/repository"

# Download and install Maven if not present
if [ ! -d "$LOCAL_MAVEN_DIR" ]; then
    echo "Downloading Maven from $DISTRIBUTION_URL ..."
    mkdir -p "$LOCAL_MAVEN_DIR"
    TEMP_ZIP="$MAVEN_PROJECTBASEDIR/.mvn/maven-wrapper-dist.zip"
    curl -fsSL "$DISTRIBUTION_URL" -o "$TEMP_ZIP"
    unzip -q "$TEMP_ZIP" -d "$LOCAL_MAVEN_DIR"
    rm -f "$TEMP_ZIP"
    echo "Maven installed to $LOCAL_MAVEN_DIR"
fi

# Find the mvn binary
MAVEN_EXEC=$(find "$LOCAL_MAVEN_DIR" -name "mvn" -not -name "*.cmd" -type f | head -1)

if [ -z "$MAVEN_EXEC" ]; then
    echo "ERROR: Could not find mvn binary in $LOCAL_MAVEN_DIR"
    exit 1
fi

chmod +x "$MAVEN_EXEC"

# Set JAVA_HOME if not set
if [ -z "$JAVA_HOME" ]; then
    if [ -x "/usr/libexec/java_home" ]; then
        JAVA_HOME="$(/usr/libexec/java_home 2>/dev/null)"
        export JAVA_HOME
    fi
fi

# Use local repository inside the project to avoid ~/.m2 permission issues
exec "$MAVEN_EXEC" -Dmaven.repo.local="$LOCAL_REPO" "$@"
