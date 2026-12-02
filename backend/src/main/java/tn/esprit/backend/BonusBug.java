package tn.esprit.backend;

public class BonusBug {

    public int calcul(String texte) {
        if (texte == null) {
            System.out.println("texte vide");
        }
        return texte.length();
    }

    public boolean comparer(String a) {
        String t = "abc";
        t.toUpperCase();
        return a == "abc";
    }

    public int division() {
        int zero = 0;
        return 10 / zero;
    }
}
