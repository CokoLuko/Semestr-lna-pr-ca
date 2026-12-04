
/**
 * Enumeration class PapagajFarby - write a description of the enum class here
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum PapagajFarby
{
    ZELENA("zelený"),
    ZLTY("žltý"),
    MODRY("modrý"),
    BIELY("biely"),
    SIVY("sivý"),
    FIALOVY("fialový");

    private String nazov;

    private PapagajFarby(String nazov) {
        this.nazov = nazov;
    }

    public String getNazov() {
        return this.nazov;
    }
}