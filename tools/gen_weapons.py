"""Genere les dessins propres a Armes MineDiscover : icones des armes (ico/sp0..sp21, ray, drone), icones de munitions
(ico/el4..el7), casque (ico/ui_hat) et sprites d'effets des tirs (fx/bullet, rocket, shell, mine, drone, turret, muzzle).

A lancer apres gen_icons.py et gen_fx.py : il remplace leurs dessins de magie par des dessins d'armes.
"""
import os, math
import numpy as np
from PIL import Image, ImageDraw
import gen_icons as G
from gen_icons import Icon, tr, ell, star, snow, EC, WH, INK, GOLD, PALE, GREY, BROWN, DARK, FLAME, BOLT, DROP, SHIELD
from draw2d import sprite, down

FX = os.path.join(os.path.dirname(__file__), '..', 'app', 'src', 'main', 'assets', 'fx')


# ---------------------------------------------------------------- formes d'armes (canon vers la droite)

def pistol(I, c, dx=0, dy=0, s=1.0):
    q = lambda pts: tr(pts, s, dx, dy)
    I.poly(q([(20, 32), (80, 32), (82, 38), (80, 48), (52, 48), (48, 54), (46, 78), (28, 78), (30, 54), (20, 48)]), c)
    I.line(q([(52, 50), (56, 60), (46, 62)]), c, 3.2, INK, 1.6)
    I.line(q([(28, 40), (72, 40)]), INK, 2.4, None)
    I.line(q([(33, 60), (41, 60)]), INK, 2.2, None)
    I.line(q([(32, 68), (40, 68)]), INK, 2.2, None)


def longgun(I, c, pump=True, scope=False, dx=0, dy=0, s=1.0, rot=0.0, barrel=92):
    q = lambda pts: tr(pts, s, dx, dy, rot=rot)
    I.poly(q([(6, 52), (26, 42), (32, 42), (32, 56), (26, 58), (10, 66)]), c)
    I.poly(q([(30, 40), (60, 40), (62, 46), (60, 55), (30, 55)]), c)
    I.line(q([(60, 45), (barrel, 45)]), c, 7.5)
    if pump:
        I.line(q([(64, 55), (82, 55)]), c, 8)
    I.poly(q([(40, 55), (49, 55), (46, 72), (37, 72)]), c)
    I.line(q([(50, 56), (54, 63), (47, 64)]), c, 2.6, INK, 1.4)
    if scope:
        I.line(q([(34, 33), (58, 33)]), c, 6)
        I.line(q([(40, 37), (40, 40)]), c, 3, None)
        I.line(q([(52, 37), (52, 40)]), c, 3, None)
    I.line(q([(34, 47), (56, 47)]), INK, 2.2, None)


def mine_pts(cx, cy, r, n=8, spike=0.42, rot=0.0):
    pts = []
    for i in range(n):
        a = rot + 2 * math.pi * i / n
        for da, rr in ((-0.2, r), (0.0, r * (1 + spike)), (0.2, r)):
            pts.append((cx + rr * math.cos(a + da), cy + rr * math.sin(a + da)))
    return pts


def drone_shape(I, c, cx=50, cy=50, s=1.0):
    q = lambda pts: tr(pts, s, cx - 50, cy - 50)
    for (x, y) in ((24, 26), (76, 26), (24, 74), (76, 74)):
        I.line(q([(50, 50), (x, y)]), c, 5)
    for (x, y) in ((24, 26), (76, 26), (24, 74), (76, 74)):
        px, py = q([(x, y)])[0]
        I.line(ell(px, py, 13 * s, 13 * s), c, 3.2, INK, 1.6)
        I.circle(px, py, 3.6 * s, c, None)
    I.poly(q([(38, 40), (62, 40), (68, 50), (62, 60), (38, 60), (32, 50)]), c)
    I.circle(*q([(50, 50)])[0], 5 * s, INK, None)


