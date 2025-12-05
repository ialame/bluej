/**
 * Classe représentant un vecteur dans l'espace euclidien de dimension 2.
 * Un vecteur en 2D est défini par ses coordonnées x et y.
 * 
 * @author Votre nom
 * @version 1.0
 */
public class VecteurEn2d {
    
    // Attributs privés représentant les coordonnées du vecteur
    private double x;
    private double y;
    
    /**
     * Constructeur à 2 paramètres créant un vecteur avec les coordonnées spécifiées.
     * @param pX la coordonnée en x du vecteur
     * @param pY la coordonnée en y du vecteur
     */
    public VecteurEn2d(final double pX, final double pY) {
        this.x = pX;
        this.y = pY;
    }
    
    /**
     * Constructeur par recopie créant une copie d'un vecteur existant.
     * @param pVecteur le vecteur à copier
     */
    public VecteurEn2d(final VecteurEn2d pVecteur) {
        this.x = pVecteur.x;
        this.y = pVecteur.y;
    }
    
    /**
     * Accesseur retournant la coordonnée x du vecteur.
     * @return la coordonnée x
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Accesseur retournant la coordonnée y du vecteur.
     * @return la coordonnée y
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Calcule et retourne la norme (longueur) du vecteur.
     * La norme est calculée avec la formule : ?(x² + y²)
     * @return la norme du vecteur
     */
    public double norme() {
        return Math.sqrt(x * x + y * y);
    }
    
    /**
     * Multiplie le vecteur courant par un scalaire.
     * Cette opération modifie le vecteur en place.
     * @param scalaire le coefficient multiplicateur
     */
    public void multiplicationScalaire(final double scalaire) {
        this.x = this.x * scalaire;
        this.y = this.y * scalaire;
    }
    
    /**
     * Ajoute un vecteur au vecteur courant (somme vectorielle).
     * Cette opération modifie le vecteur courant en place.
     * @param pVecteur le vecteur à ajouter
     */
    public void sommeVectorielle(final VecteurEn2d pVecteur) {
        this.x = this.x + pVecteur.x;
        this.y = this.y + pVecteur.y;
    }
    
    /**
     * Calcule le produit scalaire entre le vecteur courant et un autre vecteur.
     * Le produit scalaire est calculé avec la formule : x1*x2 + y1*y2
     * @param pVecteur l'autre vecteur
     * @return le produit scalaire
     */
    public double produitScalaire(final VecteurEn2d pVecteur) {
        return this.x * pVecteur.x + this.y * pVecteur.y;
    }
    
    /**
     * Vérifie si le vecteur courant est orthogonal à un autre vecteur.
     * Deux vecteurs sont orthogonaux si leur produit scalaire est nul (proche de 0).
     * Cette méthode utilise une tolérance pour gérer les erreurs d'arrondi.
     * @param pVecteur l'autre vecteur
     * @return true si les vecteurs sont orthogonaux, false sinon
     */
    public boolean estOrthogonal(final VecteurEn2d pVecteur) {
        double produit = this.produitScalaire(pVecteur);
        // Utilisation d'une tolérance pour gérer les erreurs d'arrondi
        return approche(produit, 0.0, 1e-9, 1e-9);
    }
    
    /**
     * Retourne un vecteur orthogonal au vecteur courant.
     * Si le vecteur courant est (x, y), un vecteur orthogonal est (-y, x).
     * Si le vecteur courant est nul, retourne le vecteur nul.
     * @return un vecteur orthogonal au vecteur courant
     */
    public VecteurEn2d obtenirVectOrthogonal() {
        // Un vecteur orthogonal à (x, y) est (-y, x)
        return new VecteurEn2d(-this.y, this.x);
    }
    
    /**
     * Vérifie si le vecteur courant est colinéaire à un autre vecteur.
     * Deux vecteurs sont colinéaires si leur produit vectoriel est nul.
     * En 2D, le produit vectoriel est : x1*y2 - y1*x2
     * @param pVecteur l'autre vecteur
     * @return true si les vecteurs sont colinéaires, false sinon
     */
    public boolean estColineaire(final VecteurEn2d pVecteur) {
        // Deux vecteurs sont colinéaires si x1*y2 - y1*x2 = 0
        double produitVectoriel = this.x * pVecteur.y - this.y * pVecteur.x;
        return approche(produitVectoriel, 0.0, 1e-9, 1e-9);
    }
    
    /**
     * Calcule la distance entre le point représenté par le vecteur courant
     * et le point représenté par un autre vecteur.
     * La distance est la norme du vecteur différence.
     * @param pVecteur l'autre point
     * @return la distance entre les deux points
     */
    public double distanceA(final VecteurEn2d pVecteur) {
        // Distance = norme du vecteur (pVecteur - this)
        double dx = pVecteur.x - this.x;
        double dy = pVecteur.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Vérifie si les segments BA et BC sont orthogonaux en B.
     * B est le vecteur courant, A est pVecteurA, C est pVecteurC.
     * @param pVecteurA le point A
     * @param pVecteurC le point C
     * @return true si les segments sont orthogonaux en B, false sinon
     */
    public boolean segmentsSontOrthogonaux(final VecteurEn2d pVecteurA, 
                                           final VecteurEn2d pVecteurC) {
        // Créer les vecteurs BA et BC
        // BA = A - B (B est this)
        VecteurEn2d vecteurBA = new VecteurEn2d(
            pVecteurA.x - this.x, 
            pVecteurA.y - this.y
        );
        
        // BC = C - B
        VecteurEn2d vecteurBC = new VecteurEn2d(
            pVecteurC.x - this.x, 
            pVecteurC.y - this.y
        );
        
        // Vérifier si BA et BC sont orthogonaux
        return vecteurBA.estOrthogonal(vecteurBC);
    }
    
    /**
     * Méthode statique vérifiant si deux valeurs sont approximativement égales.
     * Cette méthode utilise une tolérance relative et absolue pour comparer les valeurs.
     * @param a la première valeur
     * @param b la deuxième valeur
     * @param epsilon_rel la tolérance relative
     * @param epsilon_abs la tolérance absolue
     * @return true si les valeurs sont approximativement égales, false sinon
     */
    public static boolean approche(double a, double b, 
                                   double epsilon_rel, double epsilon_abs) {
        double diff = Math.abs(a - b);
        double max_val = Math.max(Math.abs(a), Math.abs(b));
        double tolerance = Math.max(max_val * epsilon_rel, epsilon_abs);
        return diff <= tolerance;
    }
    
    /**
     * Retourne une représentation textuelle du vecteur.
     * @return une chaîne de caractères représentant le vecteur
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}