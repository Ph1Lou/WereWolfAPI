#!/usr/bin/env bash
# Construit Spigot avec BuildTools, l'outil officiel. Usage : construire-spigot.sh <version> <jar de sortie> [java]
set -euo pipefail
version=$1
mkdir -p "$(dirname "$2")"
sortie="$(cd "$(dirname "$2")" && pwd)/$(basename "$2")"
java=${3:-java}
if [ -f "$sortie" ]; then echo "Spigot $version est déjà construit"; exit 0; fi
dossier=$(mktemp -d)
trap 'rm -rf "$dossier"' EXIT
cd "$dossier"
curl -fsSL --retry 3 -o BuildTools.jar https://hub.spigotmc.org/jenkins/job/BuildTools/lastSuccessfulBuild/artifact/target/BuildTools.jar
"$java" -jar BuildTools.jar --rev "$version" --compile SPIGOT --output-dir "$dossier/sortie" --final-name spigot.jar > build.log 2>&1 \
  || { tail -n 60 build.log; exit 1; }
mv "$dossier/sortie/spigot.jar" "$sortie"
