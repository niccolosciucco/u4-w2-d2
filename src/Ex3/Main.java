package Ex3;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> rubrica = new HashMap<>();

        rubrica.put("Mario Rossi", "3331234567");
        rubrica.put("Luigi Verdi", "3479876543");
        rubrica.put("Anna Bianchi", "3281122334");

        String resultAdd = add(rubrica, "Marco Gialli", "3334341892");
        System.out.println("La rubrica dopo aver aggiunto un nuovo contatto: " + rubrica);

        String resultDelete = delete(rubrica, "Marco Gialli");
        System.out.println("La rubrica dopo aver eliminato il contatto: " + rubrica);

        String resultFindName = findName(rubrica, "3331234567");
        System.out.println("Il nome del contatto è: " + resultFindName);

        String resultFindNumber = findNumber(rubrica, "Luigi Verdi");
        System.out.println("Il numero del contatto è: " + resultFindNumber);

        stampa(rubrica);
    }

    public static String add(HashMap<String, String> rubrica, String nome, String numero) {
        return rubrica.put(nome, numero);
    }

    public static String delete(HashMap<String, String> rubrica, String nome) {
        return rubrica.remove(nome);
    }

    public static String findName(HashMap<String, String> rubrica, String numeroDaCercare) {
        for (HashMap.Entry<String, String> contatto : rubrica.entrySet()) {
            if (contatto.getValue().equals(numeroDaCercare)) {
                return contatto.getKey();
            }
        }

        return null;
    }

    public static String findNumber(HashMap<String, String> rubrica, String nomeDaCercare) {
        return rubrica.get(nomeDaCercare);
    }

    public static void stampa(HashMap<String, String> rubrica) {
        System.out.println("Tutta la rubrica: " + rubrica);
    }
}
