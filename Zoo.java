
/**
 * Write a description of class Zoo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Zoo
{
    private String nazov = "Zoo sv. Františka z Assisi";
    private Zviera [] poleZvierat;
    private Vybeh [] poleVybehov;

    public Zoo() {
        // Hľa, ZOO :O
        Aplikacia.info("Práve bola založená " + nazov + ".");

        this.poleZvierat = new Zviera[0];
        this.poleVybehov = new Vybeh[0];
    }

    public Zviera [] getZvierata() {
        return this.poleZvierat;
    }

    public Vybeh [] getPoleVybehov() {
        return this.poleVybehov;
    }

    public boolean pridatVybeh(Vybeh vybeh) {
        // dalo by sa pridať či už neobsahuje ZOO tento výbeh
        Vybeh [] vybehy = new Vybeh[this.poleVybehov.length];
        if (jePrazdna()) {
            vybehy = new Vybeh[1];
            vybehy[0] = vybeh;
        } else {
            vybehy = new Vybeh[this.poleVybehov.length + 1];
            for (int i = 0; i < vybehy.length; i++) {
                vybehy[i] = this.poleVybehov[i];
            }
            vybehy[vybehy.length-1] = vybeh;
        }
        this.poleVybehov = vybehy;
        Aplikacia.info("Výbeh " + vybeh.nazovATyp() + " bol pridaný do ZOO.");
        aktualizaciaStavov();
        return true;
    }

    public boolean jePrazdna() {
        if (this.poleVybehov == null || this.poleVybehov.length == 0) {
            return true;
        }
        return false;
    }

    private void aktualizaciaStavov() {
        int pocetZvierat = 0;
        for (Vybeh vybeh : this.poleVybehov) {
            pocetZvierat += vybeh.pocetZvieratVoVybehu();
        }
        Zviera [] novePoleZvierat = new Zviera[pocetZvierat];
        int i = 0;
        for (Vybeh vybeh : this.poleVybehov) {
            for (Zviera zviera : vybeh.getPoleZvierat()) {
                novePoleZvierat[i] = zviera;
                i++;
            }
        }
        Aplikacia.info("V zoo prebehla aktualizacia stavov zvierat.");
    }
}