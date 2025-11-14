#!/bin/bash

# description: Bumps the version in the DefaultConfiguration.java and build.gradle files.

# usage: ./bump.sh [patch|minor|major]
# default: patch

gradle_file="./build.gradle"

if [[ ! -f "$gradle_file" ]]; then
  echo "File not found: $gradle_file. Aborting!"
  exit 1
fi

bump_version() {
  local bump_type=$1
  local version=$2
  local file=$3

  IFS='.' read -r -a version_parts <<< "$version"

  case "$bump_type" in
    patch)
      ((version_parts[2]++)) ;;
    minor)
      ((version_parts[1]++))
      version_parts[2]=0 ;;
    major)
      ((version_parts[0]++))
      version_parts[1]=0
      version_parts[2]=0 ;;
  esac

  new_version="${version_parts[0]}.${version_parts[1]}.${version_parts[2]}"

  file_name=$(basename "$file")
  file_ext="${file##*.}"

  # Użycie prawidłowego wzorca do zastąpienia wersji w pliku build.gradle
  sed -i "s/version = \"$version\"/version = \"$new_version\"/" "$file"
  echo "Bumped version in $file_ext file: \"$file_name\" from $version to $new_version."

  # Zapytanie użytkownika o commitowanie zmian
  echo ""
  read -p "Czy chcesz commitować tę zmianę do git? (y/n): " -n 1 -r
  echo ""
  if [[ $REPLY =~ ^[Yy]$ ]]; then
    # Dodanie pliku do git
    git add "$file"

    # Commit ze stosownym komunikatem
    git commit -m "Podbicie wersji do $new_version"

    echo "Zmiana została zatwierdzona w git z komunikatem: 'Podbicie wersji do $new_version'"
  else
    echo "Zmiana nie została zatwierdzona w git."
  fi
}

# Poprawka w pobieraniu wersji z pliku build.gradle - szukaj tylko linii zaczynającej się od "version"
current_gradle_version=$(grep -oP '^version = "\K[0-9]+\.[0-9]+\.[0-9]+(?=")' "$gradle_file")

bump_type="patch"
if [[ "$1" == "minor" || "$1" == "major" ]]; then
  bump_type="$1"
fi

bump_version "$bump_type" "$current_gradle_version" "$gradle_file"
