public class Employe extends Personne {

    private String numeroEmploye;
    private String dateEmbauche;

    // Constructeur par défaut
    public Employe() {
        super(); // Appelle le constructeur par défaut de Personne
        this.numeroEmploye = "";
        this.dateEmbauche = "";
    }

    // Constructeur avec paramètres
    public Employe(String numeroEmploye, String dateEmbauche, String identifiant, String nom, String adresse, String contact) {

        // Appelle le constructeur de la classe mère Personne
        super(identifiant, nom, adresse, contact);

        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    // Getters
    public String getNumeroEmploye() {
        return numeroEmploye;
    }

    public String getDateEmbauche() {
        return dateEmbauche;
    }

    // Setters
    public void setNumeroEmploye(String numeroEmploye) {
        this.numeroEmploye = numeroEmploye;
    }

    public void setDateEmbauche(String dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }

    // Affiche le rôle de l'employé
    public void obtenirRole() {
        System.out.println("La personne est un(e) employé(e).");
    }

    // Retourne les informations de l'employé
    @Override
    public String toString() {
        return super.toString() + "\nNuméro employé : " + numeroEmploye + "\nDate d'embauche : " + dateEmbauche;
    }
}