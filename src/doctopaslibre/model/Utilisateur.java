package doctopaslibre.model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public abstract class Utilisateur {

    private int id;
    private String nom;
    private String prenom;
    private final String email; // ils ne sont pas sensé changé après la création d'un compte
    private final String mdpHash;

    public Utilisateur(int id, String nom, String prenom, String email, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdpHash = hasherMotDePasse(motDePasse);
    }

    public int getId() {
        return id;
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

    public String getMdpHash() {
        return mdpHash;
    }

    /*
     * Compare le mot de passe entré a la connexion avec le bon mot de passe
     */
    public boolean verifierMotDePasse(String motDePasse) {
        if (motDePasse == null) 
            return false;
        
        return hasherMotDePasse(motDePasse).equals(this.mdpHash);
        //on hache le mot de passe a tester et on le compare avec celui ci
    }

    /* 
     * Hachage du mot de passe avec l'algo SHA-256
     */
    private static String hasherMotDePasse(String motDePasse) {
        if (motDePasse == null) 
            return null;
        
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256"); 
            // récupère l'outil de hachage SHA-256
            byte[] mdpEnBytes = motDePasse.getBytes(); 
            // convertit le string en tableau de byte
            byte[] hash = md.digest(mdpEnBytes); 
            // applique le hashage sur tous les octets
            String mdpHash = HexFormat.of().formatHex(hash);
            // transforme les octets en chaîne hexadécimale lisible -> String

            return mdpHash; 
            
        } catch (NoSuchAlgorithmException e) {
            System.out.println(e); // la méthode getInstance lève une exception
            return null;
        }

    }

    // méthodes qui va juste permettre d'afficher le type de l'objet dans la console
    public abstract String getType();
    
}