def icons():
    c = EC
    L = []
    # 0 lance-roquettes : tube sur l'epaule, roquette qui sort
    I = Icon()
    rot = -22
    I.poly(tr([(14, 42), (70, 42), (70, 58), (14, 58)], rot=rot), c[0])
    I.poly(tr([(6, 38), (16, 42), (16, 58), (6, 62)], rot=rot), c[0])
    I.poly(tr([(40, 58), (50, 58), (47, 76), (38, 76)], rot=rot), c[0])
    I.poly(tr([(72, 43), (84, 43), (96, 50), (84, 57), (72, 57)], rot=rot), c[0])
    I.line(tr([(22, 50), (62, 50)], rot=rot), INK, 2.4, None)
    I.poly(tr([(28, 34), (40, 34), (40, 42), (28, 42)], rot=rot), c[0])
    L.append(I)
    # 1 mortier : tube dresse sur son bipied, obus en l'air
    I = Icon()
    I.line([(30, 84), (58, 32)], c[0], 13)
    I.line([(50, 50), (72, 84)], c[0], 4.5)
    I.line([(16, 86), (84, 86)], c[0], 5.5)
    I.line([(36, 74), (54, 40)], INK, 2.4, None)
    I.poly(tr([(40, 14), (50, 4), (60, 14), (60, 30), (64, 38), (36, 38), (40, 30)], 0.62, dx=24, dy=-26, rot=28), c[0])
    L.append(I)
    # 2 fusil a pompe cryo : fusil et trois plombs glaces
    I = Icon()
    longgun(I, c[1], pump=True, dx=-10, dy=4, s=1.0, barrel=82)
    for (x, y, r) in ((86, 28, 4.6), (94, 46, 4.6), (88, 64, 4.6)):
        I.poly(star(x, y, r * 1.7, r * 0.6, n=4), WH, INK, 1.4)
    L.append(I)
    # 3 grenade cryo
    I = Icon()
    I.poly(ell(50, 60, 23, 27), c[1])
    I.poly([(40, 24), (60, 24), (60, 36), (40, 36)], c[1])
    I.line([(60, 26), (74, 30), (74, 52)], c[1], 4)
    I.line(ell(30, 22, 8, 8), c[1], 3, INK, 1.4)
    snow(I, INK, cx=50, cy=60, R=15, w=2.6)
    L.append(I)
    # 4 pistolet Tesla : pistolet et eclair
    I = Icon()
    pistol(I, c[2], dx=-12, dy=4, s=0.86)
    I.poly(tr(BOLT, 0.5, dx=32, dy=-16, rot=-70), c[2], INK, 2.0)
    I.line(ell(26, 50, 0.1, 0.1), INK, 0.1, None)
    L.append(I)
    # 5 satellite Tesla : satellite et eclair qui tombe
    I = Icon()
    rot = -24
    I.poly(tr([(40, 22), (60, 22), (60, 40), (40, 40)], rot=rot, cy=31), PALE)
    I.poly(tr([(10, 25), (36, 25), (36, 37), (10, 37)], rot=rot, cy=31), PALE)
    I.poly(tr([(64, 25), (90, 25), (90, 37), (64, 37)], rot=rot, cy=31), PALE)
    for x in (19, 27, 73, 81):
        I.line(tr([(x, 26), (x, 36)], rot=rot, cy=31), INK, 1.8, None)
    I.poly(tr(BOLT, 0.62, dx=2, dy=24), c[2], INK, 2.2)
    L.append(I)
    # 6 canon a eau : lance et jet
    I = Icon()
    I.poly([(8, 44), (40, 40), (52, 34), (56, 62), (40, 58), (8, 56)], c[3])
    I.poly([(18, 56), (28, 56), (26, 76), (16, 76)], c[3])
    I.line([(14, 50), (44, 50)], INK, 2.4, None)
    for (y0, y1) in ((36, 22), (48, 48), (60, 74)):
        I.line([(62, y0), (90, y1)], c[3], 4.6)
    for (x, y) in ((92, 34), (80, 62), (94, 60)):
        I.poly(tr(DROP, 0.16, dx=x - 50, dy=y - 50), WH, INK, 1.2)
    L.append(I)
    # 7 bombe a vortex : spirale et noyau
    I = Icon()
    I.line([(50 + (10 + 24 * t) * math.cos(t * 11.5), 50 + (10 + 24 * t) * math.sin(t * 11.5)) for t in np.linspace(0, 1, 60)], c[3], 6)
    I.circle(50, 50, 9, c[3])
    I.circle(50, 50, 3.4, INK, None)
    L.append(I)
    # 8 dynamite : trois batons, meche et etincelle
    I = Icon()
    for x in (26, 42, 58):
        I.poly([(x, 36), (x + 15, 36), (x + 15, 86), (x, 86)], c[4])
    I.poly([(22, 54), (77, 54), (77, 66), (22, 66)], INK, None)
    I.poly([(24, 56), (75, 56), (75, 64), (24, 64)], c[4], None)
    I.line([(50, 36), (52, 24), (62, 18), (72, 20)], c[4], 3.2)
    I.poly(star(78, 16, 11, 4, n=5), WH, INK, 1.6)
    L.append(I)
    # 9 mines orbitales : orbite et trois mines a pointes
    I = Icon()
    I.line(ell(50, 50, 27, 27), WH, 1.8, None)
    for a in (270, 30, 150):
        x, y = 50 + 27 * math.cos(math.radians(a)), 50 + 27 * math.sin(math.radians(a))
        I.poly(mine_pts(x, y, 9.5, n=8, spike=0.5), c[4])
        I.circle(x, y, 3, INK, None)
    L.append(I)
    # 10 tourelle automatique : trepied, caisson, canon
    I = Icon()
    I.line([(46, 60), (26, 88)], c[5], 5)
    I.line([(46, 60), (66, 88)], c[5], 5)
    I.line([(46, 60), (46, 86)], c[5], 5)
    I.poly([(26, 34), (62, 34), (66, 46), (62, 60), (26, 60)], c[5])
    I.line([(64, 42), (92, 42)], c[5], 5)
    I.line([(64, 52), (88, 52)], c[5], 5)
    I.circle(40, 47, 6, INK, None)
    I.circle(40, 47, 2.4, WH, None)
    I.poly([(28, 26), (44, 26), (44, 34), (28, 34)], c[5])
    L.append(I)
    # 11 lance-gaz : nuage toxique a visage
    I = Icon()
    for (x, y, r) in ((36, 54, 15), (56, 44, 19), (68, 58, 13), (48, 66, 15)):
        I.circle(x, y, r, c[5])
    for (x, y, r) in ((36, 54, 12.4), (56, 44, 16.4), (68, 58, 10.4), (48, 66, 12.4)):
        I.circle(x, y, r, c[5], None)
    I.circle(47, 51, 4.5, INK, None); I.circle(61, 51, 4.5, INK, None); I.line([(46, 64), (62, 64)], INK, 2.4, None)
    L.append(I)
    # 12 sniper laser : long fusil a lunette et trait de visee
    I = Icon()
    longgun(I, c[6], pump=False, scope=True, dx=-8, dy=10, s=1.0, barrel=90)
    I.line(ell(84, 24, 8, 8), WH, 2.6, INK, 1.2)
    I.line([(84, 12), (84, 36)], WH, 2, None)
    I.line([(72, 24), (96, 24)], WH, 2, None)
    L.append(I)
    # 13 bouclier energetique
    I = Icon()
    I.poly(SHIELD, c[6])
    I.poly(tr(SHIELD, 0.72), INK, None)
    I.poly(tr(SHIELD, 0.56), c[6], None)
    I.poly(tr(BOLT, 0.42, dy=0), INK, None)
    L.append(I)
    # 14 pistolet plasma : pistolet et boule de plasma
    I = Icon()
    pistol(I, c[7], dx=-12, dy=6, s=0.86)
    I.circle(82, 30, 9, c[7])
    I.circle(82, 30, 3.2, INK, None)
    for a in (20, 110, 200, 290):
        ca, sa = math.cos(math.radians(a)), math.sin(math.radians(a))
        I.line([(82 + 12.5 * ca, 30 + 12.5 * sa), (82 + 16 * ca, 30 + 16 * sa)], WH, 2.2, None)
    L.append(I)
    # 15 canon a gravite : astre et anneau
    I = Icon()
    I.line(ell(50, 50, 33, 10, 180, 360, rot=-20), c[7], 4)
    I.circle(50, 50, 16, (8, 6, 14), c[7], 2.2); I.line(ell(50, 50, 33, 10, 0, 180, rot=-20), c[7], 4)
    for (x, y) in ((24, 26), (78, 70), (74, 24)):
        I.poly(star(x, y, 5, 1.5), WH, None)
    L.append(I)
    # 16 bombardement napalm : bombe a ailettes et flammes
    I = Icon()
    I.poly(tr([(42, 30), (50, 20), (58, 30), (58, 56), (50, 66), (42, 56)], rot=24, dx=2, dy=-8), c[0])
    I.poly(tr([(40, 20), (60, 20), (56, 30), (44, 30)], rot=24, dx=-6, dy=-22), c[0])
    I.poly(tr(FLAME, 0.46, dx=-22, dy=24), c[0])
    I.poly(tr(FLAME, 0.56, dx=4, dy=22), c[0])
    I.poly(tr(FLAME, 0.42, dx=28, dy=26), c[0])
    L.append(I)
    # 17 tempete cryogenique
    I = Icon(); I.line(ell(50, 50, 33, 33, 200, 430), c[3], 5); snow(I, c[1], R=22, w=4.4); L.append(I)
    # 18 bombe a antimatiere : bombe ronde, meche, anneau
    I = Icon()
    I.line(ell(50, 54, 36, 11, 180, 360, rot=-16), c[5], 3.4)
    I.circle(50, 54, 21, c[5])
    I.circle(50, 54, 12, (6, 4, 10), None)
    I.circle(50, 54, 5, WH, None)
    I.line(ell(50, 54, 36, 11, 0, 180, rot=-16), c[5], 3.4)
    I.poly([(44, 26), (56, 26), (56, 34), (44, 34)], c[5])
    I.line([(50, 26), (54, 16), (64, 12)], c[5], 3)
    I.poly(star(70, 11, 8, 3, n=5), WH, INK, 1.4)
    L.append(I)
    # 19 frappe orbitale : satellite, faisceau, impact
    I = Icon()
    I.poly([(42, 6), (58, 6), (58, 20), (42, 20)], PALE)
    I.poly([(18, 9), (38, 9), (38, 17), (18, 17)], PALE)
    I.poly([(62, 9), (82, 9), (82, 17), (62, 17)], PALE)
    I.poly([(45, 24), (55, 24), (60, 76), (40, 76)], c[6])
    I.line([(50, 30), (50, 70)], INK, 2.2, None)
    I.poly(star(50, 80, 26, 8, n=6, rot=-90), c[6])
    I.circle(50, 80, 5, INK, None)
    L.append(I)
    # 20 railgun : deux rails, culasse, arc
    I = Icon()
    I.poly([(8, 44), (30, 38), (40, 38), (40, 64), (30, 64), (10, 60)], c[2])
    I.line([(40, 43), (90, 43)], c[2], 5.5)
    I.line([(40, 59), (90, 59)], c[2], 5.5)
    for x in (52, 66, 80):
        I.line([(x, 41), (x, 61)], c[2], 2.6, INK, 1.2)
    I.poly([(22, 64), (32, 64), (29, 82), (19, 82)], c[2])
    I.poly(tr(BOLT, 0.4, dx=24, dy=-28, rot=-70), WH, INK, 1.6)
    I.line([(16, 51), (32, 51)], INK, 2.4, None)
    L.append(I)
    # 21 tourelles cryo : tourelle et flocon
    I = Icon()
    I.line([(40, 66), (24, 88)], c[1], 5)
    I.line([(40, 66), (56, 88)], c[1], 5)
    I.poly([(22, 44), (54, 44), (58, 54), (54, 66), (22, 66)], c[1])
    I.line([(56, 50), (82, 50)], c[1], 5)
    I.line([(56, 60), (78, 60)], c[1], 5)
    I.circle(36, 55, 5, INK, None)
    snow(I, c[1], cx=70, cy=24, R=15, w=3.4)
    L.append(I)
    for i, I in enumerate(L):
        I.save('sp%d' % i, seed=i)

    # rayon du canon a plasma
    I = Icon()
    I.poly([(8, 40), (34, 36), (44, 40), (44, 60), (34, 64), (8, 60)], WH)
    I.poly([(18, 60), (28, 60), (26, 78), (16, 78)], WH)
    I.line([(14, 50), (38, 50)], INK, 2.4, None)
    I.line([(50, 50), (94, 50)], WH, 9)
    I.line([(52, 50), (92, 50)], INK, 2.4, None)
    for (y0, y1) in ((38, 28), (62, 72)):
        I.line([(52, y0), (72, y1)], WH, 2.6, INK, 1.2)
    I.save('ray', seed=31)
    # drone
    I = Icon(); drone_shape(I, WH); I.save('drone', seed=32)

    # munitions : explosif, chimique, laser, plasma
    I = Icon()
    I.poly(star(50, 50, 42, 20, n=9, rot=-80), c[4]); I.poly(star(50, 50, 22, 10, n=7, rot=-60), INK, None); I.circle(50, 50, 6, WH, None)
    I.save('el4', seed=64)
    I = Icon()
    I.poly([(40, 10), (60, 10), (60, 34), (82, 74), (74, 90), (26, 90), (18, 74), (40, 34)], c[5])
    I.poly([(36, 6), (64, 6), (64, 14), (36, 14)], c[5])
    I.line([(31, 62), (69, 62)], INK, 3, None)
    for (x, y, r) in ((42, 74, 4), (56, 80, 3), (58, 70, 2.4)):
        I.circle(x, y, r, INK, None)
    I.save('el5', seed=65)
    I = Icon()
    I.line(ell(50, 50, 30, 30), c[6], 5)
    for a in (0, 90, 180, 270):
        ca, sa = math.cos(math.radians(a)), math.sin(math.radians(a))
        I.line([(50 + 18 * ca, 50 + 18 * sa), (50 + 42 * ca, 50 + 42 * sa)], c[6], 5)
    I.circle(50, 50, 6.5, c[6])
    I.save('el6', seed=66)
    I = Icon()
    for r in (0, 60, 120):
        I.line(ell(50, 50, 40, 14, rot=r), c[7], 3.6, INK, 1.6)
    I.circle(50, 50, 10, c[7]); I.circle(50, 50, 3.6, INK, None)
    I.save('el7', seed=67)

    # casque (bouton Persos, joueurs du salon)
    I = Icon()
    I.poly(ell(50, 56, 38, 40, 180, 360) + [(88, 62), (12, 62)], (120, 150, 110))
    I.poly([(8, 60), (92, 60), (94, 72), (6, 72)], (120, 150, 110))
    I.line([(22, 52), (78, 52)], INK, 2.6, None)
    I.line([(30, 72), (34, 86), (50, 90), (66, 86), (70, 72)], (120, 150, 110), 3.4)
    I.poly(star(50, 36, 9, 3.6, n=5), INK, None)
    I.save('ui_hat', seed=5)


