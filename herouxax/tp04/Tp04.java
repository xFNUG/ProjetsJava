package herouxax.tp04;
 
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Scanner;
import commun.Outils;
 
public class Tp04 {
    @Test void test11() {
        int[] pointsO = new int[] {  0,  1,  3,  5,  7,  9, 11, 15, 20, 25,
                                   30, 35, 40, 50, 60, 70, 85,100,150,300};
        int[] pointsA = new int[] {  0,  1,  3,  5,  7,  3, 11, 15, 20, 25,
                                   30, 20, 40, 50, 60, 70, 50,100,150,300};
        ajustePoints(pointsO, false);
        assertArrayEquals(pointsA, pointsO);
    }
    @Test void test12() {
        int[] pointsO = new int[] {  0,  1,  3,  5,  7,  9, 11, 15, 20, 25,
                                   30, 35, 40, 50, 60, 70, 85,100,150,300};
        int[] pointsA = new int[] {  0,  1,  3,  5,  7,  9, 11, 15, 20, 25,
                                   30, 35, 40, 50, 60, 70, 85,100,150,300};
        ajustePoints(pointsO, true);
        assertArrayEquals(pointsA, pointsO);
    }
    @Test void test13() {
        int[] pointsO = new int[] {  0,  1,  3,  5,  7,  3, 11, 15, 20, 25,
                                   30, 20, 40, 50, 60, 70, 50,100,150,300};
        int[] pointsA = new int[] {  0,  1,  3,  5,  7,  3, 11, 15, 20, 25,
                                   30, 20, 40, 50, 60, 70, 50,100,150,300};
        ajustePoints(pointsO, false);
        assertArrayEquals(pointsA, pointsO);
    }
    @Test void test14() {
        int[] pointsO = new int[] {  0,  1,  3,  5,  7,  3, 11, 15, 20, 25,
                                   30, 20, 40, 50, 60, 70, 50,100,150,300};
        int[] pointsA = new int[] {  0,  1,  3,  5,  7,  9, 11, 15, 20, 25,
                                   30, 35, 40, 50, 60, 70, 85,100,150,300};
        ajustePoints(pointsO, true);
        assertArrayEquals(pointsA, pointsO);
    }
 
    @Test void test21() {
        assertArrayEquals(new int[] {
             0,  1,  2,  3,  4,  5,  6,  7,  8,  9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19,
            20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 11, 12, 13, 14, 15, 16, 17, 18, 19},
            genereTuiles(true));
    }
    @Test void test22() {
        assertArrayEquals(new int[] {
             1,  2,  3,  4,  5,  6,  7,  8,  9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
            21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40},
            genereTuiles(false));
    }
 
    @Test void test31() {
        int[] nb = {1,2,3,4,5};
        int[] pts = {0,1,4,9,16};
        assertArrayEquals(new int[] {0,0,0,0,16}, determineScores(nb,pts));
        assertArrayEquals(new int[] {1,2,3,4,5}, nb);
        assertArrayEquals(new int[] {0,1,4,9,16}, pts);
    }
    @Test void test32() {
        int[] nb = {5,4,3,2,1};
        int[] pts = {0,1,4,9,16};
        assertArrayEquals(new int[] {0,0,0,0,0}, determineScores(nb,pts));
        assertArrayEquals(new int[] {5,4,3,2,1}, nb);
        assertArrayEquals(new int[] {0,1,4,9,16}, pts);
    }
    @Test void test33() {
        int[] nb = {1,2,4,3,5};
        int[] pts = {0,1,4,9,16};
        assertArrayEquals(new int[] {0,0,4,0,1}, determineScores(nb,pts));
        assertArrayEquals(new int[] {1,2,4,3,5}, nb);
        assertArrayEquals(new int[] {0,1,4,9,16}, pts);
    }
    @Test void test34() {
        int[] nb = {5,4,1,3,2};
        int[] pts = {0,1,4,9,16};
        assertArrayEquals(new int[] {0,0,0,1,0}, determineScores(nb,pts));
        assertArrayEquals(new int[] {5,4,1,3,2}, nb);
        assertArrayEquals(new int[] {0,1,4,9,16}, pts);
    }
    @Test void test35() {
        int[] nb = {1,2,2,3,1};
        int[] pts = {0,1,4,9,16};
        assertArrayEquals(new int[] {0,0,0,9,0}, determineScores(nb,pts));
        assertArrayEquals(new int[] {1,2,2,3,1}, nb);
        assertArrayEquals(new int[] {0,1,4,9,16}, pts);
    }
 
