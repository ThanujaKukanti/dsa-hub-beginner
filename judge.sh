#!/usr/bin/env bash
# Usage:
#   ./judge.sh TwoSum                          run one problem (Java class name)
#   ./judge.sh topics/01-arrays-and-hashing    run every problem in a topic (summary)
#   ./judge.sh all                             run every problem (summary)
set -u
cd "$(dirname "$0")" || exit 1

if [ $# -eq 0 ]; then
  sed -n '2,5p' "$0"
  exit 1
fi

run_one() {
  (cd "$(dirname "$1")" && java "$(basename "$1")")
}

if [ "$1" = "all" ] || [ -d "$1" ]; then
  dir="$1"
  [ "$1" = "all" ] && dir="topics"
  pass=0
  fail=0
  while IFS= read -r f; do
    name=$(basename "$f" .java)
    if run_one "$f" > /dev/null 2>&1 < /dev/null; then
      pass=$((pass + 1)); echo "  ACCEPTED       $name"
    else
      fail=$((fail + 1)); echo "  not accepted   $name"
    fi
  done < <(find "$dir" -name "*.java" | sort)
  echo
  echo "Accepted: $pass    Not yet: $fail"
else
  f=$(find topics -name "$1.java" | head -n 1)
  if [ -z "$f" ]; then
    echo "No problem named '$1'. Use the Java class name, e.g. ./judge.sh TwoSum"
    exit 1
  fi
  run_one "$f"
fi
