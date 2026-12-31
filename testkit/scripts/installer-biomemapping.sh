#!/usr/bin/env bash
# BiomeMapping 1.3 n'est publié sur aucun dépôt Maven : on le construit et on l'installe en local.
# Usage : installer-biomemapping.sh <JAVA_HOME d'un JDK 17>
set -euo pipefail
commit=76519df
if [ -f ~/.m2/repository/com/pieterdebot/biomemapping/BiomeMapping/1.3/BiomeMapping-1.3.jar ]; then
  echo "BiomeMapping est déjà installé"; exit 0
fi
dossier=$(mktemp -d)
trap 'rm -rf "$dossier"' EXIT
git clone -q https://github.com/Mezy/BiomeMapping "$dossier"
cd "$dossier"
git checkout -q "$commit"
# Gradle 7.1 ne tourne pas sur Java 17, nécessaire pour lire Spigot 1.18.
sed -i 's/gradle-7\.1-all/gradle-7.6.4-bin/' gradle/wrapper/gradle-wrapper.properties
sed -i 's/jcenter()/mavenCentral()/' build.gradle
chmod +x gradlew
JAVA_HOME=$1 ./gradlew --no-daemon -q :shadowJar
mvn -B -q install:install-file -Dfile=build/libs/BiomeMapping-1.3.jar -Dpackaging=jar \
  -DgroupId=com.pieterdebot.biomemapping -DartifactId=BiomeMapping -Dversion=1.3
