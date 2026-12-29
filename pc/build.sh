#!/bin/bash
# Construit la version PC : pc/build/ArmesMineDiscover.jar (jeu + faux Android Java2D + images, polices et sons).
#   pc/build.sh [numero de version]
# Lancer ensuite : java -jar pc/build/ArmesMineDiscover.jar
set -e
cd "$(dirname "$0")/.."
VERSION="${1:-0}"
rm -rf pc/build && mkdir -p pc/build/classes/assets pc/build/lib
find tools/sim/src/android app/src/main/java pc/src -name '*.java' > pc/build/sources.txt
javac -nowarn -encoding UTF-8 --release 17 -d pc/build/classes @pc/build/sources.txt
cp -r app/src/main/assets/. pc/build/classes/assets/
# Java ne lit pas l'ogg : la version PC embarque les memes sons en .wav
rm -f pc/build/classes/assets/snd/*.ogg
cp pc/snd/*.wav pc/build/classes/assets/snd/
echo "$VERSION" > pc/build/classes/pcversion.txt
jar --create --file pc/build/lib/ArmesMineDiscover.jar --main-class com.armesminediscover.game.Boot -C pc/build/classes .
cp pc/build/lib/ArmesMineDiscover.jar pc/build/ArmesMineDiscover.jar
ls -la pc/build/ArmesMineDiscover.jar
