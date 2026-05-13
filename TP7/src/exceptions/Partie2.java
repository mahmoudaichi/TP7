package exceptions;

public class Partie2 {

    public static double lireMontant(String valeur) {

        try {

            double montant = Double.parseDouble(valeur);

            if (montant < 0) {
                throw new IllegalArgumentException("Montant negatif");
            }

            return montant;

        } catch (NumberFormatException e) {

            System.out.println("Erreur : valeur non numerique");
            return 0;

        } catch (IllegalArgumentException e) {

            System.out.println("Erreur : " + e.getMessage());
            return 0;
        }
    }

    public static void main(String[] args) {

       

       
        System.out.println(lireMontant("68"));
        System.out.println(lireMontant("-1"));
        System.out.println(lireMontant("abc"));
        System.out.println(lireMontant("123abc"));
}}