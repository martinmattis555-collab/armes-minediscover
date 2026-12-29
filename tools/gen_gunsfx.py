"""Bruits d'armes d'Armes MineDiscover : remplace les sons de magie de gen_sfx.py (assets/snd/*.ogg et pc/snd/*.wav).

A lancer apres gen_sfx.py. Les noms de fichiers restent ceux du jeu (arcane = pistolet plasma, fire = roquette,
ice = fusil cryo, shadow = tourelle et gaz, light = tir laser, quake = dynamite, levelup et le reste inchanges).
"""
import os, subprocess
import numpy as np
import gen_sfx as G
from gen_sfx import t_, env, sine, sweep, noise, filt, mix, at, verb, norm, bell, SR

PC = os.path.join(os.path.dirname(__file__), '..', 'pc', 'snd')


def shot(d=0.2, thump=140, lo=400, hi=6000, tail=0.25):
    """Coup de feu : claquement de bruit tres court, coup grave, petite queue de reverberation."""
    crack = filt(noise(d), 'band', [lo, hi]) * env(d, 0.001, 10)
    body = sweep(thump * 2.2, thump * 0.45, d * 0.7, 0.5) * env(d * 0.7, 0.001, 6)
    click = filt(noise(0.012), 'high', 3500) * env(0.012, 0.0005, 3)
    return verb(mix(crack, 0.9 * body, 0.6 * click), tail, 0.22)


def main():
    S = {}
    # pistolet plasma : coup sec et court, avec une pointe aigue qui descend
    S['arcane'] = mix(shot(0.11, 190, 700, 7000, 0.12), 0.35 * sweep(2400, 700, 0.07, 0.6) * env(0.07, 0.001, 6))
    # lance-roquettes : souffle du depart puis sifflement
    S['fire'] = mix(shot(0.16, 110, 250, 3000, 0.2), 0.7 * at(filt(noise(0.4), 'band', [500, 2600]) * env(0.4, 0.04, 4), 0.03),
                    0.3 * at(sweep(900, 300, 0.35) * env(0.35, 0.05, 4), 0.03))
    # fusil a pompe cryo : detonation large puis tintement de glace
    S['ice'] = mix(shot(0.24, 95, 200, 5000, 0.3), 0.3 * at(bell(2600, 0.22, 2.5, 6), 0.05), 0.2 * at(bell(3400, 0.18, 2.0, 7), 0.09))
    # tourelle / gaz : declic mecanique et chuintement
    S['shadow'] = mix(0.8 * shot(0.08, 240, 900, 5000, 0.1), 0.6 * at(filt(noise(0.4), 'band', [1500, 6000]) * env(0.4, 0.1, 4), 0.05),
                      0.4 * at(sine(180, 0.05) * env(0.05, 0.002, 4), 0.02))
    # tir laser : note aigue qui chute, avec un leger claquement
    S['light'] = verb(mix(sweep(3200, 500, 0.22, 0.45) * env(0.22, 0.002, 5), 0.5 * sweep(3230, 520, 0.22, 0.45) * env(0.22, 0.002, 5),
                          0.35 * filt(noise(0.05), 'high', 4000) * env(0.05, 0.001, 6)), 0.3, 0.3)
    # dynamite : grosse explosion grave
    S['quake'] = verb(mix(sweep(120, 30, 0.7, 0.5) * env(0.7, 0.003, 4.5), 0.9 * filt(noise(0.6), 'low', 900) * env(0.6, 0.002, 5),
                          0.5 * filt(noise(0.1), 'band', [800, 4000]) * env(0.1, 0.001, 8)), 0.5, 0.3)
    os.makedirs(PC, exist_ok=True)
    for k, v in S.items():
        G.write(k, norm(v))
        subprocess.run(['ffmpeg', '-y', '-loglevel', 'error', '-i', os.path.join(G.OUT, k + '.ogg'), '-ar', '44100', '-ac', '1', '-c:a', 'pcm_s16le',
                        os.path.join(PC, k + '.wav')], check=True)
    print('sons armes ok', len(S))


if __name__ == '__main__':
    main()
