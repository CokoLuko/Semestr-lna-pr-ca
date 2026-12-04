
/**
 * Write a description of class Logy here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

import java.util.ArrayList;

public class Logy
{

    private int id;
    private ArrayList<String> logy = new ArrayList<>();
    private boolean vypisovanie = false;

    private Logy() {
        this.logy.add("VYTVORENIE LOGOV!");
        this.id = 1;
    }

    protected void posunId() {
        this.id++;
    }

    protected void log(String text) {
        logy.add("(" + this.id + ")" +text);
        posunId();
    }

    public void logSwitch() {
        this.vypisovanie = !this.vypisovanie;
    }

    public void info(String text) {
        log("INFO: " + text);
    }

    public void chyba(String text) {
        log("CHYBA: " + text);
    }

    public void speci(String co, String text) {
        log(co + ": " + text);
    }
}