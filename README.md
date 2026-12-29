# Armes MineDiscover

Jeu Android de survie à l'arme à feu, en mode portrait, dessiné à plat dans un style « encre et pierre ».
C'est le jumeau de Magic MineDiscover : mêmes règles, mêmes royaumes, mêmes monstres, mais la magie est remplacée par des armes.

Tu incarnes un soldat face à des vagues de monstres sans fin : glisse le doigt pour te déplacer, les armes tirent seules.
Plus tu gagnes d'expérience, plus tu améliores ton arsenal, jusqu'à devenir surpuissant.

- **8 munitions, 16 armes, 6 fusions légendaires** : incendiaire, cryo, électrique, hydro, explosif, chimique, laser, plasma
  (lance-roquettes, mortier, fusil à pompe cryo, pistolet Tesla, tourelle automatique, sniper laser, pistolet plasma…)
- **5 royaumes**, chacun avec son sol, ses monstres et son boss à trois phases
- **16 monstres et 5 boss**, des élites, des hordes, des coffres, des sanctuaires, des bombardements
- **Cycle jour/nuit et météo** (pluie, orage, cendres, sable, neige)
- **Recherche ADN** : un arbre de 28 talents permanents, payés en points ADN
- **12 soldats**, **14 reliques** à équiper, une boutique, un wiki intégré
- Armes sans limite de nombre, jusqu'au niveau 7 ; trois armes à **surcharge** (Drones laser, Canon à plasma, Mines orbitales)
  offrent une amélioration au choix parmi trois au niveau 7
- Cristaux d'expérience rares : jaunes (double) et blancs (triple)
- **28 artefacts** de quatre raretés : chaque coffre en propose trois, à garder jusqu'à la fin de la partie
- Sons et musique synthétisés (coups de feu, roquettes, lasers)

Le jeu s'installe à côté de Magic MineDiscover : il a son propre nom, sa propre sauvegarde et ses propres parties multijoueur.

## Installer

Téléchargez `ArmesMineDiscover.apk` depuis l'onglet **Releases**, ouvrez-le et autorisez l'installation.


## Version PC (Windows)

