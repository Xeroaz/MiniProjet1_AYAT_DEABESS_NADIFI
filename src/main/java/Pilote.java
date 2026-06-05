public class Pilote extends Employe {

    // Attributs spécifiques au pilote
    private String licence;
    private int heuresDeVol;

    // Vol actuellement affecté au pilote
    private Vol volAffecte;

    // Constructeur par défaut
    public Pilote() {
        super(); // Appelle le constructeur par défaut de Employe
        this.licence = "";
        this.heuresDeVol = 0;
        this.volAffecte = null;
    }

    // Constructeur avec paramètres
    public Pilote(String licence, int heuresDeVol,
                  String numeroEmploye, String dateEmbauche,
                  String identifiant, String nom, String adresse, String contact) {

        // Appelle le constructeur de la classe mère Employe
        super(numeroEmploye, dateEmbauche, identifiant, nom, adresse, contact);

        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
        this.volAffecte = null;
    }

    // Getters : permettent de récupérer les valeurs des attributs privés
    public String getLicence() {
        return licence;
    }

    public int getHeuresDeVol() {
        return heuresDeVol;
    }

    public Vol getVolAffecte() {
        return volAffecte;
    }

    // Setters : permettent de modifier les valeurs des attributs privés
    public void setLicence(String licence) {
        this.licence = licence;
    }

    public void setHeuresDeVol(int heuresDeVol) {
        this.heuresDeVol = heuresDeVol;
    }

    public void setVolAffecte(Vol volAffecte) {
        this.volAffecte = volAffecte;
    }

    // Affecte un vol au pilote
    public void affecterVol(Vol vol) {
        this.volAffecte = vol;
        System.out.println("Le pilote " + getNom() + " a été affecté au vol " + vol.getNumeroVol() + ".");
    }

    // Affiche le vol affecté au pilote
    public void obtenirVol() {
        if (volAffecte == null) {
            System.out.println("Aucun vol n'est affecté à ce pilote.");
        } else {
            System.out.println("Vol affecté au pilote " + getNom() + " :");
            System.out.println(volAffecte);
        }
    }

    // Affiche le rôle de la personne
    @Override
    public void obtenirRole() {
        System.out.println("La personne demandée est un pilote.");
    }

    // Retourne les informations complètes du pilote
    @Override
    public String toString() {
        return super.toString() +
                "\nLicence : " + licence +
                "\nHeures de vol : " + heuresDeVol +
                "\nVol affecté : " + (volAffecte != null ? volAffecte.getNumeroVol() : "Aucun");
    }
}
