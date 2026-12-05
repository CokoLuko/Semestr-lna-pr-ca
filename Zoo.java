
/**
 * Write a description of class Zoo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Zoo
{
    private String nazov = "Zoo sv. Františka z Assisi";
    private Zviera [] poleZvierat;
    private Vybeh [] poleVybehov;

    public Zoo() {
        // Hľa, ZOO :O
        Aplikacia.info("Práve bola založená " + nazov + ".");

        this.poleZvierat = new Zviera[0];
        this.poleVybehov = new Vybeh[0];
    }

    public Zviera [] getZvierata() {
        return this.poleZvierat;
    }

    public Vybeh [] getPoleVybehov() {
        return this.poleVybehov;
    }

    public boolean obsahujeVybeh(Vybeh vybeh) {
        for (Vybeh in : this.poleVybehov) {
            if (in == vybeh) {
                return true;
            }
        }
        return false;
    }

    public boolean obsahujeVybehRovnakehoNazvu(Vybeh vybeh) {
        for (Vybeh in : this.poleVybehov) {
            if (in.getNazov() == vybeh.getNazov()) {
                return true;
            }
        }
        return false;
    }

    public boolean pridatVybeh(Vybeh vybeh) {
        if (obsahujeVybeh(vybeh) || vybeh == null) {
            Aplikacia.info("ZOO už tento výbeh obsahuje alebo je null");
            return false;
        } else if (obsahujeVybehRovnakehoNazvu(vybeh)) {
            Aplikacia.info("V ZOO je výbeh s rovnakým názvom");
            return false;
        }
        Vybeh [] vybehy = new Vybeh[this.poleVybehov.length];
        if (jePrazdna()) {
            vybehy = new Vybeh[1];
            vybehy[0] = vybeh;
        } else {
            vybehy = new Vybeh[this.poleVybehov.length + 1];
            for (int i = 0; i < this.poleVybehov.length; i++) {
                vybehy[i] = this.poleVybehov[i];
            }
            vybehy[vybehy.length-1] = vybeh;
        }
        this.poleVybehov = vybehy;
        Aplikacia.info("Výbeh " + vybeh.nazovATyp() + " bol pridaný do ZOO.");
        aktualizaciaStavov();
        return true;
    }

    public boolean jePrazdna() {
        if (this.poleVybehov == null || this.poleVybehov.length == 0) {
            return true;
        }
        return false;
    }

    public boolean suTuZvierata() {
        if (this.poleZvierat == null || this.poleZvierat.length == 0) {
            return true;
        }
        return false;
    }

    private void aktualizaciaStavov() {
        int pocetZvierat = 0;
        for (Vybeh vybeh : this.poleVybehov) {
            pocetZvierat += vybeh.pocetZvieratVoVybehu();
        }
        Zviera [] novePoleZvierat = new Zviera[pocetZvierat];
        int i = 0;
        for (Vybeh vybeh : this.poleVybehov) {
            for (Zviera zviera : vybeh.getPoleZvierat()) {
                novePoleZvierat[i] = zviera;
                i++;
            }
        }
        this.poleZvierat = novePoleZvierat;
        Aplikacia.info("V zoo prebehla aktualizacia stavov zvierat.");
    }

    public boolean prijmiZvieraDoVybehu(Vybeh vybeh, Zviera zviera) {
        if (jeTuZviera(zviera)) {
            Aplikacia.info("Zviera " + zviera.menoADruh() + " sa stále nachádza v inom výbehu");
            return false;
        }
        return vybeh.prijmiZviera(zviera);
    }

    public Vybeh najdiZviera(Zviera zviera) {
        for (Vybeh vybeh : this.poleVybehov) {
            for (Zviera zvir : vybeh.getPoleZvierat()) {
                if (zviera == zvir) {
                    return vybeh;
                }
            }
        }
        return null;
    }

    public Zviera najdiZviera(int id) {
        for (Vybeh vybeh : this.poleVybehov) {
            for (Zviera zvir : vybeh.getPoleZvierat()) {
                if (id == zvir.getId()) {
                    return zvir;
                }
            }
        }
        return null;
    }

    public boolean jeTuZviera(Zviera zviera) {
        for (Zviera zvir : this.poleZvierat) {
            if (zviera == zvir) {
                return true;
            }
        }
        return false;
    }

    public boolean jeTuZviera(int id) {
        for (Zviera zvir : this.poleZvierat) {
            if (id == zvir.getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean odobratieZvierataZVybehu(Zviera zviera) {
        Vybeh vybeh = najdiZviera(zviera);
        boolean stav = vybeh.odobratZviera(zviera);
        aktualizaciaStavov();
        return stav;
    }

    // asi nie je potrebné
    // public boolean zmestiSa(Zviera zviera, Vybeh vybeh) {
    //     return vybeh.zmestiSa(zviera);
    // }

    public boolean presunZvierataDoVybehu(Zviera zviera, Vybeh vybeh) {
        if (!jeTuZviera(zviera)) {
            Aplikacia.info("Zviera " + zviera.getMeno() + " sa v ZOO nenachádza");
            return false;
        } else if (vybeh.zmestiSa(zviera)) {
            Aplikacia.info("Zviera " + zviera.getMeno() + " sa nezmestí do výbehu " + vybeh.nazovATyp());
            return false;
        } else if (vybeh.znesuHo(zviera)) {
            // komentár dá vybeh samotný
            return false;
        }
        Vybeh zapamatany_vybeh = najdiZviera(zviera);
        if (odobratieZvierataZVybehu(zviera)) {
            Aplikacia.info("Zviera " + zviera.getMeno() + " bolo odobraté z výbehu");
            if (prijmiZvieraDoVybehu(vybeh, zviera)) {
                Aplikacia.info("Zviera " + zviera.getMeno() + " bolo presunutú do výbehu " + vybeh.nazovATyp());
                return true;
            } else {
                if (prijmiZvieraDoVybehu(zapamatany_vybeh, zviera )) {
                    Aplikacia.info("Zviera " + zviera.getMeno() + " sa nepodarilo vrátiť do pôvodného výbehu");
                    return false;
                } else {
                    Aplikacia.info("Zviera " + zviera.getMeno() + " sa nepodarilo pridať do výbehu " + vybeh.nazovATyp() + ", ale bolo vrátené do pôvodného výbehu");
                    return false;
                }
            }
        } else {
            Aplikacia.info("Zviera " + zviera.menoADruh() + " nebolo môžné presunúť z pôvodného výbehu " + zapamatany_vybeh.nazovATyp() + " do výbehu " + vybeh.nazovATyp());
            return false;
        }
    }

    // stará verzia
    // public boolean presunZvierataDoVybehu(Zviera zviera, Vybeh vybeh) {
    //     if (!jeTuZviera(zviera) || !odobratieZvierataZoZoo(zviera)) {
    //         return false;
    //     }
    //     Vybeh povodny_vybeh = najdiZviera(zviera);
    //     if (prijmiZvieraDoVybehu(vybeh, zviera)) {
    //         return true;
    //     } else if (prijmiZvieraDoVybehu(povodny_vybeh, zviera)) {
    //         Aplikacia.info("Zviera nebolo možné presunúť, bolo vrátené do pôvodného vývehu.");
    //         return false;
    //     } else {
    //         Aplikacia.info("Kritická vhyba pre presune medzi výbehi !!!");
    //         return false;
    //     }
    // }

    public boolean setNazovVybehu(Vybeh vybeh, String nazov) {
        return vybeh.setNazov(nazov);
    }

    public boolean setPlochaVybehu(Vybeh vybeh, double plocha) {
        return vybeh.setPlocha(plocha);
    }

    public boolean setVyskaVybehu(Vybeh vybeh, double vyska) {
        return vybeh.setVyska(vyska);
    }

    public boolean setVyskaVybehu(Vybeh vybeh, double plocha, double vyska) {
        return vybeh.zmenaVelkosti(plocha, vyska);
    }

    // public boolean zmenaVlastnostiVybehu(Vybeh vybeh, String nazov, double plocha, double vyska, double denne_naklady) {
    //     Aplikacia.info("Pokus o zmeny nastavení výbehu " + vybeh.nazovATyp() + "... ");
    //     if (vybeh == null) {
    //         Aplikacia.info("Vybeh neexistuje");
    //         return false;
    //     }
    //     boolean [] zmeny = {
    //         nazov != "" || nazov != null ? true : false,
    //         plocha != 0 ? true : false,
    //         vyska != 0 ? true : false,
    //         denne_naklady != 0 ? true : false
    //     };
    //     int pocet = 0;
    //     for (boolean b : zmeny) {
    //         if (b == true) {
    //             pocet++;
    //             if (pocet > 1) {
    //                 Aplikacia.info("Môžeš zmeniť len jeden atribút pri jednej zmene");
    //                 return false;
    //             }
    //         }
    //     }
    //     // nedokončené
    // }

    public Zviera [] filterPodlaDruhu(String druh) {
        String konkretny_druh;
        if (druh == "osol") {
            konkretny_druh = druh;
        } else if (druh == "delfin") {
            konkretny_druh = druh;
        } else if (druh == "chameleon") {
            konkretny_druh = druh;
        } else if (druh == "papagaj") {
            konkretny_druh = druh;
        } else {
            Aplikacia.info("Do filtra podľa druhhu bol zadaný neznámy druh");
            return new Zviera[0];
        }
        int pocet = 0;
        Zviera [] poleVyfiltrovanychFinal = new Zviera[0];
        for (int i = 0; i < 2; i++) {
            Zviera [] poleVyfiltrovanych = new Zviera[pocet];
            int e = 0;
            for (Zviera zviera : this.poleZvierat) {
                switch (konkretny_druh) {
                    case "osol":
                            if (zviera instanceof Osol) {
                                if (i == 0) {
                                    pocet++;
                                } else {
                                    poleVyfiltrovanych[e] = zviera;
                                }
                            }
                        break;
                    case "delfin":
                            if (zviera instanceof Delfin) {
                                if (i == 0) {
                                    pocet++;
                                } else {
                                    poleVyfiltrovanych[e] = zviera;
                                }
                            }
                        break;
                    case "chameleon":
                            if (zviera instanceof Chameleon) {
                                if (i == 0) {
                                    pocet++;
                                } else {
                                    poleVyfiltrovanych[e] = zviera;
                                }
                            }
                        break;
                    case "papagaj":
                            if (zviera instanceof Papagaj) {
                                if (i == 0) {
                                    pocet++;
                                } else {
                                    poleVyfiltrovanych[e] = zviera;
                                }
                            }
                        break;
                    default:
                        Aplikacia.info("TEnto druh nie je ale nemal by existovať");
                        return new Zviera[0];
                }
                e++;
            }
            poleVyfiltrovanychFinal = poleVyfiltrovanych;
        }
        return poleVyfiltrovanychFinal;
    }

    public Vybeh [] vybehySVolnouPlochou(double hodnota) {
        Vybeh [] pole = new Vybeh[0];
        int pocet = 0;
        for (int i = 0; i < 2; i++) {
            Vybeh [] polee = new Vybeh[pocet];
            int e = 0;
            for (Vybeh vybeh : this.poleVybehov) {
                if (vybeh.volneMiesto() >= hodnota) {
                    if (i == 0) {
                        pocet++;
                    } else {
                        polee[e] = vybeh;
                        e++;
                    }
                }
            }
        }
        return pole;
    }

    public double denneNakladyPotrava() {
        double suma = 0;
        for (Zviera zviera : this.poleZvierat) {
            suma += zviera.dennaDavka();
        }
        return suma;
    }

    public double mesacneNakladyPotrava() {
        return denneNakladyPotrava() * 30;
    }

    public double dennaSpotrebaPodlaPotravy(Potrava potrava) {
        double suma = 0;
        for (Zviera zviera : this.poleZvierat) {
            if (potrava == zviera.potrava())
            suma += zviera.dennaDavka();
        }
        return suma;
    }

    public Zviera najnakladnejsieZviera() {
        if (suTuZvierata()) {
            Aplikacia.info("V ZOO zatiaľ niesú zvieratá");
            return null;
        }
        Zviera hlados = this.poleZvierat[0];
        for (Zviera zviera : this.poleZvierat) {
            if (zviera.denneNaklady() > hlados.denneNaklady()) {
                hlados = zviera;
            }
        }
        return hlados;
    }
}