    @Test void test41() { assertArrayEquals(new int[] {}, melangeTuiles(new int[] {})); }
    @Test void test42() { assertArrayEquals(new int[] {5}, melangeTuiles(new int[] {5})); }
    @Test void test43() {
        Outils.Aleatoire.resetSeedSet();
        Outils.Aleatoire.setSeed(123);
        int[] nbO = {1,2,3,4,5};
        assertArrayEquals(new int[] {4,1,3,5,2}, melangeTuiles(nbO));
        assertArrayEquals(new int[] {1,2,3,4,5}, nbO);
    }
 
    @Test void test51() {
        assertEquals(" 1 -  3 -  2 -  4",genereChaine(new int[] {1, 3, 2, 4}," - "," - ",-1,""));
    }
    @Test void test52() {
        assertEquals(" 1/ 3\\ 2/ 4",genereChaine(new int[] {1, 3, 2, 4},"/","\\",-1,""));
    }
    @Test void test53() {
        assertEquals("?? ~ 3 ~ 2 ~ 4",genereChaine(new int[] {1, 3, 2, 4}," ~"," ~",1,"??"));
    }
    @Test void test54() {
        assertEquals(" 1 ~ 3 ~ 2 ~==",genereChaine(new int[] {1, 3, 2, 4}," ~"," ~",4,"=="));
    }
    @Test void test55() {
        assertEquals(" 4 - % + % - 2",genereChaine(new int[] {4, 3, 3, 2}," +"," -",3,"%"));
    }
 
    @Test void test61() { assertEquals(25, somme(new int[] {1,3,5,7,9})); }
    @Test void test62() { assertEquals(6, somme(new int[] {1,0,0,5,0})); }
    @Test void test63() { assertEquals(0, somme(new int[] {0,0,0,0,0})); }
    @Test void test64() { assertEquals(8, somme(new int[] {8})); }
    @Test void test65() { assertEquals(0, somme(new int[] {})); }
 
    @Test void test71() { assertEquals(4, maximum(new int[] {1,3,5,7,9})); }
    @Test void test72() { assertEquals(1, maximum(new int[] {1,8,4,6})); }
    @Test void test73() { assertEquals(0, maximum(new int[] {9,7,5,3,1})); }
    @Test void test74() { assertEquals(0, maximum(new int[] {5})); }
    @Test void test75() { assertEquals(2, maximum(new int[] {3,3,8,8,3})); }
 
