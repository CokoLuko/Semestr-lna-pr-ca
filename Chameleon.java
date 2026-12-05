
/**
 * Write a description of class Chameleon here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Chameleon extends Zviera implements Teplomilne, TrojrozmernePohybujuceSa
{
    private double denna_davka;
    private double potrebna_plocha = 0.25; // v m2
    private double minimalna_vyska_teraria = 1; // v m
    // bežná hmotnosť samica 100g, samec 200g

    private boolean obdobie_parenia = false; // rozlišuje len u samíc, samec vždy true

    public Chameleon(String meno, int vek, double hmostnost, boolean pohlavie) {
        super(meno, vek, hmostnost, false, pohlavie);
        this.obdobie_parenia = !getPohlavie() ? true : false;
        setDennaDavka();
        Aplikacia.info("Bolo vytvorené zviera menom " + getMeno() + " druhu " + druh() + ".");
    }

    public Chameleon() {
        this("Plaz", 4, 0.1, false);
    }

    public boolean getObdobieParenia() {
        return this.obdobie_parenia;
    }

    public boolean zmenaStavuObdobiaParenia() {
        this.obdobie_parenia = !this.obdobie_parenia;
        return getObdobieParenia();
    }

    public String druh() {
        return "Chameleón jemenský (Chamaeleo calyptratus)";
    }

    public Potrava potrava() {
        return Potrava.HMYZ;
    }

    public double dennaDavka() {
        return this.denna_davka;
    }

    public double potrebnaPlocha() {
        return this.potrebna_plocha;
    }

    public double mnimalnaVyskaTeraria() {
        return this.minimalna_vyska_teraria;
    }

    public double potrebnyObjem() {
        return potrebnaPlocha() * mnimalnaVyskaTeraria();
    }

    public double minimalnaPozadovanaTeplota() {
        return 23; // v °C
    }

    public void setDennaDavka() {
        this.denna_davka = getVek() < 3 ? 14 : 7;
        Aplikacia.info("Denné naklady na " + menoADruh() + " sú " + Double.toString(this.denna_davka));
    }

    public VybehTypy kdePatrim() {
        return VybehTypy.TERARIUM;
    }

    @Override

    public String toString() {
        String text = super.toString();
        text += "Minimálna výška teraria: " + Double.toString(mnimalnaVyskaTeraria()) + " m" + Aplikacia.enter;
        text += "Minimálny objem teraria (na ks): " + " m3" + Double.toString(potrebnyObjem()) + Aplikacia.enter;
        text += "V období parenia: " + (getObdobieParenia() ? "áno" : "nie") + Aplikacia.enter;
        return text;
    }
}