
/**
 * Enumeration class Potrava - write a description of the enum class here
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum Potrava
{
    MASO("mäso", 3.0),
    SENO("seno", 1.2),
    VITAMINY("vitaminy", 5.4),
    ZRNO("zrno", 1.0),
    HMYZ("hmyz", 2.5),
    VODA("voda", 0.01);

    private String nazov;
    private double cenaKg;

    private Potrava(String nazov, double cenaKg) {
        this.nazov = nazov;
        this.cenaKg = cenaKg;
    }

    public String getNazov() {
        return this.nazov;
    }

    public double getCena() {
        return this.cenaKg;
    }

    public void setCena(double cena) {
        if (cena > 0) {
            this.cenaKg = cena;
        }
    }
}