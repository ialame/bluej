import java.util.Arrays;

/**
 * Classe représentant une matrice en dimension arbitraire
 * 
 * @author Ibrahim
 * @version 2024
 */
public class Matrice {
    // Attribut : tableau 2D des coefficients de la matrice
    private double[][] coefficients;
    
    /**
     * Constructeur créant une matrice nulle de dimensions données
     * @param pNbLignes le nombre de lignes
     * @param pNbColonnes le nombre de colonnes
     */
    public Matrice(final int pNbLignes, final int pNbColonnes) {
        coefficients = new double[pNbLignes][pNbColonnes];
        for (int i = 0; i < pNbLignes; i++) {
            Arrays.fill(coefficients[i], 0.0);
        }
    }
    
    /**
     * Constructeur de copie
     * @param pMatrice la matrice à copier
     */
    public Matrice(final Matrice pMatrice) {
        int nbLignes = pMatrice.getNbLignes();
        int nbColonnes = pMatrice.getNbColonnes();
        coefficients = new double[nbLignes][nbColonnes];
        
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                coefficients[i][j] = pMatrice.coefficients[i][j];
            }
        }
    }
    
    /**
     * Retourne le nombre de lignes de la matrice
     * @return le nombre de lignes
     */
    public int getNbLignes() {
        return coefficients.length;
    }
    
    /**
     * Retourne le nombre de colonnes de la matrice
     * @return le nombre de colonnes
     */
    public int getNbColonnes() {
        return coefficients.length > 0 ? coefficients[0].length : 0;
    }
    
    /**
     * Retourne le coefficient à la position donnée
     * @param pLigne l'indice de la ligne
     * @param pColonne l'indice de la colonne
     * @return la valeur du coefficient
     */
    public double getCoefficient(final int pLigne, final int pColonne) {
        if (pLigne < 0 || pLigne >= getNbLignes() || pColonne < 0 || pColonne >= getNbColonnes()) {
            System.err.println("Erreur: indices invalides");
            return 0.0;
        }
        return coefficients[pLigne][pColonne];
    }
    
    /**
     * Modifie le coefficient à la position donnée
     * @param pLigne l'indice de la ligne
     * @param pColonne l'indice de la colonne
     * @param pValeur la nouvelle valeur
     */
    public void setCoefficient(final int pLigne, final int pColonne, final double pValeur) {
        if (pLigne < 0 || pLigne >= getNbLignes() || pColonne < 0 || pColonne >= getNbColonnes()) {
            System.err.println("Erreur: indices invalides");
            return;
        }
        coefficients[pLigne][pColonne] = pValeur;
    }
    
    /**
     * Retourne la ligne à l'indice donné sous forme de vecteur
     * @param pLigne l'indice de la ligne
     * @return un vecteur contenant les valeurs de la ligne
     */
    public Vecteur getVecteurLigne(final int pLigne) {
        if (pLigne < 0 || pLigne >= getNbLignes()) {
            System.err.println("Erreur: indice de ligne invalide");
            return null;
        }
        
        Vecteur resultat = new Vecteur(getNbColonnes());
        for (int j = 0; j < getNbColonnes(); j++) {
            resultat.setCoordonnee(j, coefficients[pLigne][j]);
        }
        return resultat;
    }
    
    /**
     * Retourne la colonne à l'indice donné sous forme de vecteur
     * @param pColonne l'indice de la colonne
     * @return un vecteur contenant les valeurs de la colonne
     */
    public Vecteur getVecteurColonne(final int pColonne) {
        if (pColonne < 0 || pColonne >= getNbColonnes()) {
            System.err.println("Erreur: indice de colonne invalide");
            return null;
        }
        
        Vecteur resultat = new Vecteur(getNbLignes());
        for (int i = 0; i < getNbLignes(); i++) {
            resultat.setCoordonnee(i, coefficients[i][pColonne]);
        }
        return resultat;
    }
    
    /**
     * Multiplie la matrice par un vecteur
     * @param pVecteur le vecteur à multiplier
     * @return le vecteur résultat
     */
    public Vecteur multiplicationVectorielle(final Vecteur pVecteur) {
        if (pVecteur.getDimension() != getNbColonnes()) {
            System.err.println("Erreur: dimensions incompatibles");
            return null;
        }
        
        Vecteur resultat = new Vecteur(getNbLignes());
        for (int i = 0; i < getNbLignes(); i++) {
            double somme = 0.0;
            for (int j = 0; j < getNbColonnes(); j++) {
                somme += coefficients[i][j] * pVecteur.getCoordonnee(j);
            }
            resultat.setCoordonnee(i, somme);
        }
        return resultat;
    }
    
    /**
     * Transforme la matrice en matrice identité
     */
    public void setIdentite() {
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < getNbColonnes(); j++) {
                coefficients[i][j] = (i == j) ? 1.0 : 0.0;
            }
        }
    }
    
    /**
     * Transforme la matrice en matrice d'homothétie
     * @param pFacteur le facteur d'homothétie
     */
    public void setHomothetie(final double pFacteur) {
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < getNbColonnes(); j++) {
                coefficients[i][j] = (i == j) ? pFacteur : 0.0;
            }
        }
    }
    
    /**
     * Transforme la matrice en matrice de symétrie centrale
     */
    public void setSymetrieCentrale() {
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < getNbColonnes(); j++) {
                coefficients[i][j] = (i == j) ? -1.0 : 0.0;
            }
        }
    }
    
    /**
     * Transforme la matrice en matrice de réflexion par rapport à Ox (2D)
     */
    public void setReflexionOx() {
        if (getNbLignes() != 2 || getNbColonnes() != 2) {
            System.err.println("Erreur: matrice 2x2 requise");
            return;
        }
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[1][0] = 0.0;
        coefficients[1][1] = -1.0;
    }
    
    /**
     * Transforme la matrice en matrice de réflexion par rapport au plan xOy (3D)
     */
    public void setReflexionOxOy() {
        if (getNbLignes() != 3 || getNbColonnes() != 3) {
            System.err.println("Erreur: matrice 3x3 requise");
            return;
        }
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 1.0;
        coefficients[1][2] = 0.0;
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = -1.0;
    }
    
    /**
     * Transforme la matrice en matrice de rotation 2D
     * @param pAngle l'angle de rotation en radians
     */
    public void setRotation2d(final double pAngle) {
        if (getNbLignes() != 2 || getNbColonnes() != 2) {
            System.err.println("Erreur: matrice 2x2 requise");
            return;
        }
        
        double cos = Math.cos(pAngle);
        double sin = Math.sin(pAngle);
        
        coefficients[0][0] = cos;
        coefficients[0][1] = -sin;
        coefficients[1][0] = sin;
        coefficients[1][1] = cos;
    }
    
    /**
     * Transforme la matrice en matrice de rotation 3D autour de l'axe Ox
     * @param pAngle l'angle de rotation en radians
     */
    public void setRotation3dOx(final double pAngle) {
        if (getNbLignes() != 3 || getNbColonnes() != 3) {
            System.err.println("Erreur: matrice 3x3 requise");
            return;
        }
        
        double cos = Math.cos(pAngle);
        double sin = Math.sin(pAngle);
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[1][0] = 0.0;
        coefficients[1][1] = cos;
        coefficients[1][2] = -sin;
        coefficients[2][0] = 0.0;
        coefficients[2][1] = sin;
        coefficients[2][2] = cos;
    }
    
    /**
     * Calcule le produit matriciel avec une autre matrice
     * @param pMatrice la matrice à multiplier
     * @return la matrice résultat, ou null si incompatible
     */
    public Matrice produitMatriciel(final Matrice pMatrice) {
        if (getNbColonnes() != pMatrice.getNbLignes()) {
            return null;
        }
        
        Matrice resultat = new Matrice(getNbLignes(), pMatrice.getNbColonnes());
        
        for (int i = 0; i < getNbLignes(); i++) {
            for (int j = 0; j < pMatrice.getNbColonnes(); j++) {
                double somme = 0.0;
                for (int k = 0; k < getNbColonnes(); k++) {
                    somme += coefficients[i][k] * pMatrice.coefficients[k][j];
                }
                resultat.setCoefficient(i, j, somme);
            }
        }
        
        return resultat;
    }
    
    /**
     * Transforme la matrice en matrice d'homothétie homogène 3D
     * @param pFacteur le facteur d'homothétie
     */
    public void setHomothetieHomogene3d(final double pFacteur) {
        if (getNbLignes() != 4 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 4x4 requise");
            return;
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                coefficients[i][j] = (i == j) ? pFacteur : 0.0;
            }
        }
        
        // Dernière ligne
        coefficients[3][0] = 0.0;
        coefficients[3][1] = 0.0;
        coefficients[3][2] = 0.0;
        coefficients[3][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de translation homogène 3D
     * @param pVecteur le vecteur de translation
     */
    public void setTranslationHomogene3d(final Vecteur pVecteur) {
        if (getNbLignes() != 4 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 4x4 requise");
            return;
        }
        
        if (pVecteur.getDimension() < 3) {
            System.err.println("Erreur: vecteur de dimension au moins 3 requis");
            return;
        }
        
        // Matrice identité avec translation dans la dernière colonne
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = pVecteur.getCoordonnee(0);
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 1.0;
        coefficients[1][2] = 0.0;
        coefficients[1][3] = pVecteur.getCoordonnee(1);
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 1.0;
        coefficients[2][3] = pVecteur.getCoordonnee(2);
        
        coefficients[3][0] = 0.0;
        coefficients[3][1] = 0.0;
        coefficients[3][2] = 0.0;
        coefficients[3][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de rotation homogène 3D autour de Ox
     * @param pAngle l'angle de rotation en radians
     */
    public void setRotationOxHomogene3d(final double pAngle) {
        if (getNbLignes() != 4 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 4x4 requise");
            return;
        }
        
        double cos = Math.cos(pAngle);
        double sin = Math.sin(pAngle);
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = cos;
        coefficients[1][2] = -sin;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = sin;
        coefficients[2][2] = cos;
        coefficients[2][3] = 0.0;
        
        coefficients[3][0] = 0.0;
        coefficients[3][1] = 0.0;
        coefficients[3][2] = 0.0;
        coefficients[3][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de rotation homogène 3D autour de Oy
     * @param pAngle l'angle de rotation en radians
     */
    public void setRotationOyHomogene3d(final double pAngle) {
        if (getNbLignes() != 4 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 4x4 requise");
            return;
        }
        
        double cos = Math.cos(pAngle);
        double sin = Math.sin(pAngle);
        
        coefficients[0][0] = cos;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = sin;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 1.0;
        coefficients[1][2] = 0.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = -sin;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = cos;
        coefficients[2][3] = 0.0;
        
        coefficients[3][0] = 0.0;
        coefficients[3][1] = 0.0;
        coefficients[3][2] = 0.0;
        coefficients[3][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de rotation homogène 3D autour de Oz
     * @param pAngle l'angle de rotation en radians
     */
    public void setRotationOzHomogene3d(final double pAngle) {
        if (getNbLignes() != 4 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 4x4 requise");
            return;
        }
        
        double cos = Math.cos(pAngle);
        double sin = Math.sin(pAngle);
        
        coefficients[0][0] = cos;
        coefficients[0][1] = -sin;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = sin;
        coefficients[1][1] = cos;
        coefficients[1][2] = 0.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 1.0;
        coefficients[2][3] = 0.0;
        
        coefficients[3][0] = 0.0;
        coefficients[3][1] = 0.0;
        coefficients[3][2] = 0.0;
        coefficients[3][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de projection orthogonale sur xOy (homogène 3D)
     */
    public void setProjectionOrthoOxyHomogene3d() {
        if (getNbLignes() != 3 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 3x4 requise");
            return;
        }
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 1.0;
        coefficients[1][2] = 0.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 0.0;
        coefficients[2][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de projection orthogonale sur xOz (homogène 3D)
     */
    public void setProjectionOrthoOxzHomogene3d() {
        if (getNbLignes() != 3 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 3x4 requise");
            return;
        }
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 0.0;
        coefficients[1][2] = 1.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 0.0;
        coefficients[2][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de projection orthogonale sur yOz (homogène 3D)
     */
    public void setProjectionOrthoOyzHomogene3d() {
        if (getNbLignes() != 3 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 3x4 requise");
            return;
        }
        
        coefficients[0][0] = 0.0;
        coefficients[0][1] = 1.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 0.0;
        coefficients[1][2] = 1.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 0.0;
        coefficients[2][3] = 1.0;
    }
    
    /**
     * Transforme la matrice en matrice de projection perspective sur xOy (homogène 3D)
     * @param pDistance la distance de l'observateur au plan de projection
     */
    public void setProjectionPerspectiveOxyHomogene3d(final double pDistance) {
        if (getNbLignes() != 3 || getNbColonnes() != 4) {
            System.err.println("Erreur: matrice 3x4 requise");
            return;
        }
        
        coefficients[0][0] = 1.0;
        coefficients[0][1] = 0.0;
        coefficients[0][2] = 0.0;
        coefficients[0][3] = 0.0;
        
        coefficients[1][0] = 0.0;
        coefficients[1][1] = 1.0;
        coefficients[1][2] = 0.0;
        coefficients[1][3] = 0.0;
        
        coefficients[2][0] = 0.0;
        coefficients[2][1] = 0.0;
        coefficients[2][2] = 1.0 / pDistance;
        coefficients[2][3] = 0.0;
    }
    
    /**
     * Représentation textuelle de la matrice
     * @return une chaîne représentant la matrice
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < getNbLignes(); i++) {
            sb.append("[");
            for (int j = 0; j < getNbColonnes(); j++) {
                sb.append(coefficients[i][j]);
                if (j < getNbColonnes() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            if (i < getNbLignes() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}