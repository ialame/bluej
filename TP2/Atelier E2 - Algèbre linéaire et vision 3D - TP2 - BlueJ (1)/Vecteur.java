import java.util.Arrays;

/**
 * Classe représentant un vecteur en dimension arbitraire
 * 
 * @author Votre Nom
 * @version 2024
 */
public class Vecteur {
    // Attribut : tableau des coordonnées du vecteur
    private double[] coordonnees;
    
    /**
     * Constructeur créant un vecteur nul de dimension donnée
     * @param pn la dimension du vecteur (minimum 2)
     */
    public Vecteur(final int pn) {
        // Vérifier que la dimension est au moins 2
        int dimension = pn < 2 ? 2 : pn;
        
        // Allouer et initialiser le tableau à zéro
        coordonnees = new double[dimension];
        Arrays.fill(coordonnees, 0.0);
    }
    
    /**
     * Constructeur de copie
     * @param pVecteur le vecteur à copier
     */
    public Vecteur(final Vecteur pVecteur) {
        // Copier le tableau de coordonnées
        coordonnees = Arrays.copyOf(pVecteur.coordonnees, pVecteur.coordonnees.length);
    }
    
    /**
     * Retourne la dimension du vecteur
     * @return la dimension
     */
    public int getDimension() {
        return coordonnees.length;
    }
    
    /**
     * Retourne la coordonnée à l'indice donné
     * @param pi l'indice de la coordonnée
     * @return la valeur de la coordonnée
     */
    public double getCoordonnee(final int pi) {
        // Vérifier la validité de l'indice
        if (pi < 0 || pi >= coordonnees.length) {
            System.err.println("Erreur: indice " + pi + " invalide pour un vecteur de dimension " + coordonnees.length);
            return 0.0;
        }
        return coordonnees[pi];
    }
    
    /**
     * Modifie la coordonnée à l'indice donné
     * @param pi l'indice de la coordonnée
     * @param pCoordonnee la nouvelle valeur
     */
    public void setCoordonnee(final int pi, final double pCoordonnee) {
        // Vérifier la validité de l'indice
        if (pi < 0 || pi >= coordonnees.length) {
            System.err.println("Erreur: indice " + pi + " invalide pour un vecteur de dimension " + coordonnees.length);
            return;
        }
        coordonnees[pi] = pCoordonnee;
    }
    
    /**
     * Retourne la première coordonnée (x)
     * @return la coordonnée x
     */
    public double getX() {
        return coordonnees[0];
    }
    
    /**
     * Retourne la deuxième coordonnée (y)
     * @return la coordonnée y
     */
    public double getY() {
        return coordonnees[1];
    }
    
    /**
     * Multiplie le vecteur courant par un scalaire
     * @param scalaire le scalaire multiplicateur
     */
    public void multiplicationScalaire(final double scalaire) {
        for (int i = 0; i < coordonnees.length; i++) {
            coordonnees[i] *= scalaire;
        }
    }
    
    /**
     * Calcule et retourne la norme du vecteur
     * @return la norme du vecteur
     */
    public double norme() {
        double sommeCarres = 0.0;
        for (int i = 0; i < coordonnees.length; i++) {
            sommeCarres += coordonnees[i] * coordonnees[i];
        }
        return Math.sqrt(sommeCarres);
    }
    
    /**
     * Normalise le vecteur courant (le transforme en vecteur unitaire)
     */
    public void normaliser() {
        double n = norme();
        if (n != 0) {
            for (int i = 0; i < coordonnees.length; i++) {
                coordonnees[i] /= n;
            }
        }
    }
    
    /**
     * Ajoute un vecteur au vecteur courant
     * @param pVecteur le vecteur à ajouter
     */
    public void sommeVectorielle(final Vecteur pVecteur) {
        // Vérifier que les dimensions sont compatibles
        if (pVecteur.getDimension() != this.getDimension()) {
            System.err.println("Erreur: impossible de sommer des vecteurs de dimensions différentes");
            return;
        }
        
        for (int i = 0; i < coordonnees.length; i++) {
            coordonnees[i] += pVecteur.coordonnees[i];
        }
    }
    
    /**
     * Calcule le produit scalaire avec un autre vecteur
     * @param pVecteur l'autre vecteur
     * @return le produit scalaire
     */
    public double produitScalaire(final Vecteur pVecteur) {
        // Vérifier que les dimensions sont compatibles
        if (pVecteur.getDimension() != this.getDimension()) {
            System.err.println("Erreur: impossible de calculer le produit scalaire de vecteurs de dimensions différentes");
            return 0.0;
        }
        
        double resultat = 0.0;
        for (int i = 0; i < coordonnees.length; i++) {
            resultat += coordonnees[i] * pVecteur.coordonnees[i];
        }
        return resultat;
    }
    
