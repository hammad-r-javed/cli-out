set -e

mkdir -p obj
javac -d obj $(find src -name '*.java')

mkdir -p out
jar --create --file "out/cliout-$(cat VERSION | tr "." "-").jar" -C obj .
