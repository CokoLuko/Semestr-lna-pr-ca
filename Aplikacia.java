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
    // public static void main(String [] args) {
    //     Aplikacia apka = new Aplikacia();
    // }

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

    public Aplikacia() {
        Zoo zoo = new Zoo();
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

    public void vypisLogy() {
        for (String log : Aplikacia.logy) {
            System.out.println(log);
        }
    }
}