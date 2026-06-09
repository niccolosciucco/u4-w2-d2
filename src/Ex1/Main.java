package Ex1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci il numero di parole:");
        int nParole = Integer.parseInt(scanner.nextLine());

        int giro = 1;
        List<String> listaParole = new ArrayList<>();

        while (giro <= nParole) {
            System.out.println("Inserisci la parola n. " + giro);
            String parola = scanner.nextLine();
            listaParole.add(parola);

            giro++;
        }

        Set<String> listSet = new HashSet<>();
        stampa(listaParole, listSet);
    }

    public static void stampa(List<String> listaParole, Set<String> listSet) {
        List<String> paroleDistinte = new ArrayList<>();
        List<String> paroleUguali = new ArrayList<>();
        for (String parola : listaParole) {
            if (listSet.add(parola)) {
                paroleDistinte.add(parola);
            } else {
                paroleUguali.add(parola);
            }
        }

        System.out.println("Il numero delle parole distinte è " + paroleDistinte.size());
        System.out.println("Le parole distinte sono: " + paroleDistinte);
        System.out.println("Le parole uguali sono: " + paroleUguali);
    }
}
