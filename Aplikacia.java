import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
/**
 * Write a description of class Aplikacia here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Aplikacia
{
    public static void main(String [] args) {
        System.out.println("\n\n\n");
        Aplikacia APKA = new Aplikacia();
        APKA.konzola();
    }

    public static final String enter = "\n";
    private static boolean komentare = true;
    private static final String [] MENA = {
        "Dunčo", "Bodrík", "Micka", "Rex", "Bella",
        "Baryk", "Čiko", "Lajka", "Max", "Luna",
        "Beny", "Cica", "Havko", "Charlie", "Nela",
        "Šarik", "Fido", "Muro", "Daisy", "Brok",
        "Toby", "Kiko", "Blesk", "Mimi", "Rocky",
        "Drobec", "Azor", "Lola", "Bobík", "Zora",
        "Maxík", "Fliačik", "Minimax", "Goro", "Snehulienka",
        "Leo", "Rony", "Labka", "Milo", "Bessie",
        "Cezar", "Puňťo", "Nala", "Oriešok", "Dášenka",
        "Bruno", "Karamel", "Kiki", "Oscar", "Fúzik"
    };
    private static ArrayList<String> logy = new ArrayList<>();

    private Zoo zoo;

    public Aplikacia() {
        this.zoo = new Zoo();
        Aplikacia.logy.add("VYTVORENIE LOGOV!");
    }

    public static void info(String text) {
        if (komentare) {
            System.out.println(text);
        }
        Aplikacia.logy.add(text);
    }

    public static String nahodneMeno() {
        return MENA[ThreadLocalRandom.current().nextInt(0, MENA.length)];
    }

    public static String roky(int rok) {
        if (rok == 1) {
            return " rok";
        } else if (rok > 1 && rok < 5) {
            return " roky";
        } else {
            return " rokov";
        }
    }

    private void vypisLogy() {
        for (String log : Aplikacia.logy) {
            System.out.println(log);
        }
    }

    public void konzola() {
        Aplikacia.info("Konzolové rozhranie spustené...");
        boolean run = true;
        // do {
            
        // } while (run);

        // tot podtýmto zmazať !!!
        Zviera osol1 = new Osol();
        Zviera osol2 = new Osol();
        Zviera delf1 = new Delfin();
        Zviera delf2 = new Delfin();
        Zviera cham1 = new Chameleon();
        Zviera cham2 = new Chameleon();
        Zviera papag1 = new Papagaj();
        Zviera papag2 = new Papagaj();

        Vybeh ohrada = new Vybeh("ohrada", VybehTypy.OHRADA, 5000, 2);
        Vybeh akvarium = new Vybeh("akvarieum", VybehTypy.AKVARIUM, 20, 5);
        Vybeh voliera = new Vybeh("voliera", VybehTypy.VOLIERA, 5, 4);
        Vybeh terarium = new Vybeh("terarium", VybehTypy.TERARIUM, 2, 4);

        ohrada.prijmiZviera(osol1);
        ohrada.prijmiZviera(osol2);
        Zviera [] dve = {delf1, delf2};
        akvarium.prijmiZvierata(dve);
        terarium.prijmiZviera(cham1);
        terarium.prijmiZviera(cham2);
        terarium.odobratZviera(cham1);

        zoo.pridatVybeh(ohrada);
        zoo.pridatVybeh(akvarium);
        zoo.pridatVybeh(voliera);
        zoo.pridatVybeh(terarium);
    }

    // private char menu() {

    // }
}