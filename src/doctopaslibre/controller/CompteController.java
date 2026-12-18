package doctopaslibre.controller;

import doctopaslibre.model.Medecin;
import doctopaslibre.model.Moderateur;
import doctopaslibre.model.Patient;
import doctopaslibre.model.Personnel;
import doctopaslibre.model.Utilisateur;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CompteController {

    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private Utilisateur utilisateurConnecte; // null si aucun untilisateur est connecté
    private int prochainId = 1;

    /*----------------------------------------------------*/
    /* Méthodes de création et modification d'utilisateur */
    /*----------------------------------------------------*/

    /*
     * Méthode interne à la classe pour ajouter l'utilisateur à la liste d'utilisateurs existants
     */
    private Utilisateur enregistrer(Utilisateur u) {
        utilisateurs.add(u);
        return u;
    }

    /*
     * Méthode permettant de créer un utilisateur modérateur (inaccessible sur l'application de base noramlement)
     */
    public Utilisateur creerModerateur(String nom, String prenom, String email, String motDePasse) {
        if (!champValide(nom) || !champValide(prenom) || !emailValide(email) || !champValide(motDePasse)) 
            return null;
        
        if (existeAvecEmail(email)) 
            return null;
        
        return enregistrer(new Moderateur(prochainId++, nom.trim(), prenom.trim(), email.trim(), motDePasse));
    }

    /*
     * Méthode permettant de créer un utilisateur patient 
     */
    public Utilisateur creerPatient(String nom, String prenom, String email, String motDePasse) {
        if (!champValide(nom) || !champValide(prenom) || !emailValide(email) || !champValide(motDePasse)) 
            return null;
        
        if (existeAvecEmail(email)) 
            return null;
        
        return enregistrer(new Patient(prochainId++, nom.trim(), prenom.trim(), email.trim(), motDePasse));
    }

    /*
     * Méthode permettant de créer un médecin. A la création un compte patien est également créé avec les mêmes informatons.
     * Cela va permettre au médecin d'avoir un compte patient sans en créer un nouveau afin de prendre rdv
     */
    public Utilisateur creerMedecin(String rpps, String nom, String prenom, String email, String motDePasse) {
        if (!rppsValide(rpps) || !champValide(nom) || !champValide(prenom) || !emailValide(email) || !champValide(motDePasse)) 
            return null;
        
        if (existeAvecEmail(email) || existeAvecRpps(rpps)) 
            return null;
        
        Utilisateur medecin = enregistrer(new Medecin(prochainId++, rpps.trim(), nom.trim(), prenom.trim(), email.trim(), motDePasse));
        enregistrer(new Patient(prochainId++, nom.trim(), prenom.trim(), email.trim(), motDePasse)); // crée le compte Patient associé

        return medecin;
    }

    /*
     * Modifie les informations d'un utilisateur sauf le mail et le mot de passe
     */
    public boolean modifierProfilConnecte(String nom, String prenom) {
        if (utilisateurConnecte == null || !champValide(nom) || !champValide(prenom)) 
            return false;
        
        String nouveauNom = nom.trim();
        String nouveauPrenom = prenom.trim();
        
        // trouverComptesParEmail() gère le cas du double compte médecin / patient 
        for (Utilisateur u : trouverComptesParEmail(utilisateurConnecte.getEmail())) {
            u.setNom(nouveauNom);
            u.setPrenom(nouveauPrenom);
        }

        return true;
    }

    /*
     * Modifie l'adresse personnelle d'un patient
     */
    public boolean modifierAdressePatient(String adresse) {
        if (!(utilisateurConnecte instanceof Patient p) || !champValide(adresse)) 
            return false;
        
        p.setAdresse(adresse.trim());
        return true;
    }

    /*
     * Modifie le lieu de travail d'un personnel de santé
     */
    public boolean modifierLieuTravail(String adresse) {
        if (!(utilisateurConnecte instanceof Personnel p) || !champValide(adresse)) 
            return false;
        
        p.setAdresse(adresse.trim());
        return true;
    }

    /*
     * Modifie l'iban d'un médecin ou d'un patient santé+
     */
    public boolean modifierIbanConnecte(String iban) {
        if (!ibanValide(iban)) 
            return false;
        
        String nettoye = iban.replaceAll("\\s+", "").toUpperCase();

        if (utilisateurConnecte instanceof Personnel p) {
            p.setIban(nettoye);
            return true;
        }

        if (utilisateurConnecte instanceof Patient p && p.estSantePlus()) {
            p.setIban(nettoye);
            return true;
        }

        return false;
    }

    /*
     * Modifie les informations mutuelle et sécu sociale avec consentement d'un patient santé+
     */
    public boolean modifierInfosSantePatient(String mutuelle, String numeroSecu, boolean consentementSante) {
        if (!(utilisateurConnecte instanceof Patient p) || !p.estSantePlus() || !consentementSante) 
            return false;
        
        if (!champValide(mutuelle) || !numeroSecuValide(numeroSecu)) 
            return false;
        
        p.setMutuelle(mutuelle.trim());
        p.setNumeroSecu(numeroSecu.replaceAll("\\s+", "").toUpperCase());

        if (p.getDateConsentementSante() == null) 
            p.setDateConsentementSante(LocalDateTime.now());
        
        return true;
    }

    /*
     * Retire le consentement d'un patient concernant la conservation de ses données
     */
    public boolean retirerConsentementSante() {
        if (!(utilisateurConnecte instanceof Patient p))
            return false;

        p.setDateConsentementSante(null);

        // si on retire le consentement les infos sont automatiquement supprimées
        p.setMutuelle(null);
        p.setNumeroSecu(null);

        return true;
    }

    /*----------------------------------*/
    /* Méthodes de validation de champs */
    /*----------------------------------*/

    public boolean champValide(String valeur) {
        // permet par défaut de dire qu'un champ doit forcément être rempli et faire 3 caractères au moins 
        return valeur != null && valeur.trim().length() >= 3;
    }

    public boolean emailValide(String email) {
        // un mail doit juste contenir un @
        return champValide(email) && email.contains("@");
    }

    public boolean rppsValide(String rpps) {
        // rpps constituer uniquement 11 chiffres 
        return rpps != null && rpps.trim().matches("\\d{11}");
    }

    /*----------------------------------------*/
    /* Méthodes de vérification d'utilisateur */
    /*----------------------------------------*/

    /*
     * Regarde si un utilisateur existe déjà avec ce mail 
     */
    private boolean existeAvecEmail(String email) {
        if (email == null)
            return false;

        return utilisateurs.stream().anyMatch(u -> email.trim().equalsIgnoreCase(u.getEmail()));
    }

    /*
     * Vérifie si un médecin existe déjà avec le même rpps
     */
    private boolean existeAvecRpps(String rpps) {
        if (rpps == null) 
            return false;
        
        return listerParType(Personnel.class).stream().anyMatch(p -> rpps.trim().equals(p.getNumeroRpps()));
    }

    /*
     * Méthode permettant de tester le mot de passe en appelant la méthode de la classe Utilisateur
     */
    public boolean verifierMotDePasse(Utilisateur u, String motDePasse) {
        return u != null && u.verifierMotDePasse(motDePasse);
    }

    /*
     * Méthode testant de tester le format de l'iban
     */
    public boolean ibanValide(String iban) {
        if (iban == null) 
            return false;
        
        String nettoye = iban.replaceAll("\\s+", "").toUpperCase();
        return nettoye.matches("FR[0-9]{12}[A-Z0-9]{11}[0-9]{2}");
    }

    /*
     * Méthode testant de tester le format du numéro de sécu
     */
    public boolean numeroSecuValide(String numeroSecu) {
        if (numeroSecu == null) 
            return false;
        
        String nettoye = numeroSecu.replaceAll("\\s+", "").toUpperCase();

        // 15 caractères : sexe (1/2), année/mois (4), département (2 ou 2A/2B), fin (8)
        return nettoye.matches("[12]\\d{4}(2[AB]|\\d{2})\\d{8}");
    }

    /*-----------------------------------*/
    /* Méthodes de connexion utilisateur */
    /*-----------------------------------*/

    /*
     * Attribut l'utilisateur qui vient de se connecter à la session
     */
    public boolean connecter(Utilisateur u, String motDePasse) {
        if (!verifierMotDePasse(u, motDePasse)) 
            return false;
        
        this.utilisateurConnecte = u;
        return true;
    }

    /*
     * Deconnecte l'utilisateur actif
     */
    public void deconnecter() {
        System.out.println("Deconnexion utilisateur ...");
        utilisateurConnecte = null;
    }

    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public boolean estConnecte() {
        return utilisateurConnecte != null;
    }

    /*-----------------------------------------*/
    /* Méthodes de récupération d'utilisateurs */
    /*-----------------------------------------*/

    /*
     * Trouve tous les comptes associés à un mail (ex: Patient + Medecin)
     */
    public List<Utilisateur> trouverComptesParEmail(String email) {
        if (email == null) 
            return List.of();
        
        return utilisateurs.stream().filter(u -> email.trim().equalsIgnoreCase(u.getEmail())).toList();
    }

    /*
     * Effectue une copie de la liste complète des utilisateurs
     */
    public List<Utilisateur> getUtilisateurs() {
        return List.copyOf(utilisateurs);
    }

    /*
     * Méthode permettant de récupéré une liste de sous utilisteurs. (Ex: Patient, Médecin ...)
     */
    public <T extends Utilisateur> List<T> listerParType(Class<T> type) {
        return utilisateurs.stream()
            .filter(u -> type.isInstance(u))
            .map(u -> type.cast(u)) // cast l'utilisateur (Utilisateur) en sous utilisateur (ex: Patient)
            .toList();
    }

}
