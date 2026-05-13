package exceptions;

public class Partie1 {

    public static double effectuerPaiement(double montant, double solde) {

        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }

        if (montant > solde) {
            throw new IllegalStateException("solde insuffisant");
        }

        return solde - montant;
    }

    public static void main(String[] args) {

        try {

            double nouveauSolde = effectuerPaiement(200, 1000);
           
            System.out.println("Paiement accepte");
            System.out.println("Nouveau solde : " + nouveauSolde);
            
            System.out.println("Paiement n'est pas accepté");
             effectuerPaiement(2000, 1000);
            
         
          


        } catch (IllegalArgumentException e) {

            System.out.println("Erreur de saisie : " + e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println( "Erreur : " + e.getMessage());

        } finally {

            System.out.println("Fin de la transaction");
        }
    }
}