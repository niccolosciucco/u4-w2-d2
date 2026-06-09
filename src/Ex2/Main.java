package Ex2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci la grandezza della lista di numeri:");
        int n = Integer.parseInt(scanner.nextLine());

        List<Integer> interiCasuali = buildList(n);
        System.out.println("La lista casuale: " + interiCasuali);

        interiCasuali = reverseList(interiCasuali);
        System.out.println("La lista invertita: " + interiCasuali);

        boolean isPari = false;

        System.out.println("Stampare i numeri pari? Si o No");
        String input = scanner.nextLine();
        if (input.toUpperCase().equals("SI")) isPari = true;
        stampa(interiCasuali, isPari);
    }

    public static List<Integer> buildList(int n) {
        List<Integer> result = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            result.add(random.nextInt(101));
        }

        return result;
    }

    public static List<Integer> reverseList(List<Integer> lista) {
        return lista.reversed();
    }

    public static void stampa(List<Integer> lista, boolean isPari) {
        if (isPari) {
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i) % 2 == 0) {
                    System.out.println(lista.get(i));
                }
            }
        } else {
            for (int i = 0; i < lista.toArray().length; i++) {
                if (lista.get(i) % 2 != 0) {
                    System.out.println(lista.get(i));
                }
            }
        }
    }
}
