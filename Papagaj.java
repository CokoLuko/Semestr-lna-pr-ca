
/**
 * Write a description of class Papagaj here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Papagaj extends Zviera implements Teplomilne, Lietajuce, Spolocenske, trojrozmernePohybujuceSa
{
    private double denna_davka;
    private double potrebna_plocha = 4; // v m2
    private double minimalna_vyska_voliery = 2; // v m
    //bežná hmotsnoť 150 g

    private PapagajFarby farba;

    public Papagaj(String meno, int vek, double hmostnost, boolean pohlavie, PapagajFarby farba) {
        super(meno, vek, hmostnost, false, pohlavie);
        this.farba = farba;
        setDennaDavka();
        Aplikacia.info("Bolo vytvorené zviera menom " + getMeno() + " druhu " + druh() + ".");
    }

    public Papagaj() { // zmazať
        this("Idilka", 2, 0.15, true, PapagajFarby.ZELENA);
    }
    
    private PapagajFarby getFarba() {
        return this.farba;
    }

    public String druh() {
        return "Alexander malý (lat. Psittacula krameri)";
    }

    public Potrava potrava() {
        return Potrava.ZRNO;
    }

    public double dennaDavka() {
        return this.denna_davka;
    }

    public double potrebnaPlocha() {
        return this.potrebna_plocha;
    }

    public double minimalnaVyskaVoliery() {
        return this.minimalna_vyska_voliery;
    }

    public double potrebnyObjem() {
        return potrebnaPlocha() * minimalnaVyskaVoliery();
    }

    public double minimalnaPozadovanaTeplota() {
        return 10; // v °C
    }

    public void setDennaDavka() {
        this.denna_davka = getHmotnost() * 0.02;
        Aplikacia.info("Denné naklady na " + menoADruh() + " sú " + Double.toString(this.denna_davka));
    }

    public VybehTypy kdePatrim() {
        return VybehTypy.VOLIERA;
    }

    @Override

    public String toString() {
        String text = super.toString();
        text += "Minimálna výška voliery: " + Double.toString(minimalnaVyskaVoliery()) + " m" + Aplikacia.enter;
        text += "Minimálny objem voliery (na ks): " + " m3" + Double.toString(potrebnyObjem()) + Aplikacia.enter;
        text += "Farba peria: " + getFarba().getNazov() + " dB" + Aplikacia.enter;
        return text;
    }
}