package doctopaslibre.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.Border;

/**
 * Palette claire et composants Swing réutilisables pour une interface épurée.
 */
public final class Theme {

    public static final Color FOND = new Color(245, 248, 252);
    public static final Color CARTE = Color.WHITE;
    public static final Color BORDURE = new Color(221, 229, 240);
    public static final Color PRIMAIRE = new Color(26, 115, 232);
    public static final Color PRIMAIRE_SURVOL = new Color(21, 97, 198);
    public static final Color SECONDAIRE_FOND = new Color(238, 243, 251);
    public static final Color SECONDAIRE_SURVOL = new Color(224, 233, 246);
    public static final Color TEXTE = new Color(30, 41, 59);
    public static final Color TEXTE_ATTENUE = new Color(100, 116, 139);
    public static final Color ERREUR = new Color(220, 38, 38);
    public static final Color SUCCES = new Color(22, 163, 74);

    public static final Font FONT_TITRE = new Font("SansSerif", Font.BOLD, 28);
    public static final Font FONT_SOUS_TITRE = new Font("SansSerif", Font.PLAIN, 16);
    public static final Font FONT_LABEL = new Font("SansSerif", Font.BOLD, 14);
    public static final Font FONT_CHAMP = new Font("SansSerif", Font.PLAIN, 16);
    public static final Font FONT_BOUTON = new Font("SansSerif", Font.BOLD, 15);

    private static final int RAYON_BOUTON = 16;

    private Theme() {
    }

    public static JPanel creerCarte(int largeurMax) {
        JPanel carte = new JPanel();
        carte.setBackground(CARTE);
        Border ligne = BorderFactory.createLineBorder(BORDURE, 1);
        Border marge = BorderFactory.createEmptyBorder(34, 42, 34, 42);
        carte.setBorder(BorderFactory.createCompoundBorder(ligne, marge));
        if (largeurMax > 0) {
            carte.setMaximumSize(new Dimension(largeurMax, Integer.MAX_VALUE));
        }
        return carte;
    }

    public static JButton creerBoutonPrimaire(String texte) {
        return creerBoutonArrondi(texte, PRIMAIRE, PRIMAIRE_SURVOL, Color.WHITE);
    }

    public static JButton creerBoutonSecondaire(String texte) {
        return creerBoutonArrondi(texte, SECONDAIRE_FOND, SECONDAIRE_SURVOL, TEXTE);
    }

    private static JButton creerBoutonArrondi(String texte, Color fond, Color fondSurvol, Color couleurTexte) {
        JButton btn = new JButton(texte) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? fondSurvol : fond);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), RAYON_BOUTON, RAYON_BOUTON);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BOUTON);
        btn.setForeground(couleurTexte);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setRolloverEnabled(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        return btn;
    }

    public static JTextField creerChampTexte() {
        JTextField champ = new JTextField(24);
        stylerChamp(champ);
        return champ;
    }

    public static JPasswordField creerChampMotDePasse() {
        JPasswordField champ = new JPasswordField(24);
        stylerChamp(champ);
        return champ;
    }

    public static void stylerChamp(JComponent champ) {
        champ.setFont(FONT_CHAMP);
        champ.setForeground(TEXTE);
        champ.setBackground(Color.WHITE);
        Border ligne = BorderFactory.createLineBorder(BORDURE, 1);
        Border marge = BorderFactory.createEmptyBorder(10, 12, 10, 12);
        champ.setBorder(BorderFactory.createCompoundBorder(ligne, marge));
    }

    public static JLabel creerLabelChamp(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXTE);
        return label;
    }
}
