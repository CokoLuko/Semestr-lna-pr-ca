
/**
 * Enumeration class Potrava - write a description of the enum class here
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum VybehTypy
{
    OHRADA("ohrada", 5),
    AKVARIUM("akvárium", 30),
    VOLIERA("voliera", 10),
    TERARIUM("terarium", 15);

    private String nazov;
    private double denne_naklady;

    private VybehTypy(String nazov, double denne_naklady) {
        this.nazov = nazov;
        this.denne_naklady = denne_naklady;
    }

    public String getNazov() {
        return this.nazov;
    }

    public double getDenneNaklady() {
        return this.denne_naklady;
    }

    public void setDenneNaklady(double denne_naklady) {
        if (denne_naklady > 0) {
            this.denne_naklady = denne_naklady;
        }
    }
}