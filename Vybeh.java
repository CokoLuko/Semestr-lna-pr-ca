
/**
 * Write a description of class Vybeh here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vybeh
{
    private static int auto_id = 0;

    private int id;
    private String nazov;
    private VybehTypy typ_vybehu;
    private double plocha;
    private double vyska;
    private double denne_naklady;

    private Zviera [] poleZvierat;

    public Vybeh(String nazov, VybehTypy typ, double plocha, double vyska) {
        this.id = auto_id;
        auto_id++;

        this.nazov = nazov;
        this.typ_vybehu = typ;
        this.plocha = plocha < 0 ? 1 : plocha;
        this.vyska = vyska < 0 ? 1 : vyska;
        this.denne_naklady = (typ_vybehu == VybehTypy.OHRADA ? plocha : plocha*vyska)/(typ_vybehu == VybehTypy.OHRADA ? 100 : 100) * typ_vybehu.getDenneNaklady(); // 100 je pri obidvoch preto lebo je to myslem na 100 m2 a 10 m2 v prípade vyskoveho vybehu ale krat vyska

        this.poleZvierat = new Zviera[0];
    } 

    public Vybeh() { // treba zmazat
        this.id = auto_id;
        auto_id++;

        this.nazov = "vybeh 1";
        this.typ_vybehu = VybehTypy.OHRADA;
        this.plocha = 5000;
        this.vyska = 3;
        this.denne_naklady = (typ_vybehu == VybehTypy.OHRADA ? plocha : plocha*vyska)/(typ_vybehu == VybehTypy.OHRADA ? 100 : 100) * typ_vybehu.getDenneNaklady() ;

        this.poleZvierat = new Zviera[0];
    }

    public int getId() {
        return this.id;
    }

    public String getNazov() {
        return this.nazov;
    }

    public boolean setNazov(String nazov) {
        if (nazov == null || nazov == "") {
            return false;
        }
        this.nazov = nazov;
        return true;
    }

    public VybehTypy getTypVybehu() {
        return this.typ_vybehu;
    }

    public String nazovATyp() {
        VybehTypy typ = getTypVybehu();
        return getNazov() + " [" + typ.getNazov() + "]";
    }

    public double getPlocha() {
        return this.plocha;
    }

    public boolean setPlocha(double plocha) {
        if (plocha > 0 && jeZmenaMozna(plocha, this.vyska)) {
            this.plocha = plocha;
            return true;
        }
        return false;
    }

    public double getVyska() {
        return this.vyska;
    }

    public Zviera [] getPoleZvierat() {
        return this.poleZvierat;
    }

    public int pocetZvieratVoVybehu() {
        return this.poleZvierat.length;
    }

    public boolean setVyska(double vyska) {
        if (vyska > 0 && jeZmenaMozna(this.plocha, vyska)) {
            this.vyska = vyska;
            if (this.typ_vybehu == VybehTypy.OHRADA) {
                Aplikacia.info("V prípade ohrady zmena výšky na výbehu nič nemení.");
            }
            return true;
        }
        return false;
    }

    public boolean zmenaVelkosti(double plocha, double vyska) {
        // double p = this.plocha, v = this.vyska;
        if (jeZmenaMozna(plocha, vyska)) {
            // možn treba overiť aj tieto dve
            if (setPlocha(plocha) && setVyska(vyska)) {
                Aplikacia.info("Plocha alebo vyska vybehu" + nazovATyp() + " bola zamietnutá");
                return false;
            }
            Aplikacia.info("Rozmery výbehu " + nazovATyp() + " bola zmenené");
            return true;
        } else {
            // setPlocha(p);
            // setVyska(v);
            return false;
        }
    }

    public boolean prijmiZviera(Zviera zviera) {
        if (!patriSem(zviera) || !zmestiSa(zviera) || jeTuZviera(zviera)) {
            if (!patriSem(zviera)) {
                Aplikacia.info(getNazov() + " [" + getTypVybehu() + "]: Zviera " + zviera.getMeno() + ", druhu + " + zviera.druh() + ", do tohto výbehu nepatrí.");
            } else if (!zmestiSa(zviera)) {
                Aplikacia.info(getNazov() + " [" + getTypVybehu() + "]: Zviera " + zviera.getMeno() + ", druhu " + zviera.druh() + ", sa dohto výbehu už nezmestí.");
            } else if (jeTuZviera(zviera)) {
                Aplikacia.info(getNazov() + " [" + getTypVybehu() + "]: Zviera " + zviera.getMeno() + ", druhu " + zviera.druh() + ", už je v tomto výbehu.");
            }
            // ešte by sa dalo pridať, že je v inom výbehu
            return false;
        }
        Zviera [] novePoleZvierat;
        if (jePrazdna()) {
            novePoleZvierat = new Zviera[1];
            novePoleZvierat[0] = zviera;
            Aplikacia.info("Do prázdneho výbehu " + getNazov() + " [" + getTypVybehu() + "] bol pridaný " + zviera.druh() + " menom " + zviera.getMeno());
        } else {
            novePoleZvierat = new Zviera[this.poleZvierat.length + 1];
            for (int i = 0; i < this.poleZvierat.length; i++) {
                novePoleZvierat[i] = this.poleZvierat[i];
            }
            novePoleZvierat[novePoleZvierat.length-1] = zviera;
            Aplikacia.info("Do výbehu " + getNazov() + " [" + getTypVybehu() + "] bol pridaný " + zviera.druh() + " menom " + zviera.getMeno());
        }
        this.poleZvierat = novePoleZvierat;
        return true;
    }

    public boolean [] prijmiZvierata(Zviera [] zvierata) {
        boolean [] stav = new boolean[zvierata.length];
        for (int i = 0; i < zvierata.length; i++) {
            if (prijmiZviera(zvierata[i])) {
                stav[i] = true;
            } else {
                stav[i] = false;
            }
        }
        return stav;
    }

    public boolean odobratZviera(Zviera zviera) {
        if (jeTuZviera(zviera)) {
            this.poleZvierat[hladajZviera(zviera)] = null;
            inventura();
            return true;
        } else {
            return false;
        }
    }

    public boolean jeTuZviera(Zviera zviera) {
        return hladajZviera(zviera) != -1 ? true : false;
    }

    public int hladajZviera(Zviera zviera) {
        for (int i = 0; i < this.poleZvierat.length; i++) {
            if (zviera == this.poleZvierat[i]) {
                return i;
            }
        }
        return -1;
    }

    public boolean jePrazdna() {
        if (this.poleZvierat == null || this.poleZvierat.length == 0) {
            return true;
        }
        return false;
    }

    public double volneMiesto() {
        return volneMiestoAk(this.plocha, this.vyska);
    }

    public double volneMiestoAk(double plocha, double vyska) {
        if (jePrazdna()) {
            return this.typ_vybehu == VybehTypy.OHRADA ? plocha : plocha * vyska;
        }
        if (this.typ_vybehu == VybehTypy.OHRADA) {
            double obsadena_plocha = 0;
            for (Zviera zviera:this.poleZvierat) {
                obsadena_plocha += zviera.potrebnaPlocha();
            }
            return plocha - obsadena_plocha;
        } else {
            double obsadeny_objem = 0;
            for (Zviera zviera:this.poleZvierat) {
                obsadeny_objem += ((TrojrozmernePohybujuceSa)zviera).potrebnyObjem();
            }
            return plocha * vyska - obsadeny_objem;
        }
    }

    public boolean patriSem(Zviera zviera) {
        return this.typ_vybehu == zviera.kdePatrim() ? true : false;
    }

    public boolean zmestiSa(Zviera zviera) {
        if (this.typ_vybehu == VybehTypy.OHRADA) {
            return volneMiesto() >= zviera.potrebnaPlocha() ? true : false;
        } else {
            return volneMiesto() >= ((TrojrozmernePohybujuceSa)zviera).potrebnyObjem() ? true : false;
        }
    }

    public void inventura() { // toto sa mi nepozdáva nie je to veľmi efektívne
        int prazdne_miesta = 0;
        for (Zviera zviera : this.poleZvierat) {
            if (zviera == null) {
                prazdne_miesta++;
            }
        }
        Zviera [] novePoleZvierat = new Zviera[this.poleZvierat.length - prazdne_miesta];
        int i = 0;
        for (Zviera zviera : this.poleZvierat) {
            if (zviera == null) {
                continue;
            }
            novePoleZvierat[i] = zviera;
            i++;
        }
        Aplikacia.info("Vo vybehu " + getNazov() + " sa prečistilo pole zvierat a boli zmazané všetky null prvky.");
        this.poleZvierat = novePoleZvierat;
    }

    public double denneNakladyVybeh() {
        return this.denne_naklady;
    }

    public double denneNakladyZvierata() {
        double sucet = 0;
        for (Zviera zviera : this.poleZvierat) {
            sucet += zviera.denneNaklady();
        }
        return sucet;
    }

    public double denneNakladyCelkovo() {
        return denneNakladyVybeh() + denneNakladyZvierata();
    }

    private boolean jeZmenaMozna(double plocha, double vyska) {
        return volneMiestoAk(plocha, vyska) >= 0 ? true : false;
    }

    public boolean znesuHo(Zviera zviera) {
        // DOKONCIT !!!
        return true;
    }
}