Le même jeu, dans une fenêtre, avec son propre Java (rien d'autre à installer) :

1. Télécharge [ArmesMineDiscover-Setup.msi](https://github.com/martinmattis555-collab/armes-minediscover/releases/latest/download/ArmesMineDiscover-Setup.msi)
2. Ouvre-le : le jeu s'installe (sans droits d'administrateur) avec un raccourci dans le menu Démarrer et sur le bureau
   (si Windows affiche « Windows a protégé votre ordinateur » : *Informations complémentaires* → *Exécuter quand même*)

Les mises à jour sont automatiques : au lancement, le jeu télécharge la nouvelle version en arrière-plan ;
elle est utilisée au lancement suivant (ou tout de suite avec le bouton « Mise à jour prête : relancer » de l'accueil).
Sans installer : [ArmesMineDiscover-PC-Windows.zip](https://github.com/martinmattis555-collab/armes-minediscover/releases/latest/download/ArmesMineDiscover-PC-Windows.zip), à décompresser.

Commandes : **ZQSD**, **WASD** ou les **flèches** pour bouger (ou glisser avec la souris), **Échap** pour la pause et le retour,
**1 à 4** pour choisir une carte, molette pour faire défiler, **F11** pour le plein écran.
La sauvegarde est dans `%APPDATA%\ArmesMineDiscover` ; elle est séparée de celle du téléphone.

Sur Mac ou Linux avec Java 17 ou plus : `java -jar ArmesMineDiscover-PC.jar` (même page de téléchargement).

Construction : `pc/build.sh` (le code du jeu est celui d'Android ; `tools/sim/src/android` fournit un faux Android dessiné
avec Java2D, `pc/src` la fenêtre, le clavier et la souris, `pc/snd` les sons en .wav). Essais : `pc/test`.

## Mises à jour

L'APK est reconstruit par GitHub Actions à chaque modification de `main`.
Au lancement, le jeu compare sa version à la dernière publiée et affiche un bouton « Mise à jour » sur l'accueil.

La clé de signature (`keystore.jks`) est volontairement dans le dépôt : elle sert seulement à ce que les mises à jour s'installent par-dessus l'ancienne version.

## Organisation

- `app/src/main/java` : le jeu (Java, sans bibliothèque externe)
  - `Game.java` la partie (armes, ennemis, boss, événements), `Render.java` le dessin du monde,
    `GameView.java` les écrans et les commandes, `Ui.java` la boîte à outils de l'interface,
    `Data.java` toutes les tables d'équilibrage
- `app/src/main/assets` : images, sons et polices, tous générés par les scripts de `tools/`
- `tools/gen_weapons.py` (icônes des armes, balles, roquettes, mines, drones, tourelles, mire) et `tools/gen_gunsfx.py` (bruits d'armes) : à lancer après `gen_icons.py`, `gen_fx.py` et `gen_sfx.py`
- `tools/` : la fabrique des graphismes et des sons (Python : numpy, scipy, Pillow, ffmpeg)
  - `sdf.py` + `models.py` + `gen_sprites.py` : soldats et monstres modélisés en 3D puis rendus en silhouettes à l'encre
  - `gen_floors.py`, `gen_fx.py`, `gen_icons.py`, `gen_sfx.py` : sols, effets, icônes, sons et musique
  - `gen_artifacts.py` : icônes en couleur des artefacts
  - `gen_ui.py` + `chalk.py` : panneaux déchirés, coups de pinceau et trait de craie de l'interface
- `tools/sim/` : un banc d'essai qui fait tourner le jeu sur ordinateur (faux Android dessiné en Java2D),
  avec un robot qui joue, appuie sur les boutons et prend des captures d'écran :
  `tools/sim/run.sh shots 720 1600 0 0` (captures), `tools/sim/run.sh ui 720 1600` (essai des menus)

## Crédits

Polices [Kalam](https://fonts.google.com/specimen/Kalam) et [Protest Revolution](https://fonts.google.com/specimen/Protest+Revolution),
sous licence SIL Open Font License (textes dans `app/src/main/assets/licenses`).
Tous les dessins, sons et musiques sont originaux et générés par les scripts de ce dépôt.

## Multijoueur

`server/` contient le serveur relais (Node.js, sans dépendance) : liste des parties ouvertes, 4 joueurs par partie,
relais des messages entre l'hôte et les joueurs. `render.yaml` le déploie sur l'offre gratuite de Render.
Essai local : `PORT=18123 node server/server.js`, puis `tools/net/NetTest.java` (trois clients réels).
Côté jeu : `Net.java` (client WebSocket), `Lobby.java` (salon) et l'écran Multijoueur (pseudo, créer ou rejoindre une partie, difficulté).
Essai du salon avec de vrais appuis : `tools/sim/run.sh multi 720 1600` (serveur local lancé). 
Partie à plusieurs (`Mp.java`) : l'hôte fait vivre les monstres et envoie leur état 8 fois par seconde ; chaque joueur fait
vivre son propre soldat (armes, niveaux, butin) et signale à l'hôte les dégâts qu'il inflige. Les monstres visent le joueur
le plus proche ; leur nombre et leur vie montent avec le nombre de joueurs et la difficulté. Un joueur tombé revient
12 secondes plus tard près d'un équipier ; la partie finit quand tout le monde est à terre ou quand l'hôte part.
Essai à deux joueurs : `tools/sim/run.sh mp 720 1600 ws://127.0.0.1:18123/ 60`.

## Multijoueur et Magic MineDiscover

Les deux jeux utilisent le même serveur relais, mais pas la même version de protocole (`Lobby.VER`) :
les joueurs d'Armes MineDiscover ne voient que les parties d'Armes MineDiscover.

## Noms internes

Le code garde les noms d'origine (`S_FIREBALL`, `Data.FEU`, `mage()`…) pour rester facile à comparer avec Magic MineDiscover.
Correspondance : Boule de feu → Lance-roquettes, Météore → Mortier, Pics de glace → Fusil à pompe cryo, Nova de givre → Grenade cryo,
Chaîne d'éclairs → Pistolet Tesla, Orage → Satellite Tesla, Raz-de-marée → Canon à eau, Tourbillon → Bombe à vortex, Séisme → Dynamite,
Rochers gardiens → Mines orbitales, Portail d'ombre → Tourelle automatique, Miasme → Lance-gaz, Rayon céleste → Sniper laser,
Bouclier divin → Bouclier énergétique, Projectile arcane → Pistolet plasma, Singularité → Canon à gravité,
Étoiles gardiennes → Drones laser, Rayon arcanique → Canon à plasma.
Fusions : Bombardement napalm, Tempête cryogénique, Bombe à antimatière, Frappe orbitale, Railgun, Tourelles cryo.

## Règles

- Fusions : les deux armes au niveau 7 ; une rangée dorée les propose au niveau suivant et la fusion remplace les deux armes.
- Royaumes : un par écran ; « Jouer classique » (12:00, victoire) ou « Jouer infini ». Tenir 12:00 ouvre le royaume suivant.
- Un boss arrive toutes les 3 minutes dans une arène fermée ; le vaincre donne un artefact et une relique.
- Les bonus empilés sont adoucis (`Game.soft`) : pleins jusqu'à +50 %, moitié jusqu'à +150 %, un quart au-delà.
- Langues : français dans le code, anglais par `Lang.tr()` et `app/src/main/assets/lang/en.txt`.
- La partie solo en cours est gardée toutes les 5 secondes : le bouton JOUER propose de la reprendre.