    /**
     * Calcule le produit vectoriel en 3D
     * @param pVecteur l'autre vecteur
     * @return le vecteur résultant du produit vectoriel, ou null si non applicable
     */
    public Vecteur produitVectoriel3d(final Vecteur pVecteur) {
        // Vérifier que les deux vecteurs sont en dimension 3
        if (this.getDimension() != 3 || pVecteur.getDimension() != 3) {
            return null;
        }
        
        Vecteur resultat = new Vecteur(3);
        
        // Formule du produit vectoriel: u ∧ v
        // x = yu*zv - yv*zu
        // y = zu*xv - zv*xu
        // z = xu*yv - xv*yu
        resultat.setCoordonnee(0, coordonnees[1] * pVecteur.coordonnees[2] - pVecteur.coordonnees[1] * coordonnees[2]);
        resultat.setCoordonnee(1, coordonnees[2] * pVecteur.coordonnees[0] - pVecteur.coordonnees[2] * coordonnees[0]);
        resultat.setCoordonnee(2, coordonnees[0] * pVecteur.coordonnees[1] - pVecteur.coordonnees[0] * coordonnees[1]);
        
        return resultat;
    }
    
    /**
     * Teste si le vecteur est orthogonal à un autre vecteur
     * @param pVecteur l'autre vecteur
     * @return true si les vecteurs sont orthogonaux
     */
    public boolean estOrthogonal(final Vecteur pVecteur) {
        double prodScal = produitScalaire(pVecteur);
        return approche(prodScal, 0.0, 1e-9, 1e-5);
    }
    
    /**
     * Teste si le vecteur est colinéaire à un autre vecteur
     * @param pVecteur l'autre vecteur
     * @return true si les vecteurs sont colinéaires
     */
    public boolean estColineaire(final Vecteur pVecteur) {
        // Vérifier que les dimensions sont compatibles
        if (pVecteur.getDimension() != this.getDimension()) {
            return false;
        }
        
        // Deux vecteurs sont colinéaires si leur produit vectoriel est nul
        // ou si l'un est le vecteur nul
        // Pour n dimensions: vérifier que u ∧ v = 0 pour toutes les paires de coordonnées
        
        // Cas particulier: si l'un des vecteurs est nul
        if (approche(this.norme(), 0.0, 1e-9, 1e-5) || approche(pVecteur.norme(), 0.0, 1e-9, 1e-5)) {
            return true;
        }
        
        // Trouver la première coordonnée non nulle
        int premierNonNul = -1;
        for (int i = 0; i < coordonnees.length; i++) {
            if (!approche(coordonnees[i], 0.0, 1e-9, 1e-5)) {
                premierNonNul = i;
                break;
            }
        }
        
        if (premierNonNul == -1) {
            return true; // Vecteur nul
        }
        
        // Calculer le rapport k = v[i] / u[i]
        double k = pVecteur.coordonnees[premierNonNul] / coordonnees[premierNonNul];
        
        // Vérifier que toutes les autres coordonnées respectent v[i] = k * u[i]
        for (int i = 0; i < coordonnees.length; i++) {
            if (!approche(pVecteur.coordonnees[i], k * coordonnees[i], 1e-9, 1e-5)) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Teste si trois vecteurs sont coplanaires en 3D
     * @param pVecteur2 le deuxième vecteur
     * @param pVecteur3 le troisième vecteur
     * @return true si les trois vecteurs sont coplanaires
     */
    public boolean estCoplanaire3d(final Vecteur pVecteur2, final Vecteur pVecteur3) {
        // Trois vecteurs u, v, w sont coplanaires si u · (v ∧ w) = 0
        // Le produit vectoriel v ∧ w donne un vecteur normal au plan défini par v et w
        // Si u est dans ce plan, il sera orthogonal à ce vecteur normal
        
        Vecteur normal = pVecteur2.produitVectoriel3d(pVecteur3);
        
        if (normal == null) {
            return false;
        }
        
        return this.estOrthogonal(normal);
    }
    
    /**
     * Teste si deux nombres sont approximativement égaux
     * @param a premier nombre
     * @param b deuxième nombre
     * @param epsilon_rel précision relative
     * @param epsilon_abs précision absolue
     * @return true si les nombres sont approximativement égaux
     */
    private boolean approche(double a, double b, double epsilon_rel, double epsilon_abs) {
        double diff = Math.abs(a - b);
        
        // Test avec epsilon absolu
        if (diff <= epsilon_abs) {
            return true;
        }
        
        // Test avec epsilon relatif
        double max = Math.max(Math.abs(a), Math.abs(b));
        return diff <= epsilon_rel * max;
    }
    
    /**
     * Normalise le vecteur en coordonnées homogènes
     * Divise toutes les coordonnées par la dernière coordonnée
     */
    public void normaliseHomogene() {
        if (coordonnees.length < 2) {
            return;
        }
        
        double derniere = coordonnees[coordonnees.length - 1];
        
        if (derniere != 0) {
            for (int i = 0; i < coordonnees.length; i++) {
                coordonnees[i] /= derniere;
            }
        }
    }
    
    /**
     * Représentation textuelle du vecteur
     * @return une chaîne représentant le vecteur
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < coordonnees.length; i++) {
            sb.append(coordonnees[i]);
            if (i < coordonnees.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }
}