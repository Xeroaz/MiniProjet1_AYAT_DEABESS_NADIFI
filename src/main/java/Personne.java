public class Personne {

    // Attributs communs à toutes les personnes du système
    private String identifiant;
    private String nom;
    private String adresse;
    private String contact;

    // Constructeur par défaut
    public Personne() {
        this.identifiant = "";
        this.nom = "";
        this.adresse = "";
        this.contact = "";
    }

    // Constructeur avec paramètres
    public Personne(String identifiant, String nom, String adresse, String contact) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    // Getters : permettent de récupérer les valeurs des attributs privés
    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getContact() {
        return contact;
    }

    // Setters : permettent de modifier les valeurs des attributs privés
    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    // Affiche les informations de la personne
    public void obtenirInfos() {
        System.out.println(this);
    }

    // Retourne les informations de la personne sous forme de texte
    @Override
    public String toString() {
        return "Identifiant : " + identifiant +
                "\nNom : " + nom +
                "\nAdresse : " + adresse +
                "\nContact : " + contact;
    }
}