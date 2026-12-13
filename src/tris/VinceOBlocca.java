// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27

package tris;

import java.util.ArrayList;
import java.util.List;
import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> mosse = new ArrayList<>();

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            mosse.add(new Mossa(rg, cg, r, c));
                        }
                    }
                }
            }
        }

        Segno turno = partita.getTurno();

        for (Mossa m : mosse) {
            if (vincePartita(partita, m, turno)) {
                return m;
            }
        }

        for (Mossa m : mosse) {
            if (vinceTris(partita, m, turno)) {
                return m;
            }
        }

        for (Mossa m : mosse) {
            if (vinceTris(partita, m, turno.altro())) {
                return m;
            }
        }

        return mosse.get(0);
    }

    private boolean vinceTris(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> piccola = new Griglia<>(3, 3);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(
                    m.rigaGrande(), m.colonnaGrande(), r, c
                );

                if (s != null) {
                    piccola.metti(r, c, s);
                }
            }
        }

        piccola.metti(m.riga(), m.colonna(), segno);

        return piccola.tris() == segno;
    }

    private boolean vincePartita(UltimateTris partita, Mossa m, Segno segno) {
        if (!vinceTris(partita, m, segno)) {
            return false;
        }

        Griglia<Segno> grande = new Griglia<>(3, 3);

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno s = partita.getVincitore(rg, cg);

                if (s != null) {
                    grande.metti(rg, cg, s);
                }
            }
        }

        grande.metti(m.rigaGrande(), m.colonnaGrande(), segno);

        return grande.tris() == segno;
    }
}