    @Test void test81() { assertEquals(1, trouve(new int[] {1,5,5,5,9}, 5)); }
    @Test void test82() { assertEquals(0, trouve(new int[] {1,3,5,7,9}, 1)); }
    @Test void test83() { assertEquals(4, trouve(new int[] {1,3,5,7,9}, 9)); }
    @Test void test84() { assertEquals(-1, trouve(new int[] {1,3,5,7,9}, 4)); }
    @Test void test85() { assertEquals(-1, trouve(new int[] {}, 7)); }
 
 
    public static void main(String[] args) {        // Je ne comprend pas pourquoi parfois certaines options peuvent causer "[BCDEIJQS] > CHOIX INVALIDE" une fois que le menu réapparait après avoir choisi une option, par exemple J. Je n'ai pas réussi à trouver la cause
        // TODO (60) : code                             Aussi je n'arrive pas à aligner les scores avec les cases. J'ai mis un commentaire un peu plus loin là ou l'affichage se fait.
        //Outils.Aleatoire.setSeed(9531);
        int nombreCases = 9; // Nombre de cases à remplir par partie, maximum 20
        boolean jeuClassique = true; 
 
        Scanner cl = new Scanner(System.in);
        // Déclarer un tableau pour les points et l'initialiser avec les points
        // de base inscrits sur la feuille de pointage disponible dans l'énoncé
        int[] points = {0,1,3,5,7,9,11,15,20,25,30,35,40,50,60,70,85,100,150,300};
        // Déclarer un tableau de tuiles et l'initialiser en appelant genereTuiles()
        int[] tuiles;
        tuiles = genereTuiles(jeuClassique);
        // Déclarer et initialiser un tableau de taille nombreCases pour les cases
        int[] tableauCases;
        tableauCases = new int[nombreCases];
        // Déclarer un tableau pour les scores, sans l'initialiser (sans faire de new)
        int[] score;
        // Déclarer d'autres variables, si nécessaire
        String reponse;
        int maxScore = 0;
 
        // Répéter
        do{
            // Afficher le menu et lire le choix de l'usager
            System.out.println("Pointages de (B)ase ou (E)xpert. Pointages actuels : ");
            for(int i = 0; i < points.length; i++){
                System.out.print(points[i] + ": ");
            }
            System.out.println();
            System.out.println("Tuiles (C)lassiques ou (D)ifférentes. Tuiles actuelles : ");
            for(int i = 0; i < genereTuiles(jeuClassique).length; i++){
                System.out.print(genereTuiles(jeuClassique)[i]   + ": ");
            }
            System.out.println();
            System.out.println("(I)nscrire les cases ou (J)ouer une partie. Cases actuelles : ");
            for(int i = 0; i < tableauCases.length; i++){
                System.out.print(tableauCases[i] + ": ");
            }
            System.out.println();
            System.out.println("Calcul du (S)core obtenu");
            System.out.println("(Q)uitter");
            System.out.print("[BCDEIJQS] > ");
            reponse = cl.next().toUpperCase();
            // Selon son choix
            switch(reponse){ 
                // B ou E : appeler ajustePoints()
                case "B":
                    ajustePoints(points, true);
                    break;
                // C ou D : appeler genereTuiles()
                case "C":
                    tuiles = genereTuiles(jeuClassique = true);
                    break;
                // C ou D : appeler genereTuiles()
                case "D":
                    tuiles = genereTuiles(jeuClassique = false);
                    break;
                // B ou E : appeler ajustePoints()
                case "E":
                    ajustePoints(points, false);
                    break;
                // I : appeler inscrireCases()
                case "I":
                    inscrireCases(cl, tableauCases);
                    break;
                // J : appeler jouerPartie()
                case "J":
                    jouerPartie(cl, tuiles, tableauCases);
                    break;
                // Q : quitte le programme
                case "Q":
                    System.out.println("Votre record est " + maxScore);
                    System.out.println("Bonne journée");
                    break;
                // S : Calcul du score
                case "S":
                    int prec = 0;
                    // Appeler determineScores() et récupérer le tableau des scores
                    //determineScores(tableauCases, points);
                    // Appeler somme() pour obtenir le score total
                    //somme(tableauCases);
                    // Appeler maximum() pour avoir la position du score maximal pour une suite
                    //maximum(tableauCases);
                    // Afficher le résultat de la partie
                    for(int i = 0; i < tableauCases.length; i++){
                        if(tableauCases[i] < prec){
                            System.out.print(" / ");
                        }
                            else if (tableauCases[i] >= prec){
                            System.out.print(" - ");
                        }
                        System.out.print(tableauCases[i] + " ");
                        prec = tableauCases[i];
                    }

                    System.out.println();
                    for(int i = 0; i < tableauCases.length; i++){
                        if(determineScores(tableauCases, points)[i] == 0){
                            System.out.print(" ");
                        }
                        else{
                            System.out.print(" " + determineScores(tableauCases, points)[i] + " "); // je n'arrive pas à afficher les scores correctement, comment on aligne les scores avec les cases?  
                        }
                    }
                    System.out.println();
                    System.out.println("Total de la partie = " + somme(determineScores(tableauCases, points)) + " (" + maximum(determineScores(tableauCases, points)) + ")");
                    // Mise à jour du score record si le joueur a battu son record précédent
                    if(somme(determineScores(tableauCases, points)) > maxScore){
                        maxScore = somme(determineScores(tableauCases, points));
                        System.out.println("Bravo, vous avez battu votre record! Nouveau score à battre : " + maxScore);
                    }
                    break;
                // Autre choix : Afficher CHOIX INVALIDE
                default:
                    System.out.println("CHOIX INVALIDE");
                    break;
            }
        }while(reponse.equals("Q") == false);// Tant que le joueur ne choisit pas de quitter
        // Afficher le pointage record et saluer le joueur
    }
 
