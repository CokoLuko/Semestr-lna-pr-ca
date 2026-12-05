import java.util.concurrent.ThreadLocalRandom;

/**
 * Write a description of class Zviera here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Zviera
{
    private static int auto_id = 0;

    private int id;
    private String meno;
    private int vek;
    private double hmotnost;
    private boolean pohlavie; // 0 - samec / 1 - samica

    protected boolean masozravec;

    public Zviera(String meno, int vek, double hmostnost, boolean masozravec, boolean pohlavie) {
        this.id = auto_id;
        auto_id++;

        this.meno = meno;
        this.vek = vek < 0 ? 0 : vek;
        this.hmotnost = hmostnost < 0 ? 1 : hmostnost;
        this.masozravec = masozravec;
        this.pohlavie = pohlavie;
    }

    // public Zviera(String meno) {
    //     this(meno, ThreadLocalRandom.current().nextInt(0, 100), ThreadLocalRandom.current().nextInt(0, 200));
    // }

    // public Zviera() {
    //     this(MENA[ThreadLocalRandom.current().nextInt(0, MENA.length)], ThreadLocalRandom.current().nextInt(0, 100), ThreadLocalRandom.current().nextInt(0, 200));
    // }

    public int getId() {
        return this.id;
    }

    public String getMeno() {
        return this.meno;
    }

    public boolean setMeno(String meno) {
        if (this.meno == null || this.meno == "") {
            return false;
        }
        String stare = this.meno;
        this.meno = meno;
        Aplikacia.info("Zviera " + stare + " je premenované na " + this.meno);
        return true;
    }

    public int getVek() {
        return this.vek;
    }

    public boolean setVek(int vek) {
        if (vek >= 0) {
            this.vek = vek;
            return true;
        }
        return false;
    }

    public double getHmotnost() {
        return this.hmotnost;
    }

    public boolean setHmotnost(double hmotnost) {
        if (hmotnost > 0) {
            this.hmotnost = hmotnost;
            setDennaDavka();
            return true;
        }
        return false;
    }

    public boolean getPohlavie() {
        return this.pohlavie;
    } 

    public abstract String druh();
    public abstract Potrava potrava();
    public abstract double dennaDavka();
    public abstract double potrebnaPlocha();
    public abstract VybehTypy kdePatrim();

    public abstract void setDennaDavka();

    public double denneNaklady() {
        Potrava potrava = potrava();
        return dennaDavka() * potrava.getCena();
    }

    public boolean jeMasozravec() {
        return this.masozravec;
    }

    public String menoADruh() {
        return getMeno() + "[ " + druh() + "]";
    }

    public String toString() {
        String text = "INFO O ZVIERATI:" + Aplikacia.enter;
        text += "Meno: " + getMeno() + Aplikacia.enter;
        text += "ID: " + getId() + Aplikacia.enter;
        text += "Vek: " + getVek() + Aplikacia.roky(getVek()) + Aplikacia.enter;
        text += "Hmotnosť: " + getHmotnost() + " kg" + Aplikacia.enter;
        text += "Denná dávka: " + dennaDavka() + " kg" + Aplikacia.enter;
        text += "Mäsožravec: " + (jeMasozravec() ? "áno" : "nie") + Aplikacia.enter;
        text += "Potrava: " + potrava().getNazov() + Aplikacia.enter;
        text += "Potrebná plocha (na ks): " + potrebnaPlocha() + " m2" + Aplikacia.enter;
        return text;
    }
}