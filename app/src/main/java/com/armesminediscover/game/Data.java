package com.armesminediscover.game;

/** Tables du jeu : munitions (elements), armes (sorts), passifs, ennemis, royaumes, talents, reliques, classes. */
final class Data {
    private Data() {}

    // ------------------------------------------------------------ elements
    static final int FEU = 0, GLACE = 1, FOUDRE = 2, EAU = 3, TERRE = 4, OMBRE = 5, LUMIERE = 6, ARCANE = 7;
    static final String[] ELEM = {"Incendiaire", "Cryo", "Électrique", "Hydro", "Explosif", "Chimique", "Laser", "Plasma"};
    static final int[] ELEM_COL = {0xFFF07832, 0xFF96DCF5, 0xFFF5E15A, 0xFF469BEB, 0xFFBE8C5A, 0xFFA55FEB, 0xFFFAF0BE, 0xFFE16EF0};

    // ------------------------------------------------------------ sorts
    static final int S_FIREBALL = 0, S_METEOR = 1, S_SHARDS = 2, S_NOVA = 3, S_CHAIN = 4, S_STORM = 5, S_WAVE = 6, S_WHIRL = 7,
            S_QUAKE = 8, S_BOULDER = 9, S_PORTAL = 10, S_MIASMA = 11, S_BEAM = 12, S_SHIELD = 13, S_MISSILE = 14, S_SINGULARITY = 15,
            F_ERUPTION = 16, F_BLIZZARD = 17, F_BLACKHOLE = 18, F_JUDGMENT = 19, F_PLASMA = 20, F_AVALANCHE = 21;
    static final int N_SPELL = 22, N_BASE = 16;
    static final String[] SPELL = {"Lance-roquettes", "Mortier", "Fusil à pompe cryo", "Grenade cryo", "Pistolet Tesla", "Satellite Tesla",
            "Canon à eau", "Bombe à vortex", "Dynamite", "Mines orbitales", "Tourelle automatique", "Lance-gaz", "Sniper laser",
            "Bouclier énergétique", "Pistolet plasma", "Canon à gravité",
            "Bombardement napalm", "Tempête cryogénique", "Bombe à antimatière", "Frappe orbitale", "Railgun", "Tourelles cryo"};
    static final int[] SPELL_ELEM = {FEU, FEU, GLACE, GLACE, FOUDRE, FOUDRE, EAU, EAU, TERRE, TERRE, OMBRE, OMBRE, LUMIERE, LUMIERE, ARCANE, ARCANE,
            FEU, GLACE, OMBRE, LUMIERE, FOUDRE, TERRE};
    static final String[] SPELL_DESC = {
            "Une roquette qui explose et enflamme les ennemis.",
            "Des obus tombent du ciel sur les ennemis.",
            "Une gerbe de plombs glacés qui transpercent et ralentissent.",
            "Une grenade qui gèle tout autour de toi.",
            "Un arc électrique qui rebondit d'ennemi en ennemi.",
            "Un satellite foudroie plusieurs ennemis au hasard.",
            "Un jet sous pression qui repousse et trempe les ennemis.",
            "Un tourbillon qui aspire et noie les ennemis.",
            "Une explosion autour de toi : dégâts et étourdissement.",
            "Des mines blindées tournent autour de toi et percutent tout.",
            "Une tourelle qui tire des fléchettes toxiques sur les ennemis.",
            "Un nuage toxique qui ronge et affaiblit les ennemis.",
            "Un tir laser frappe l'ennemi le plus fort.",
            "Un bouclier qui absorbe un coup puis explose.",
            "Des balles de plasma qui suivent leur cible.",
            "Un puits de gravité qui aspire puis implose.",
            "LÉGENDAIRE. Des colonnes de napalm jaillissent sous les ennemis.",
            "LÉGENDAIRE. Un blizzard permanent t'entoure et gèle les ennemis.",
            "LÉGENDAIRE. Une bombe géante dévore tout puis implose.",
            "LÉGENDAIRE. Huit tirs s'abattent du ciel et se propagent en éclairs.",
            "LÉGENDAIRE. Des obus de railgun transpercent, explosent et libèrent des arcs électriques.",
            "LÉGENDAIRE. Des tourelles cryo tournent autour de toi et tirent des salves de plombs."};
    /** Par sort : degats, +degats/niv, recharge, -recharge/niv, zone, +zone/niv, duree, +duree/niv. */
    static final float[][] ST = {
            {20, 7, 2.2f, 0.15f, 62, 7, 0, 0},
            {48, 16, 5.0f, 0.4f, 85, 9, 0, 0},
            {9, 3, 1.4f, 0.1f, 0, 0, 0, 0},
            {14, 6, 5.0f, 0.4f, 110, 14, 1.2f, 0.2f},
            {16, 6, 2.4f, 0.15f, 0, 0, 0, 0},
            {26, 9, 3.2f, 0.25f, 42, 3, 0, 0},
            {13, 5, 3.6f, 0.25f, 220, 24, 0, 0},
            {13, 5, 6.0f, 0.3f, 82, 9, 4.0f, 0.4f},
            {22, 8, 4.2f, 0.3f, 125, 15, 0.6f, 0.1f},
            {14, 5, 0, 0, 78, 5, 0, 0},
            {10, 4, 7.0f, 0.4f, 0, 0, 5.0f, 0.6f},
            {10, 4, 5.0f, 0.3f, 72, 8, 4.5f, 0.3f},
            {36, 12, 3.0f, 0.25f, 46, 4, 0, 0},
            {36, 14, 14.0f, 1.5f, 120, 10, 0, 0},
            {10, 4, 0.7f, 0.05f, 0, 0, 0, 0},
            {48, 18, 8.0f, 0.5f, 96, 8, 2.2f, 0},
            {80, 0, 4.0f, 0, 80, 0, 4.0f, 0},
            {20, 0, 3.0f, 0, 170, 0, 0.8f, 0},
            {220, 0, 9.0f, 0, 200, 0, 3.5f, 0},
            {100, 0, 5.0f, 0, 50, 0, 0, 0},
            {80, 0, 1.3f, 0, 84, 0, 0, 0},
            {70, 0, 3.0f, 0, 0, 0, 0, 0}};
    /** Nombre de projectiles / frappes par niveau (1..5). */
    static final int[][] CNT = {
            {1, 1, 1, 1, 2}, {1, 1, 2, 2, 3}, {3, 4, 5, 6, 7}, {1, 1, 1, 1, 1}, {3, 4, 5, 6, 7}, {2, 3, 4, 5, 6}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 2},
            {1, 1, 1, 1, 1}, {2, 3, 4, 5, 6}, {1, 1, 1, 2, 2}, {1, 1, 1, 1, 1}, {1, 1, 2, 2, 3}, {1, 1, 1, 1, 1}, {1, 1, 2, 2, 3}, {1, 1, 1, 1, 1}};
    static final String[] CNT_UNIT = {"roquette", "obus", "plomb", "", "rebond", "décharge", "", "tourbillon", "", "mine", "tourelle", "", "tir", "", "balle", ""};
    /** Fusions : {resultat, parent A, parent B}. Il faut les deux parents au niveau maximal ; la fusion les remplace. */
    static final int[][] FUSION = {{F_ERUPTION, S_METEOR, S_QUAKE}, {F_BLIZZARD, S_NOVA, S_WHIRL}, {F_BLACKHOLE, S_MIASMA, S_SINGULARITY},
            {F_JUDGMENT, S_BEAM, S_STORM}, {F_PLASMA, S_FIREBALL, S_CHAIN}, {F_AVALANCHE, S_SHARDS, S_BOULDER}};
    /** Niveau maximal : 7 pour les sorts, 5 pour les passifs. Le nombre de sorts et de passifs n'est plus limite. */
    static final int MAX_LV = 5, SPELL_MAX = 7;
    /** Duree d'une partie classique, en secondes : la tenir ouvre le royaume suivant. */
    static final int CLASSIC = 720;

    static float dmg(int s, int lv) { return ST[s][0] + ST[s][1] * (lv - 1); }
    static float cd(int s, int lv) { return ST[s][2] - ST[s][3] * (lv - 1); }
    static float area(int s, int lv) { return ST[s][4] + ST[s][5] * (lv - 1); }
    static float dur(int s, int lv) { return ST[s][6] + ST[s][7] * (lv - 1); }
    static int cnt(int s, int lv) { return s < N_BASE ? CNT[s][Math.max(0, Math.min(4, lv - 1))] : 1; }

    static String num(float v) {
        if (v == (int) v) return String.valueOf((int) v);
        float r = v < 0.1f ? Math.round(v * 100) / 100f : Math.round(v * 10) / 10f;
        return String.valueOf(r).replace('.', ',');
    }

    /** Texte d'une amelioration : description au niveau 1, gains ensuite. */
    static String upgradeText(int s, int lv) {
        if (lv <= 1 || s >= N_BASE) return SPELL_DESC[s];
        StringBuilder b = new StringBuilder();
        if (ST[s][1] > 0) b.append("Dégâts +").append(num(ST[s][1]));
        if (ST[s][3] > 0) b.append(b.length() > 0 ? "  ·  " : "").append("Recharge −").append(num(ST[s][3])).append(" s");
        if (ST[s][5] > 0) b.append(b.length() > 0 ? "  ·  " : "").append("Zone +").append(Math.round(ST[s][5] / ST[s][4] * 100)).append(" %");
        if (ST[s][7] > 0) b.append(b.length() > 0 ? "  ·  " : "").append("Durée +").append(num(ST[s][7])).append(" s");
        if (cnt(s, lv) > cnt(s, lv - 1)) b.append(b.length() > 0 ? "  ·  " : "").append("+1 ").append(CNT_UNIT[s]);
        if (s == S_FIREBALL && lv == 3) b.append("  ·  laisse un sol en feu");
        if (s == S_BOULDER && lv == SPELL_MAX) b.append("  ·  surcharge : une amélioration au choix parmi trois");
        return b.toString();
    }

    // ------------------------------------------------------------ passifs
    static final int P_VITA = 0, P_SPEED = 1, P_POWER = 2, P_HASTE = 3, P_AREA = 4, P_MAGNET = 5, P_WISDOM = 6, P_CRIT = 7;
    static final int N_PASSIVE = 8;
    static final String[] PASSIVE = {"Vitalité", "Célérité", "Puissance", "Cadence", "Envergure", "Aimant", "Entraînement", "Critique"};
    static final String[] PASSIVE_DESC = {"+15 % de vie max et +0,3 vie/s", "+7 % de vitesse", "+10 % de dégâts", "−6 % de temps de recharge",
            "+9 % de zone d'effet", "+25 % de portée de ramassage", "+8 % d'expérience", "+6 % de chance de coup critique"};

    // ------------------------------------------------------------ ennemis
    static final int B_CHASE = 0, B_RANGED = 1, B_CHARGER = 2, B_EXPLODER = 3, B_GHOST = 4, B_SPORE = 5, B_RANGED3 = 6, B_BRUTE = 7, B_BOSS = 8;
    static final int N_ENEMY = 16, N_BOSS = 5;
    static final String[] ENEMY = {"Gelée d'encre", "Chauve-souris", "Squelette", "Goule", "Spectre", "Diablotin", "Araignée",
            "Élémentaire de feu", "Élémentaire de glace", "Golem", "Œil maudit", "Sporelin", "Chevalier maudit", "Loup corrompu",
            "Cultiste", "Démon",
            "Tréant corrompu", "Roi liche", "Seigneur démon", "Colosse gardien", "Titan de glace"};
    static final String[] ENEMY_DESC = {"Lente et fragile.", "Rapide, arrive en nuée.", "Guerrier mort-vivant.", "Lente mais résistante.",
            "Flotte en zigzag.", "Lance des boules de feu.", "Charge par bonds.", "Explose en mourant.", "Ralentit au contact.",
            "Très résistant.", "Tire des orbes d'ombre.", "Laisse un nuage de spores.", "Charge avec son épée.", "Chasse en meute.",
            "Tire un trait d'ombre.", "Brute très solide qui fonce au contact.",
            "Boss de la Forêt d'encre.", "Boss des Sables du temple.", "Boss des Terres corrompues.", "Boss de la Cour des runes.", "Boss des Monts gelés."};
    /** pv, vitesse, degats, rayon, xp, comportement, taille affichee, vole(0/1). */
    static final float[][] EN = {
            {10, 50, 8, 15, 1, B_CHASE, 56, 0}, {6, 120, 6, 11, 1, B_CHASE, 56, 1}, {16, 70, 10, 13, 2, B_CHASE, 64, 0},
            {30, 46, 14, 15, 3, B_CHASE, 66, 0}, {14, 86, 12, 13, 3, B_GHOST, 64, 1}, {14, 72, 9, 12, 3, B_RANGED, 58, 0},
            {18, 62, 12, 15, 3, B_CHARGER, 64, 0}, {20, 76, 14, 14, 4, B_EXPLODER, 66, 0}, {34, 54, 12, 15, 5, B_CHASE, 68, 0},
            {110, 38, 22, 21, 10, B_CHASE, 84, 0}, {22, 54, 10, 15, 5, B_RANGED, 66, 1}, {18, 56, 9, 14, 3, B_SPORE, 60, 0},
            {70, 60, 20, 15, 9, B_CHARGER, 72, 0}, {20, 135, 11, 14, 3, B_CHASE, 70, 0}, {16, 54, 10, 13, 5, B_RANGED3, 66, 0},
            {210, 76, 26, 20, 14, B_BRUTE, 86, 0},
            {1800, 46, 30, 46, 150, B_BOSS, 240, 0}, {1600, 54, 30, 40, 150, B_BOSS, 230, 1}, {2000, 60, 34, 44, 150, B_BOSS, 240, 0},
            {1800, 42, 32, 48, 150, B_BOSS, 250, 0}, {2100, 48, 34, 46, 150, B_BOSS, 240, 0}};
    /** Couleur (index d'element) des projectiles ennemis par type. */
    static final int[] EN_ELEM = {OMBRE, OMBRE, OMBRE, OMBRE, GLACE, FEU, OMBRE, FEU, GLACE, TERRE, OMBRE, EAU, OMBRE, OMBRE, OMBRE, FEU,
            EAU, GLACE, FEU, ARCANE, GLACE};
    static final float ANCHOR = 0.8375f, ANCHOR_BOSS = 0.8184f;

    // ------------------------------------------------------------ royaumes
    static final int N_REALM = 5;
    static final String[] REALM = {"Cour des runes", "Forêt d'encre", "Terres corrompues", "Sables du temple", "Monts gelés"};
    static final String[] REALM_DESC = {"Des dalles anciennes gravées de runes.", "Un sous-bois noyé de racines.", "Une terre fendue de veines magenta.",
            "Des dalles dorées à demi enfouies.", "Des plaques de glace sur une eau noire."};
    /** Petite description de chaque royaume, affichee sous sa carte. */
    static final String[] REALM_STORY = {
            "Les dalles gardent les runes d'un peuple disparu. La nuit, elles se rallument toutes seules.",
            "Un sous-bois où l'encre coule des arbres. Les racines bougent quand on a le dos tourné.",
            "Une terre fendue de veines mauves. Tout ce qui pousse ici a mal tourné.",
            "Un temple à demi avalé par le sable. Ses gardiens n'ont jamais quitté leur poste.",
            "Des plaques de glace sur une eau noire. Le froid y mord plus fort que les bêtes."};
    /** Par royaume : types d'ennemis et temps d'apparition (s). */
    static final int[][] ROSTER = {{0, 1, 2, 6, 14, 9, 12}, {0, 11, 1, 13, 6, 4, 3}, {0, 5, 13, 7, 10, 14, 15}, {1, 2, 6, 5, 12, 9, 15}, {1, 13, 8, 4, 9, 12, 15}};
    static final int[] ROSTER_T = {0, 20, 45, 75, 110, 150, 190};
    static final int[] REALM_BOSS = {19, 16, 18, 17, 20};
    static final float[] REALM_MUL = {1f, 1.25f, 1.55f, 1.9f, 2.3f};
    static final float[] REALM_GOLD = {1f, 1.3f, 1.6f, 2f, 2.5f};
    /** Teinte d'ambiance (meteo) : 0 pluie, 1 feuilles, 2 cendres, 3 sable, 4 neige. */
    static final int[] REALM_WEATHER = {0, 1, 2, 3, 4};
    static final int[] REALM_ACCENT = {0xFF30BE9A, 0xFF78E6C8, 0xFFD63CAC, 0xFFE2B046, 0xFF96DCF5};
    static final float BOSS_TIME = 180f;

    // ------------------------------------------------------------ talents (recherche ADN)
    static final int T_POWER = 0, T_CRIT = 1, T_BRUTAL = 2, T_AREA = 3, T_MULTI = 4, T_EXEC = 5, T_VITA = 6, T_REGEN = 7, T_ARMOR = 8,
            T_REVIVE = 9, T_SPEED = 10, T_GAS = 11, T_WISDOM = 12, T_FORTUNE = 13, T_MAGNET = 14, T_HASTE = 15, T_REROLL = 16,
            T_SCHOLAR = 17, T_SAT = 18, T_CHOICE = 19, T_ELEM = 20;
    static final int N_TALENT = 28;
    static final String[] TALENT = {"Puissance", "Critique", "Brutalité", "Envergure", "Multitir", "Exécution", "Vitalité", "Soin", "Armure",
            "Seconde chance", "Célérité", "Gaz", "Entraînement", "Fortune", "Aimant", "Cadence", "Relance", "Vétéran", "Satellite", "Choix élargi",
            "Munitions incendiaires", "Munitions cryo", "Munitions électriques", "Munitions hydro", "Munitions explosives",
            "Munitions chimiques", "Munitions laser", "Munitions plasma"};
    static final String[] TALENT_DESC = {"+5 % de dégâts par rang.", "+3 % de chance de critique par rang.", "+15 % de dégâts critiques par rang.",
            "+5 % de zone d'effet par rang.", "+1 projectile à toutes les armes à projectiles.", "+10 % de dégâts contre les élites et les boss par rang.",
            "+10 points de vie par rang.", "Régénère +0,3 vie par seconde par rang.", "−1 dégât subi par rang.", "Ressuscite une fois par partie.",
            "+3 % de vitesse par rang.", "Commence avec le Lance-gaz. +10 % de dégâts du Lance-gaz par rang.", "+5 % d'expérience par rang.",
            "+8 % de pièces par rang.", "+12 % de portée de ramassage par rang.", "−3 % de temps de recharge par rang.",
            "+1 relance des choix par partie et par rang.", "Commence la partie avec un niveau d'avance par rang.",
            "Commence avec les Mines orbitales. +10 % de leurs dégâts par rang.", "Un choix de plus à chaque niveau.",
            "+6 % de dégâts incendiaires par rang.", "+6 % de dégâts cryo par rang.", "+6 % de dégâts électriques par rang.", "+6 % de dégâts hydro par rang.",
            "+6 % de dégâts explosifs par rang.", "+6 % de dégâts chimiques par rang.", "+6 % de dégâts laser par rang.", "+6 % de dégâts plasma par rang."};
    static final int[] TALENT_MAX = {5, 5, 3, 5, 1, 5, 10, 5, 5, 1, 5, 3, 5, 5, 5, 5, 3, 2, 3, 1, 5, 5, 5, 5, 5, 5, 5, 5};
    static final int[] TALENT_BASE = {1, 1, 2, 1, 8, 2, 1, 1, 2, 8, 1, 3, 1, 1, 1, 2, 3, 4, 3, 10, 1, 1, 1, 1, 1, 1, 1, 1};
    static final int[] TALENT_REQ = {-1, 0, 1, 0, 3, 2, -1, 6, 6, 7, 6, -1, -1, 12, 12, 12, 13, 15, -1, 16, -1, -1, -1, -1, -1, -1, -1, -1};
    /** Icone de chaque talent (nom de fichier dans ico/). */
    static final String[] TALENT_ICO = {"pa2", "pa7", "ui_sword", "pa4", "sp14", "ui_skull", "pa0", "ui_potion", "sp13", "re13", "pa1", "sp11",
            "pa6", "ui_coin", "pa5", "pa3", "ui_dice", "ui_book", "sp9", "ui_star", "el0", "el1", "el2", "el3", "el4", "el5", "el6", "el7"};
    static final String[] TAB = {"Destruction", "Survie", "Tactique", "Arsenal"};
    static final int[][] TAB_NODES = {{0, 1, 3, 2, 4, 5}, {6, 7, 8, 10, 9}, {12, 13, 14, 15, 16, 17, 19}, {11, 18, 20, 21, 22, 23, 24, 25, 26, 27}};
    /** Prix du prochain point ADN : 60 pieces au depart, 5 de plus a chaque point jusqu'a 400, puis 100 de plus a chaque point, sans plafond. */
    static int adnPrice(int bought) {
        return bought <= 68 ? 60 + 5 * bought : 400 + 100 * (bought - 68);
    }

    /** Couleur de chaque branche de talents. */
    static final int[] TAB_COL = {0xFFEF5A4E, 0xFF5BD38A, 0xFF5AA9F0, 0xFFB57BFF};

    static int talentCost(int i, int rank) { return TALENT_BASE[i] * (rank + 1); }

    // ------------------------------------------------------------ reliques
    // ---- sorts a eveil : au niveau 7, on choisit un pouvoir parmi trois (0 etoiles, 1 rayon arcanique, 2 rochers gardiens)
    static final int STAR_MAX = 7;
    static final String STAR = "Drones laser", RAY = "Canon à plasma";
    static final String[] EVO_TITLE = {"Surcharge des drones", "Surcharge du canon", "Surcharge des mines"};
    static final String[][] EVO = {{"Drone lourd", "Escadrille", "Kamikazes"}, {"Répartiteur", "Mégacanon", "Tourelle rotative"}, {"Champ de mines", "Mines lourdes", "Mines à éclats"}};
    /** Pour chaque eveil : deux lignes de description, le bonus (bleu), le defaut (rouge). */
    static final String[][][] EVO_DESC = {{
            {"Tous les drones fusionnent en un drone lourd au-dessus de ta tête.", "Son laser brûle sans arrêt l'ennemi le plus proche.", "Dégâts en continu, sans temps mort", "Une seule cible à la fois"},
            {"Les six drones restent autour de toi et tirent chacun à leur tour.", "Chaque tir traverse plusieurs ennemis.", "Dégâts des tirs ×2,5", "Un seul tir à la fois"},
            {"Les drones tirent comme avant, puis s'écartent tous ensemble.", "Ils explosent en cercle autour de toi.", "Grande explosion toutes les 4,5 s", "Pas de tir pendant qu'ils s'écartent"}}, {
            {"Le canon se divise en six rayons.", "Chacun vise un ennemi différent.", "Six cibles à chaque tir", "Chaque rayon fait 10 % de dégâts en moins"},
            {"Tous les rayons se réunissent en un seul, énorme.", "Il transperce tout ce qui se trouve sur sa ligne.", "Dégâts ×3,5 et rayon trois fois plus large", "Recharge 30 % plus longue"},
            {"Un rayon permanent tourne autour de toi comme une tourelle.", "Il brûle tous les ennemis qu'il balaie.", "Ne s'arrête jamais", "Portée plus courte"}}, {
            {"Deux fois plus de mines, sur un cercle plus large.", "Elles tournent une fois et demie plus vite.", "Mines ×2", "Dégâts de chaque mine inchangés"},
            {"Les mines fusionnent en trois mines lourdes.", "Elles repoussent très fort les ennemis.", "Dégâts ×3", "Trois mines seulement"},
            {"Les mines continuent de tourner.", "Toutes les 2,5 s, chacune lance un éclat perforant.", "Attaque à distance en plus", "Éclats moins puissants que les mines"}}};
    static final int[] EVO_COL = {0xFFFFE2A6, 0xFF53E6CF, 0xFFFF7FB0};
    static final String[][] EVO_ICO = {{"drone", "ui_star", "sp8"}, {"sp2", "ray", "ui_clock"}, {"sp9", "sp8", "sp2"}};

    static String starText(int lv) {
        if (lv <= 1) return "Un drone tourne autour de toi et tire sur l'ennemi le plus proche.";
        if (lv >= STAR_MAX) return "Surcharge : choisis une amélioration parmi trois.";
        return "+1 drone  ·  Dégâts +2";
    }

    static String rayText(int lv) {
        if (lv <= 1) return "Un rayon de plasma rouge transperce tous les ennemis sur sa ligne.";
        if (lv >= STAR_MAX) return "Surcharge : choisis une amélioration parmi trois.";
        return "Dégâts +3  ·  Recharge −0,1 s" + (lv == 3 || lv == 5 ? "  ·  +1 rayon" : "");
    }

    // ---- artefacts : bonus choisis dans les coffres, valables jusqu'a la fin de la partie
    static final int N_ART = 28;
    static final String[] ART = {"Pierre à aiguiser", "Plume légère", "Fer à cheval", "Métronome", "Écaille de tortue", "Champignon rouge", "Boussole", "Longue-vue",
            "Bâton d'encens", "Marque-page", "Braise vive", "Stalactite", "Bobine", "Coquillage", "Géode", "Œil d'obsidienne", "Médaillon solaire", "Astrolabe",
            "Dé pipé", "Pomme d'or", "Lames jumelles", "Hache du bourreau", "Cœur de troll", "Pendule", "Croc de vampire", "Couronne du néant", "Plume de phénix", "Comète"};
    static final String[] ART_DESC = {"+12 % de dégâts.", "+10 % de vitesse.", "+8 % de chance de critique.", "−8 % de temps de recharge.", "+2 d'armure.",
            "+25 vie max et +0,5 vie/s.", "+40 % de portée de ramassage.", "+12 % de zone d'effet.", "+20 % de durée des effets.", "+12 % d'expérience.",
            "Incendiaire : +20 % de dégâts.", "Cryo : +20 % de dégâts.", "Électrique : +20 % de dégâts.", "Hydro : +20 % de dégâts.", "Explosif : +20 % de dégâts.",
            "Chimique : +20 % de dégâts.", "Laser : +20 % de dégâts.", "Plasma : +20 % de dégâts.", "+2 relances aux montées de niveau.", "+40 vie max et soigne toute ta vie.",
            "+1 projectile.", "Les critiques frappent 50 % plus fort.", "+60 vie max et +3 vie/s.", "−12 % de temps de recharge.", "Vol de vie et +10 % de dégâts.",
            "+25 % de dégâts et +15 % de zone.", "+1 résurrection.", "+2 projectiles et −10 % de recharge."};
    /** Rarete : 0 commun, 1 rare, 2 epique, 3 legendaire. */
    static final int[] ART_RARITY = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3};
    static final String[] RARITY = {"Commun", "Rare", "Épique", "Légendaire"};
    static final int[] RARITY_COL = {0xFF9AA5A0, 0xFF4FA8FF, 0xFFB06CFF, 0xFFF5C445};

    static final int N_RELIC = 14;
    static final String[] RELIC = {"Insigne de vétéran", "Bottes du vent", "Manuel de tir", "Amulette de vie", "Bourse du marchand", "Lunette de visée",
            "Orbe du néant", "Sablier fêlé", "Cœur du tréant", "Couronne de la liche", "Corne du démon", "Noyau du gardien", "Larme du titan", "Plume de phénix"};
    static final String[] RELIC_DESC = {"+15 % d'expérience.", "+12 % de vitesse.", "−10 % de temps de recharge.", "+30 vie max et +0,5 vie/s.",
            "+25 % de pièces gagnées.", "+15 % de zone d'effet.", "+1 projectile.", "+25 % de durée des effets.",
            "+20 vie max et +1,5 vie/s.", "+10 % de critique. Chimique et cryo +20 %.", "+25 % de dégâts, mais −15 % de vie max.",
            "−3 dégâts subis. Commence avec le Bouclier énergétique.", "Les ennemis gelés subissent +50 %. Cryo et hydro +20 %.", "Ressuscite une fois par partie."};
    /** Prix : positif = pieces, negatif = gemmes, 0 = butin de boss. */
    static final int[] RELIC_PRICE = {400, 400, 800, 600, 500, 800, -40, -40, 0, 0, 0, 0, 0, -60};
    /** Relique lachee par le boss de chaque royaume. */
    static final int[] REALM_RELIC = {11, 8, 10, 9, 12};
    static final int RELIC_SLOTS = 3;

    // ------------------------------------------------------------ classes
    static final int N_CLASS = 12;
    static final String[] CLASS = {"Soldat", "Artificier", "Ingénieure cryo", "Technicien Tesla", "Chimiste", "Médecin de combat",
            "Mitrailleur", "Mercenaire", "Démolisseur", "Garde blindé", "Tireur d'élite", "Pilote de drones"};
    static final String[] CLASS_DESC = {"Équilibré. +10 % à tous les dégâts. Pistolet plasma niveau 2.", "Incendiaire et explosif +25 %.", "Cryo et hydro +25 %. Effets +10 % plus longs.",
            "Électrique et laser +25 %. +10 % de vitesse.", "Chimique et plasma +25 %. Soigné parfois en tuant.", "Explosif et hydro +20 %. +30 vie et régénération.",
            "Recharge des armes -12 %. Effets +10 % plus longs.", "+20 % d'expérience et +25 % de pièces.", "Explosif +25 %. Zone des armes +15 %.",
            "Laser +25 %. +3 d'armure et +25 vie.", "+10 % de chance de critique. Critiques plus forts.", "Laser et plasma +20 %. Commence avec les drones laser."};
    /** Arme de depart ; -1 = drones laser. */
    static final int[] CLASS_START = {S_MISSILE, S_FIREBALL, S_SHARDS, S_CHAIN, S_PORTAL, S_QUAKE, S_WHIRL, S_MIASMA, S_BOULDER, S_BEAM, S_SINGULARITY, -1};
    /** Prix en gemmes (negatif = gemmes) : une partie classique rapporte environ 25 gemmes. */
    static final int[] CLASS_PRICE = {0, -30, -30, -60, -40, -80, -100, -120, -150, -180, -220, -260};
    static final int[] CLASS_COL = {0xFFAA82FF, 0xFFFF8C28, 0xFF82E1FF, 0xFFFFF06E, 0xFFE15FFF, 0xFF87F06E,
            0xFFFFD678, 0xFF96FFAA, 0xFFE8A860, 0xFFFFF4BE, 0xFFFF78AA, 0xFF96BEFF};
    static final int[][] CLASS_ELEM = {{}, {FEU, TERRE}, {GLACE, EAU}, {FOUDRE, LUMIERE}, {OMBRE, ARCANE}, {TERRE, EAU},
            {}, {}, {TERRE}, {LUMIERE}, {}, {LUMIERE, ARCANE}};

    static int classLevel(int xp) { return Math.min(20, (int) Math.sqrt(xp / 60f)); }

    static String clock(int s) {
        return (s / 60 < 10 ? "0" : "") + (s / 60) + ":" + (s % 60 < 10 ? "0" : "") + (s % 60);
    }
}