    // TODO (9) : code + documentation(/**)
    /**
     * Ajuste les points selon le type de pointage choisi par l'usager.
     * @param points prend en paramètre le tableau des points à ajuster
     * @param base indique si le pointage est classique (true) ou différent (false)
     */
    public static void ajustePoints(int[] points, boolean base) {
        // Aucun affichage n'est réalisé par cette procédure
        if(base){
            points[5] = 9;
            points[11] = 35;
            points[16] = 85;
        } 
        else{
            points[5] = 3;
            points[11] = 20;
            points[16] = 50;
        }
        // On modifie seulement les trois cases du tableau des points qui varient
        // selon le type de pointage choisi (voir énoncé).
    }
 
    // TODO (15) : code + documentation(/**)
    /**
     * Génère un tableau de tuiles selon le type de jeu choisi (classique ou différent) par l'usager.
     * @param classique indique si le jeu est classique (true) ou différent (false)
     * @return Tableau contenant les tuiles selon le type de jeu choisi
     */
    public static int[] genereTuiles(boolean classique) {
        int[] tableau = new int[]{};
        // Aucun affichage n'est réalisé par cette fonction
        int[] tableauC = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,11,12,13,14,15,16,17,18,19};
        int[] tableauD = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40};
        // Créer un tableau de taille quarante pour enregistrer les tuiles
        // On initialise le tableau des tuiles selon la distribution désirée
        // Classique : 0, 1 ... 29, 30, 11, 12 ... 18, 19
        // Différent : 1, 2 ... 39, 40
        if(classique == true){
            tableau = tableauC;
        } 
        else if(classique == false){
            tableau = tableauD;
        }
        return tableau;
    }
 
    // TODO (4) : code + documentation(/**)
    /**
     * Permet à l'usager d'inscrire les valeurs des cases dans le tableau cases.
     * @param cl Scanner pour lire les entrées de l'usager
     * @param cases Tableau dans laquelle les valeurs des cases seront inscrites par l'usager
     */
    public static void inscrireCases(Scanner cl, int[] cases) {
        // Afficher la question. Utiliser la taille du tableau au lieu d'un chiffre statique
        System.out.println("Inscrivez les valeurs des " + cases.length + " cases > ");
        for(int i = 0; i < cases.length; i++){
            // Lire les chiffres de l'usager directement dans cases à l'aide d'une boucle
            cases[i] = cl.nextInt();
        }
    }
 
    // TODO (25) : code + documentation(/**)
    /**
     * Méthode qui permet à l'usager de jouer une partie en inscrivant les tuiles à l'intérieur des cases.
     * @param cl Scanner pour lire les entrées de l'usager
     * @param tuiles Tableau contenant les tuiles à jouer
     * @param cases Tableau dans laquelle les valeurs des cases seront inscrites par l'usager
     */
    public static void jouerPartie(Scanner cl, int[] tuiles, int[] cases) {
        // Seul tuiles ne doit pas être modifié
        // Déclarer la variable pos de type int
        int pos;
        // Déclarer un tableau de type int nommé melange , sans l'initialiser
        int[] melange;
        // Initialiser un tableau nommé positions ayant la même taille que le tableau cases
        int[] positions = new int[cases.length];
        // POUR i ALLANT DE 0 À taille du tableau cases - 1 FAIRE
        for(int i = 0; i <= cases.length - 1; i++){
            //     positions[i] <- i + 1
            positions[i] = i + 1;
            //     cases[i] <- -1
            cases[i] = -1;
        // FINPOUR
        }
        
        // melange <- melangeTuiles(tuiles)
        melange = melangeTuiles(tuiles);
        // AFFICHER(genereChaine(positions, "   ", "   "))
        System.out.println(genereChaine(positions, "   ", "   "));
        // POUR i ALLANT DE 0 À taille du tableau cases - 1 FAIRE
        for(int i = 0; i <= cases.length - 1; i++){
            //     AFFICHER(genereChaine(cases, " - ", " - ", -1, "__"), " ~~~ ", melange[i], "? ")
            System.out.print(genereChaine(cases, " - ", " - ", -1, "__") + " ~~~ " + String.format("%2d", melange[i]) + "? ");
            // Vous devez afficher melange[i] sur deux colonnes en utilisant String.formatted()
            //     LIRE(pos)
            pos = cl.nextInt();
            //     pos <- pos - 1
            pos -= 1;
            //     TANTQUE (pos < 0 || pos >= cases.length || cases[pos] != -1) FAIRE
            while(pos < 0 || pos >= cases.length || cases[pos] != -1){
                //         AFFICHER("Cette position est invalide, choisissez-en une autre > ")
                System.out.print("Cette position est invalide, choisissez-en une autre > ");
                //         LIRE(pos)
                pos = cl.nextInt();
                //         pos <- pos - 1
                pos -= 1;
            //     FINTANTQUE
            }
            //     cases[pos] <- melange[i]
            cases[pos] = melange[i];
        //  FINPOUR
        }
        // pos <- trouve(cases, 0)
        pos = trouve(cases, 0);
        // SI (pos != -1) ALORS
        if(pos != -1){
            //     AFFICHER("Il reste des cases à remplir.  Veuillez entrer une valeur pour la case ", pos + 1, " : ")
            System.out.print("Il reste des cases à remplir.  Veuillez entrer une valeur pour la case " + (pos + 1) + " : ");
            //     LIRE(cases[pos])
            cases[pos] = cl.nextInt();
            //     AFFICHER(genereChaine(cases, " - ", " - ", 0, "**"))
            System.out.println(genereChaine(cases, " - ", " - ", 0, "**"));
            //     AFFICHER("Quelle valeur doit remplacer le JOKER? ")
            System.out.print("Quelle valeur doit remplacer le JOKER? ");
            //     LIRE(cases[pos])
            cases[pos] = cl.nextInt();
        // FINSI
        }
    }
 
    // TODO (10) : code + documentation(/**)
    /**
     * Méthode qui permet de mélanger un tableau de tuiles.
     * @param tuiles Tableau de tuiles à mélanger
     * @return Tableau de tuiles mélangées
     */
    public static int[] melangeTuiles(int[] tuiles) {
        int pos; 
        int[] tuileClone = tuiles.clone();
        
        for(int i = tuileClone.length - 1; i > 0 ; i--){
            pos = Outils.Aleatoire.nextInt(0, i + 1);
            int temp = tuileClone[i];
            tuileClone[i] = tuileClone[pos];
            tuileClone[pos] = temp;
        }
            //pos = Outils.Aleatoire.nextInt(i, tuileClone.length - 1);
            //tuileClone[i] = tuileClone[pos];
            //posPrec = pos;
        // Lire la documentation de l'énoncé et utiliser Outils.Aleatoire
        // Indice : Créer un nouveau tableau de tuiles ( clone() ) qui sera mélangé
        
        return tuileClone; // Retourne un tableau de tuiles mélangées
    }
    
 
    // TODO (6) : code + documentation(/**)
    /**
     * Méthode qui permet de calculer la somme des éléments d'un tableau vecteur[].
     * @param vecteur Tableau pour lequel on veut calculer la somme des éléments
     * @return La somme des éléments du tableau retourné
     */
    public static int somme(int[] vecteur) {
        int caseSomme = 0;

        for(int i = 0; i < vecteur.length; i++){
            caseSomme += vecteur[i];
            
        }
        // vecteur ne doit pas être modifié
        // Aucun affichage n'est réalisé par cette fonction
        // Indice : Notes de cours
        return caseSomme; // Retourne la somme des éléments
    }
 
    // TODO (8) : code + documentation(/**)
    /**
     * Méthode qui permet de trouver la valeur maximale d'un tableau vecteur[].
     * @param vecteur Tableau pour lequel on veut trouver la valeur maximale
     * @return La valeur maximale du tableau retourné
     */
    public static int maximum(int[] vecteur) {
        // vecteur ne doit pas être modifié
        int caseMax = 0;

        for(int i = 0; i < vecteur.length; i++){
            if(vecteur[i] > caseMax){
                caseMax = vecteur[i];
            }
        }
        // Aucun affichage n'est réalisé par cette fonction
        // Indice : Notes de cours
        return caseMax; // Retourne une position dans le tableau
    }
 
    // TODO (9) : code + documentation(/**)
    /**
     * Méthode qui permet de trouver la position d'une valeur dans un tableau vecteur[].
     * @param vecteur Tableau dans lequel on veut trouver la position de la valeur
     * @param valeur Valeur pour laquelle on veut trouver la position
     * @return La position de la valeur dans le tableau, ou -1 si elle n'est pas trouvée
     */
    public static int trouve(int[] vecteur, int valeur) {
        int position = -1;
        for(int i = 0; i < vecteur.length; i++){
            if(vecteur[i] == valeur){
                position = i;
                break;
            }
        }
        // Aucun affichage n'est réalisé par cette fonction
        // Indice : Notes de cours
        return position; // Retourne une position dans le tableau
    }
 
    /**
     * Retourne un tableau contenant les scores obtenus pour chaque suite identifiée.
     * @param cases Table des chiffres entrés par l'usager
     * @param points Table des pointages obtenus pour chaque longueur de suite
     * @return Tableau contenant les scores associés aux suites détectées
     */
    public static int[] determineScores(int[] cases, int[] points) {
        // NE PAS MODIFIER CETTE MÉTHODE
        int[] scores = new int[cases.length];
        int longSuite = 0;
        for (int i = 0; i < cases.length - 1; ++i) {
            if (cases[i] > cases[i+1]) {
                scores[i] = points[longSuite];
                longSuite = 0;
            } else {
                longSuite++;
            }
        }
        scores[cases.length-1] = points[longSuite];
        return scores;
    }
 
    /**
     * Permet de générer une chaîne avec des séparateurs dans laquelle on ne
     * veut pas spécifier de valeur à remplacer.  Cette fonction appelle la
     * fonction genereChaine() générique en ajoutant les paramètres manquants.
     * @param tab Tableau que l'on veut transformer en une chaîne
     * @param sepC Séparateur entre deux nombres égaux ou en ordre croissant
     * @param sepD Séparateur entre deux nombres en ordre décroissant
     * @return Chaîne représentant le tableau avec les séparateurs spécifiés
     */
    public static String genereChaine(int[] tab, String sepC, String sepD) {
        // NE PAS MODIFIER CETTE MÉTHODE
        return genereChaine(tab, sepC, sepD, Integer.MIN_VALUE, null);
    }
 
    /**
     * Permet de générer une chaîne avec des séparateurs dans laquelle on
     * peut aussi spécifier une valeur à remplacer.
     * @param tab Tableau que l'on veut transformer en une chaîne
     * @param sepC Séparateur entre deux nombres égaux ou en ordre croissant
     * @param sepD Séparateur entre deux nombres en ordre décroissant
     * @param val Valeur à remplacer par la chaîne de remplacement rem
     * @param rem Chaîne de remplacement
     * @return Chaîne représentant le tableau avec les séparateurs spécifiés
     */
    public static String genereChaine(int[] tab, String sepC, String sepD, int val, String rem) {
        // NE PAS MODIFIER CETTE MÉTHODE
        String[] str = {sepD, sepC, "%2d".formatted(tab[0]), "%2s".formatted(rem)};
        String chaine = "";
        chaine += str[1 / (Math.abs(tab[0] - val) + 1) + 2];
        for (int i = 1; i < tab.length; ++i) {
            chaine += str[(int) (Math.signum(tab[i] + 0.1 - tab[i-1]) + 1) / 2];
            chaine += "\n".repeat(1 / (i % 20 + 1));
            str[2] = "%2d".formatted(tab[i]);
            chaine += str[1 / (Math.abs(tab[i] - val) + 1) + 2];
        }
        return chaine;
    }
}
