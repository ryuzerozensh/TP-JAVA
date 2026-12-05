public class GestionFacture {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Utilisation : java GestionFacture <produit> <prix_unitaire> <quantite> <type de client>");
            return;
        }
       
        String nomProduit = args[0];
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient=args[3];
        double montantInitial=prixUnitaire*quantite;
        int tauxRemiseSupplementaire=0;
        double montantRemiseSupplementaire=0;
        int tauxRemiseCommerciale=0;
        double montantRemiseCommerciale=0;

        if(prixUnitaire<=0){
            System.out.println("Le prix unitaire doit être strictement positif");
            return; 
        }
        if(quantite<=0){
            System.out.println("La quantité doit être strictement positive"); 
            return; 
        }
        //première difficulté rencontrée
        //j'avais mis if(typeClient!=typeClient.equals("Standard")||typeClient.equals("Fidele")||typeClient.equals("Premium"))//
        if(!(typeClient.equals("Standard")||typeClient.equals("Fidele")||typeClient.equals("Premium"))){
            System.out.println("Ce type de catégorie n'est pas disponible seulement Standard Fidele et Premium existent");
            return;
        }
        if(montantInitial<25000){
            tauxRemiseCommerciale=0;
            montantRemiseCommerciale=0;
        }
        else if(montantInitial<50000){
            tauxRemiseCommerciale=5;
            montantRemiseCommerciale=montantInitial*5/100;
        }
        else if(montantInitial<100000){
            tauxRemiseCommerciale=10;
            montantRemiseCommerciale=montantInitial*10/100;
        }
        else if(montantInitial>=100000){
            tauxRemiseCommerciale=15;
            montantRemiseCommerciale=montantInitial*15/100;
        }

        switch (typeClient) {

            case "Standard":
                tauxRemiseSupplementaire=0;
                montantRemiseSupplementaire=0;
                break;

            case "Fidele":
                tauxRemiseSupplementaire=5;
                montantRemiseSupplementaire=montantInitial*5/100;
                break;

            case "Premium":
                tauxRemiseSupplementaire=10;
                montantRemiseSupplementaire=montantInitial*10/100;
                break;
        }
        double montantTotalRemise=montantRemiseCommerciale+montantRemiseSupplementaire;

        double montantFinal = montantInitial - montantTotalRemise;

        System.out.println("1.Produit : " + nomProduit);
        System.out.println("2.Prix unitaire : " + prixUnitaire);
        System.out.println("3.Quantité : " + quantite);
        System.out.println("4.Type de Client: " + typeClient);
        System.out.println("5.Montant initial : " + montantInitial);
        System.out.println("6.Taux et Montant de la remise commerciale respectivement: " + tauxRemiseCommerciale + "|" +montantRemiseCommerciale);
        System.out.println("7.Taux et Montant de la remise supplementaire respectivement: " + tauxRemiseSupplementaire + "|" +montantRemiseSupplementaire);
        System.out.println("8.Montant total des remises: " +montantTotalRemise );
        System.out.println("9.Montant final à payer: " +montantFinal );
    }
}
