
/**
 * Write a description of class Delfin here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Delfin extends Zviera implements Spolocenske, TrojrozmernePohybujuceSa
{
    private double denna_davka;
    private double potrebna_plocha = 275; // v m2
    private double minimalna_hlbka_vody = 3.5; // v m
    // bežná hmotnosť samica 200 kg, samec 250 kg

    private double hlasitost_hvizdania; // v dB

    public Delfin(String meno, int vek, double hmostnost, boolean pohlavie) {
        super(meno, vek, hmostnost, true, pohlavie);
        hlasitost_hvizdania = vek > 15 ? (1 - (vek/15 - 1)) * 150 : vek/15 * 150;
        setDennaDavka();
        Aplikacia.info("Bolo vytvorené zviera menom " + getMeno() + " druhu " + druh() + ".");
    }

    public Delfin() { // zmanat
        this("Žubrienka", 3, 200, true);
    }

    public double getHlasitostHvizdania() {
        return this.hlasitost_hvizdania;
    }

    public boolean setHlasitostHvizdania(int dB) {
        if (dB > 0) {
            this.hlasitost_hvizdania = dB;
            return true;
        }
        return false;
    }

    public String druh() {
        return "delfín skákavý (lat. Tursiops truncatus)";
    }

    public Potrava potrava() {
        return Potrava.MASO;
    }

    public double dennaDavka() {
        return this.denna_davka;
    }

    public double potrebnaPlocha() {
        return this.potrebna_plocha;
    }

    public double minimalnaHlbkaVody() {
        return this.minimalna_hlbka_vody;
    }

    public double potrebnyObjem() {
        return potrebnaPlocha() * minimalnaHlbkaVody();
    }

    public void setDennaDavka() {
        this.denna_davka = (getPohlavie() || getVek() < 5 ? 0.075 : 0.05) * getHmotnost();
        Aplikacia.info("Denné naklady na " + menoADruh() + " sú " + Double.toString(this.denna_davka));
    }

    public VybehTypy kdePatrim() {
        return VybehTypy.AKVARIUM;
    }

    @Override

    public String toString() {
        String text = super.toString();
        text += "Minimálna hĺbka vody: " + Double.toString(minimalnaHlbkaVody()) + " m" + Aplikacia.enter;
        text += "Minimálny objem vody (na ks): " + " m3" + Double.toString(potrebnyObjem()) + Aplikacia.enter;
        text += "Hlasitosť hvizdania: " + Double.toString(getHlasitostHvizdania()) + " dB" + Aplikacia.enter;
        return text;
    }
}