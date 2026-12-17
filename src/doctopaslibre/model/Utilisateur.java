package doctopaslibre.model;

public abstract class Utilisateur {

    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String mdpHash;

    public Utilisateur( int id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdpHash = "mdp";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdpHash() {
        return mdpHash;
    }

    public void setMdpHash(String mdpHash) {
        this.mdpHash = mdpHash;
    }

    public void seConnecter() {
        System.out.println("Connexion utilisateur");
    }

    public void seDeconnecter() {
        System.out.println("Deconnexion utilisateur");
    }

    public abstract String getType();
    
}
