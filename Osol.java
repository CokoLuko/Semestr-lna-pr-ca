
/**
 * Write a description of class Osol here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Osol extends Zviera implements Spolocenske
{
    private double denna_davka;
    private double potrebna_plocha = 2000; // v m2
    // bežná hmotnsoť 250 kg

    private double konske_sily; // v konstkých silách

    public Osol(String meno, int vek, double hmostnost, boolean pohlavie) {
        super(meno, vek, hmostnost, false, pohlavie);
        this.konske_sily = hmostnost/250 * 0.3;
        setDennaDavka();
    }

    // pridať konštruktor na potomka

    public Osol() { // zmazat
        this("Oslík", 12, 250, false);
    }

    public double getKonskeSily() {
        return this.konske_sily;
    }

    public boolean setKonskeSily(double sila) {
        if (sila > 0) {
            this.konske_sily = sila;
            return true;
        }
        return false;
    }

    public String druh() {
        return "Osol (lat. asinus)";
    }

    public Potrava potrava() {
        return Potrava.SENO;
    }

    public double dennaDavka() {
        return this.denna_davka;
    }

    public double potrebnaPlocha() {
        return this.potrebna_plocha;
    }

    public void setDennaDavka() {
        this.denna_davka = getHmotnost() * 0.1;
        Aplikacia.info("Denné naklady na " + menoADruh() + " sú " + Double.toString(this.denna_davka));
    }

    public VybehTypy kdePatrim() {
        return VybehTypy.OHRADA;
    }

    @Override

    public String toString() {
        String text = super.toString();
        text += "Konské sily: " + Double.toString(getKonskeSily()) + Aplikacia.enter;
        return text;
    }
}