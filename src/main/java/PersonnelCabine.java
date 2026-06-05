public class PersonnelCabine extends Employe {

    // Attribut spécifique au personnel de cabine
    private String qualification;

    // Vol actuellement affecté au personnel de cabine
    private Vol volAffecte;

    // Constructeur par défaut
    public PersonnelCabine() {
        super(); // Appelle le constructeur par défaut de Employe
        this.qualification = "";
        this.volAffecte = null;
    }

    // Constructeur avec paramètres
    public PersonnelCabine(String qualification,
                           String numeroEmploye, String dateEmbauche,
                           String identifiant, String nom, String adresse, String contact) {

        // Appelle le constructeur de la classe mère Employe
        super(numeroEmploye, dateEmbauche, identifiant, nom, adresse, contact);

        this.qualification = qualification;
        this.volAffecte = null;
    }

    // Getter : récupère la qualification
    public String getQualification() {
        return qualification;
    }

    // Getter : récupère le vol affecté
    public Vol getVolAffecte() {
        return volAffecte;
    }

    // Setter : modifie la qualification
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    // Setter : modifie le vol affecté
    public void setVolAffecte(Vol volAffecte) {
        this.volAffecte = volAffecte;
    }

    // Affecte un vol au personnel de cabine
    public void affecterVol(Vol vol) {
        this.volAffecte = vol;
        System.out.println("Le personnel de cabine " + getNom() +
                " a été affecté au vol " + vol.getNumeroVol() + ".");
    }

    // Affiche le vol affecté au personnel de cabine
    public void obtenirVol() {
        if (volAffecte == null) {
            System.out.println("Aucun vol n'est affecté à ce personnel de cabine.");
        } else {
            System.out.println("Vol affecté au personnel de cabine " + getNom() + " :");
            System.out.println(volAffecte);
        }
    }

    // Affiche le rôle de la personne
    @Override
    public void obtenirRole() {
        System.out.println("La personne demandée est un personnel de cabine.");
    }

    // Retourne les informations complètes du personnel de cabine
    @Override
    public String toString() {
        return super.toString() +
                "\nQualification : " + qualification +
                "\nVol affecté : " + (volAffecte != null ? volAffecte.getNumeroVol() : "Aucun");
    }
}