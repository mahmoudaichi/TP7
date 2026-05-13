package exceptions;

public class Partie4 {

    public static double lireTransaction(double[] tab, int index) {

        return tab[index];
    }

    public static void main(String[] args) {
    	
    	 double[] transactions = {100.5, 20.0, 60.75};

        try {

           
        	System.out.println("Pour l'indice 2 :");
            double valeur = lireTransaction(transactions, 2);

            System.out.println("Transaction : " + valeur);
            
            System.out.println("Pour l'indice 4 :");
            
            double valeur1 = lireTransaction(transactions, 4);
            System.out.println("Transaction : " + valeur1);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Erreur : indice invalide");

        } catch (NullPointerException e) {

            System.out.println("Erreur : tableau non initialise");
        }
    }
}