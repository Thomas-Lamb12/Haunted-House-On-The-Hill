#!/bin/sh
set -eu
cd "$(dirname "$0")"
game_build_dir=$(mktemp -d "${TMPDIR:-/tmp}/haunted-house.XXXXXX")
trap 'rm -rf "$game_build_dir"' EXIT HUP INT TERM
javac -d "$game_build_dir" ./*.java
java -cp "$game_build_dir" hauntedhousehill.HauntedHouseHill