# ---------------------------------------------------------------- sprites d'effets (blancs, teintes par le jeu)

W = (255, 255, 255, 255)
K = (16, 16, 20, 255)
MID = (150, 150, 150, 255)


def P(d, pts, s, fill=W):
    d.polygon([(x * s, y * s) for x, y in pts], fill=fill)


def Ln(d, pts, s, w, fill=W):
    q = [(x * s, y * s) for x, y in pts]
    d.line(q, fill=fill, width=max(1, int(w * s)), joint='curve')
    r = w * s / 2
    for (x, y) in (q[0], q[-1]):
        d.ellipse([x - r, y - r, x + r, y + r], fill=fill)


def C(d, x, y, r, s, fill=W):
    d.ellipse([(x - r) * s, (y - r) * s, (x + r) * s, (y + r) * s], fill=fill)


def fx():
    save = lambda im, name: im.save(os.path.join(FX, name + '.png'))
    # balle : ogive vers la droite, teintee par le jeu
    im, d, s = sprite(64)
    P(d, [(6, 24), (38, 22), (52, 26), (60, 32), (52, 38), (38, 42), (6, 40)], s)
    save(down(im).crop((0, 16, 64, 48)), 'bullet')
    # roquette : corps clair, ogive, ailettes (couleurs fixes)
    im, d, s = sprite(96)
    P(d, [(6, 22), (26, 34), (26, 62), (6, 74), (14, 48)], s, K)
    P(d, [(20, 32), (66, 32), (88, 48), (66, 64), (20, 64)], s, K)
    P(d, [(10, 30), (24, 38), (24, 58), (10, 66), (16, 48)], s, (200, 70, 60, 255))
    P(d, [(24, 37), (64, 37), (64, 59), (24, 59)], s, (226, 226, 220, 255))
    P(d, [(64, 37), (82, 48), (64, 59)], s, (224, 84, 84, 255))
    P(d, [(40, 37), (46, 37), (46, 59), (40, 59)], s, (90, 96, 100, 255))
    save(down(im).crop((0, 16, 96, 80)), 'rocket')
    # obus de mortier, pointe vers le bas
    im, d, s = sprite(64)
    P(d, [(20, 4), (44, 4), (40, 14), (24, 14)], s, K)
    P(d, [(18, 14), (46, 14), (48, 40), (32, 62), (16, 40)], s, K)
    P(d, [(23, 7), (41, 7), (38, 13), (26, 13)], s, (150, 156, 150, 255))
    P(d, [(22, 17), (42, 17), (44, 39), (32, 56), (20, 39)], s, (90, 110, 84, 255))
    P(d, [(22, 24), (42, 24), (43, 30), (21, 30)], s, (232, 184, 74, 255))
    save(down(im), 'shell')
    # mine a pointes (blanche, teintee)
    im, d, s = sprite(96)
    P(d, mine_pts(48, 48, 28, n=8, spike=0.5), s)
    C(d, 48, 48, 29, s)
    C(d, 48, 48, 12, s, MID)
    C(d, 48, 48, 6, s, W)
    save(down(im, wobble=0.6, seed=3), 'mine')
    # drone vu de dessus (blanc, teinte)
    im, d, s = sprite(96)
    for (x, y) in ((20, 22), (76, 22), (20, 74), (76, 74)):
        Ln(d, [(48, 48), (x, y)], s, 7)
    for (x, y) in ((20, 22), (76, 22), (20, 74), (76, 74)):
        C(d, x, y, 17, s, (255, 255, 255, 120))
        C(d, x, y, 5, s)
    P(d, [(34, 36), (62, 36), (70, 48), (62, 60), (34, 60), (26, 48)], s)
    C(d, 48, 48, 7, s, MID)
    save(down(im), 'drone')
    # tourelle : trepied, caisson, deux canons vers la droite (blanche, teintee)
    im, d, s = sprite(96)
    for x in (22, 46, 70):
        Ln(d, [(46, 58), (x, 88)], s, 6)
    P(d, [(18, 26), (58, 26), (64, 40), (58, 58), (18, 58)], s)
    Ln(d, [(60, 36), (90, 36)], s, 6)
    Ln(d, [(60, 48), (86, 48)], s, 6)
    P(d, [(24, 16), (44, 16), (44, 26), (24, 26)], s)
    C(d, 36, 42, 8, s, MID)
    save(down(im, wobble=0.5, seed=4), 'turret')
    # flamme de bouche : eclat allonge vers la droite
    im, d, s = sprite(96)
    P(d, [(4, 48), (22, 34), (40, 40), (58, 22), (60, 40), (92, 48), (60, 56), (58, 74), (40, 56), (22, 62)], s)
    save(down(im, wobble=0.8, seed=5), 'muzzle')
    # mire de visee (remplace le cercle magique des menus, du sanctuaire et des fusions)
    im, d, s = sprite(512, 2)
    for (r, w) in ((238, 7), (214, 3), (150, 4), (56, 4)):
        Ln(d, [(256 + r * math.cos(2 * math.pi * i / 120), 256 + r * math.sin(2 * math.pi * i / 120)) for i in range(121)], s, w)
    for k in range(72):
        a = k * 2 * math.pi / 72
        r0 = 196 if k % 6 == 0 else 206
        Ln(d, [(256 + r0 * math.cos(a), 256 + r0 * math.sin(a)), (256 + 214 * math.cos(a), 256 + 214 * math.sin(a))], s, 4 if k % 6 == 0 else 2.5)
    for k in range(4):
        a = k * math.pi / 2
        Ln(d, [(256 + 84 * math.cos(a), 256 + 84 * math.sin(a)), (256 + 250 * math.cos(a), 256 + 250 * math.sin(a))], s, 4)
        Ln(d, [(256 + 14 * math.cos(a), 256 + 14 * math.sin(a)), (256 + 40 * math.cos(a), 256 + 40 * math.sin(a))], s, 3.5)
        b = a + math.pi / 4
        P(d, [(256 + 150 * math.cos(b), 256 + 150 * math.sin(b)), (256 + 174 * math.cos(b - 0.07), 256 + 174 * math.sin(b - 0.07)),
              (256 + 174 * math.cos(b + 0.07), 256 + 174 * math.sin(b + 0.07))], s)
    C(d, 256, 256, 6, s)
    save(down(im, 2, wobble=1.2, seed=60), 'circle')
    print('fx armes ok')


if __name__ == '__main__':
    icons(); fx()
    print('armes ok')
