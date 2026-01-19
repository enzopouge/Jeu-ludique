import extensions.File;
class Jeux extends Program{
    
    
    String nomjoueur = "";  //variable pour stocker le nom du joueur
    String repertoire = "categories";  //répertoire des fichiers de questions/réponses
    String repertoireAscii = "ascii"; //répertoire des fichiers ascii

    // Fichiers utilisés selon la difficulté (défaut: normal)
    String nomFichierQuestion = "normal-question";
    String nomFichierReponse = "normal-reponse";
    String nomFichierQcm = "normal-qcm";
    int niveauActuel = 2; // 1=facile, 2=normal, 3=difficile, 4=realiste (4 faciles, 4 normales, 4 difficiles)

    // Retourne le fichier de question actuel
    String choixFichierQuestion(){ // fonction pour choisir le fichier des questions
        return nomFichierQuestion;
    }
    // Retourne le fichier de réponse actuel
    String choixFichierReponse(){ // fonction pour choisir le fichier des réponses
        return nomFichierReponse;
    }
    // Retourne le fichier QCM actuel
    String choixFichierQcm(){ // fonction pour choisir le fichier des QCM
        return nomFichierQcm;
    }


    // Définit la difficulté en fonction du choix (1=facile, 2=normal, 3=difficile, 4=realiste)
    void definirDifficulte(int choix){
        if(choix == 1){
            nomFichierQuestion = "facile-question";
            nomFichierReponse = "facile-reponse";
            nomFichierQcm = "facile-qcm";
            niveauActuel = 1;
        } else if(choix == 2){
            nomFichierQuestion = "normal-question";
            nomFichierReponse = "normal-reponse";
            nomFichierQcm = "normal-qcm";
            niveauActuel = 2;
        } else if(choix == 3){
            nomFichierQuestion = "difficile-question";
            nomFichierReponse = "difficile-reponse";
            nomFichierQcm = "difficile-qcm";
            niveauActuel = 3;
        } else if(choix == 4){
            // Mode réaliste : progression 4 faciles, 4 normales, 4 difficiles
            nomFichierQuestion = "facile-question";
            nomFichierReponse = "facile-reponse";
            nomFichierQcm = "facile-qcm";
            niveauActuel = 4;
        } else {
            println("Niveau invalide, niveau par défaut : moyen.");
            definirDifficulte(2);
        }
    }
    
    boolean perdu = false; //variable pour savoir si le joueur a perdu ou non
    boolean bonus5050Dispo = true; 
    boolean bonusSauteDispo = true; 
    boolean bonusDoubleDispo = true; 

    boolean jouer(){  //fonction lancer ou recommencer une partie ou pour arreter de jouer 
        perdu = false;
        boolean reponse = false;
        String choix = "";
        boolean valid = false;
        int niveau ;
        int choixMenu;
        do{
            print("Voulez vous commencer une partie ? (oui/non) ");
            choix = readString();
            if(equals(choix, "oui")){
                reponse = true;
                valid = true;
                print("\n"+ "Super, commençons une nouvelle partie !" + "\n"); //
                // Valider l'entrée du niveau
                do{
                    choixMenu = Menu();
                    if (choixMenu == 2){
                        dumpAscii(newFile(repertoireAscii + "/" + "Regles.txt")); //affichage du menu des regles en ascii art
                        sleep(10000);
                    }else if (choixMenu ==3){
                        dumpAscii(newFile(repertoireAscii + "/" + "Niveau.txt")); //affichage du menu du choix de niveaux en ascii art
                        do{
                            niveau = readInt();
                            if(niveau < 1 || niveau > 4){
                                println("Choix invalide, veuillez entrer 1 (facile), 2 (moyen), 3 (difficile) ou 4 (realiste).");
                            }
                        }while(niveau < 1 || niveau > 4);
                        definirDifficulte(niveau);
                    }
                }while(choixMenu != 1);
            }else if(equals(choix, "non")){
                reponse = false;
                valid = true;
                println("\n" + "Merci d'avoir joué, à bientôt " + nomjoueur + " !");
            }else{
                println("Réponse invalide, veuillez répondre par oui ou non.");
            }
        }while(!valid);
        return reponse;
    }

    int Menu(){
        int option = 0;
        dumpAscii(newFile(repertoireAscii + "/" + "Menu.txt")); //affichage du menu principal en ascii art
        typePrint("Merci de Choisir une option : ");
        do{
            option = readInt();
            if(option >=1 && option <=3){
                return option;
            }else{
                println("Choix invalide, veuillez entrer 1, 2 ou 3.");
            }
        }while(option < 1 || option > 3);
        return option;
    }


    //fonction Bonus qui cree un texte pour nous propser de choisir un bonus avant chaque question
    boolean utiliserBonus5050(){
        if(bonus5050Dispo){
            bonus5050Dispo = false;
            return true;
        }
        return false;
    }

    boolean utiliserBonusSauteQuestion(){
        if(bonusSauteDispo){
            bonusSauteDispo = false;
            return true;
        }
        return false;
    }

    boolean utiliserBonusDoublePoint(){
        if(bonusDoubleDispo){
            bonusDoubleDispo = false;
            return true;
        }
        return false;
    }
  //enlever les répétitons
    int bonus(){
        int choixBonus = 0;
        boolean valid = false;
        do{
            print("Voulez-vous utiliser un bonus avant cette question ? (1. 50-50 / 2. saute question / 3. double point / 0. Aucun) ");
            choixBonus = readInt();
            if(choixBonus == 0){
                valid = true;
            }else if(choixBonus == 1){
                if(utiliserBonus5050()){
                    println("50-50 activé - il ne sera plus disponible pour cette partie.");
                    valid = true;
                }else{
                    println("Vous avez déjà utilisé le 50-50. Aucun bonus appliqué.");
                    choixBonus = 0;
                    valid = true;
                }
            }else if(choixBonus == 2){
                if(utiliserBonusSauteQuestion()){
                    println("Saute-question activé - il ne sera plus disponible pour cette partie.");
                    valid = true;
                }else{
                    println("Vous avez déjà utilisé le saute-question. Aucun bonus appliqué.");
                    choixBonus = 0;
                    valid = true;
                }
            }else if(choixBonus == 3){
                if(utiliserBonusDoublePoint()){
                    println("Double point activé - il ne sera plus disponible pour cette partie.");
                    valid = true;
                }else{
                    println("Vous avez déjà utilisé le double point. Aucun bonus appliqué.");
                    choixBonus = 0;
                    valid = true;
                }
            }else{
                println("Choix invalide, veuillez entrer 0, 1, 2 ou 3.");
            }
        }while(!valid);
        return choixBonus;
    }
    //fonction bonus 50-50 - renvoie les indices des deux réponses conservées
    int[] bonus5050Indices(int nb_lignes){
        String[] reponses = reponseTableau(nb_lignes);
        String bonneReponse = dump(newFile(repertoire + "/" + choixFichierReponse()), nb_lignes);
        int indiceCorrect = -1;
        for(int i=0;i<length(reponses);i++){
            if(equals(reponses[i], bonneReponse)){
                indiceCorrect = i;
                break;
            }
        }
        //erreur dans le code
        if(indiceCorrect == -1){
            int[] def = new int[2];
            def[0]=0;
            def[1]=1;
            return def;
        }
       
        int[] indicesIncorrects = new int[3];
        int compteur=0;
        for(int i=0;i<length(reponses);i++){
            if(i!=indiceCorrect){
                indicesIncorrects[compteur]=i;
                compteur++;
            }
        }
        
        if(compteur == 0){
            int[] def = new int[2];//indique si le 50-50 est disponible (une seule fois par partie)
            def[0]=0;
            def[1]=1;
            return def;
        }
        // Choisir aléatoirement un des indices incorrects
        int choixIdx = (int)random(0, compteur);
        if(choixIdx < 0) {
            choixIdx = 0; 
        }
        if(choixIdx >= compteur) {
            choixIdx = compteur - 1; 
        }
        int autreIndice = indicesIncorrects[choixIdx];
        int[] indicesConserves = new int[2];
        indicesConserves[0]=indiceCorrect;
        indicesConserves[1]=autreIndice;
        return indicesConserves;
    }   //pas besoin de boucle pour trouver la reponse

    void bonus5050(int nb_lignes){
        int[] indicesConserves = bonus5050Indices(nb_lignes);
        String[] reponses = reponseTableau(nb_lignes);
        typePrint("Voici les deux réponses restantes après utilisation du 50-50 : \n");
        for(int j=0;j<length(indicesConserves);j++){
            int i = indicesConserves[j];
            typePrint((i+1) + ") " + reponses[i] + "  ", 8);
        }
        typePrint("\n", 0);
    }
    //fonction du bonus double point 
    int bonusDoublePoint(int points){
        return points * 2;
    }
    //fonction de sauter une question
    void bonusSauteQuestion(){
        typePrint("Question sautée !\n");
    }

    void test_jouer(){
        assertEquals(true,jouer());//si la reponse est "oui"
        assertEquals(false,jouer());//si la reponse est "non"
    }

    void intro (){
        dumpAscii(newFile(repertoireAscii + "/" + "Intro.txt")); //affichage du menu intro en ascii art
        typePrint("Entrez votre nom : ");
        nomjoueur = readString();                   //enregistrement du nom du joueur
        typePrint("\nNous te souhaitons la bienvenue parmi nous " + nomjoueur + " !\n");
    }

    void dumpAscii(File file){    //fonction pour afficher une ligne spécifique d'un fichier ascii
        while(ready(file)){
            print(readLine(file)+"\n");
        }
     }

    // Affiche une chaîne caractère par caractère pour effet de saisie (par défaut 25ms entre caractères)
    void typePrint(String s){
        typePrint(s, 25);
    }
    void typePrint(String s, int msDelay){
        if(s == null) return;
        for(int i=0;i<length(s);i++){
            String ch = substring(s, i, i+1);
            print(ch);
            // si le délai est 0, on n'appelle pas sleep pour rester réactif
            if(msDelay > 0) sleep(msDelay);
        }
    }

    String dump(File file, int ligne){   //fonction pour afficher une ligne spécifique d'un fichier question ou réponse
        int cpt = 0;
        while(ready(file) && cpt < ligne-1){
            cpt = cpt + 1;
            readLine(file);
        }
        // Si le fichier ne contient pas assez de lignes, retourner une chaîne vide
        if(!ready(file)) {
            return "";
        }
        String line = readLine(file);
        if(line == null) {
            return "";
        }
        return line; 
     }

    // Compter le nombre de lignes d'un fichier (chemin relatif depuis le répertoire du projet)
    int nombreLignesFichier(String cheminFichier){
        File f = newFile(cheminFichier);
        int cpt = 0;
        while(ready(f)){
            String l = readLine(f);
            if(l == null) {
                break;
            }
            cpt = cpt + 1;
        }
        return cpt;
    }

    // Choisir aléatoirement une ligne valide (1..nombreLignes), ou -1 si fichier vide
    int choisirLigneAleatoire(String cheminFichier){
        int n = nombreLignesFichier(cheminFichier);
        if(n <= 0) {
            return -1;
        }
        int idx = (int)random(1, n + 1);
        if(idx < 1) {
            idx = 1;
        }
        if(idx > n) {
            idx = n;
        }
        return idx;
    }

    // Extrait jusqu'à 4 réponses d'une chaîne QCM (séparateurs: '–' ou '-')
    String[] parseQcm(String qcm){
        String[] reponses = new String[4];
        int i = 0;
        if(qcm == null) {
            qcm = "";
        }
        String currentReponse = "";
        for (int j = 0; j < length(qcm); j++) {
            char c = charAt(qcm, j);
            if (c != '–' && c != '-') {
                currentReponse = currentReponse + c;
            } else {
                if(i < 4){
                    reponses[i] = currentReponse;
                    i = i + 1;
                }
                currentReponse = "";
            }
        }
        // Ajouter la dernière réponse après la boucle
        if(i < 4){
            reponses[i] = currentReponse;
            i++;
        }
        // Remplir les réponses manquantes par des chaînes vides
        for(int k = i; k < 4; k++){
            reponses[k] = "";
        }
        return reponses;
    }

    // Nettoie les réponses (null -> "", supprime espaces en tête/fin)
    String[] trimReponses(String[] reponses){
        for (int j = 0; j < length(reponses); j++) {
            String reponse = reponses[j];
            if(reponse == null) {
                reponse = "";
            }
            while (length(reponse) > 0 && charAt(reponse, 0) == ' ') {
                reponse = substring(reponse, 1, length(reponse));
            }
            // Supprimer les espaces à la fin
            while (length(reponse) > 0 && charAt(reponse, length(reponse) - 1) == ' ') {
                reponse = substring(reponse, 0, length(reponse) - 1);
            }
            reponses[j] = reponse;
        }
        return reponses;
    }

    String[] reponseTableau(int num_lignes){ //fonction pour créer un tableau des réponses
        String qcm = dump(newFile(repertoire + "/" + choixFichierQcm()), num_lignes);
        String[] reponses = parseQcm(qcm);
        reponses = trimReponses(reponses);
        return reponses;
    }

    boolean verifReponse(int nb_lignes, int rep){ //fonction pour vérifier la réponse du joueur
        String[] reponses = reponseTableau(nb_lignes); //appel de la fonction reponseTableau pour récupérer les réponses
        String bonneReponse = dump(newFile(repertoire + "/" + choixFichierReponse()), nb_lignes); //récupération de la bonne réponse

        if(equals(reponses[rep-1], bonneReponse)){
            return true;
        }
        return false;
    }
        void test_reponseTableau_length(){
        String[] actual = reponseTableau(1);
        assertEquals(4, length(actual));
    }

    void test_verifReponse_true_false(){
        assertEquals(true, verifReponse(1, 3));  // Léonard de Vinci est la 3ème option
        assertEquals(false, verifReponse(1, 1)); // mauvaise option
    }

    void test_bonus5050_garde_bonne_reponse(){
        int[] indicesConserves = bonus5050Indices(1);
        String[] reponses = reponseTableau(1);
        String bonne = dump(newFile(repertoire + "/" + choixFichierReponse()), 1);
        boolean trouve=false;
        for(int i=0;i<length(indicesConserves);i++){
            if(equals(reponses[indicesConserves[i]], bonne)){
                trouve=true;
            }
        }
        assertEquals(true, trouve);
        assertEquals(2, length(indicesConserves));
    }

    void test_utiliserBonus5050_once(){
        bonus5050Dispo = true;
        assertEquals(true, utiliserBonus5050());
        assertEquals(false, utiliserBonus5050());
    }

    void test_dump(){
        assertEquals("Qui a peint La Joconde ?", dump(newFile(repertoire + "/" + choixFichierQuestion()), 1));
    }


    void Question(int nb_lignes){  //fonction pour poser une question et vérifier la réponse
        int reponseJoueur;
        int points=0;
        for(int i=0 ; i<12 ; i++){      //boucle pour 12 questions à transformer en fonction à part (juste pour tester) 
            // Sauvegarder les fichiers courants et ajuster si le mode réaliste est activé
            String oldQ = nomFichierQuestion;
            String oldR = nomFichierReponse;
            String oldQcm = nomFichierQcm;
            if(niveauActuel == 4){
                if(i < 4){
                    nomFichierQuestion = "facile-question";
                    nomFichierReponse = "facile-reponse";
                    nomFichierQcm = "facile-qcm";
                } else if(i < 8){
                    nomFichierQuestion = "normal-question";
                    nomFichierReponse = "normal-reponse";
                    nomFichierQcm = "normal-qcm";
                } else {
                    nomFichierQuestion = "difficile-question";
                    nomFichierReponse = "difficile-reponse";
                    nomFichierQcm = "difficile-qcm";
                }
            }
            // Choisir une ligne aléatoire valide en fonction du fichier de questions actuel
            int ligneChoisie = choisirLigneAleatoire(repertoire + "/" + choixFichierQuestion()); // choisir une ligne valide selon le fichier de questions
            if(ligneChoisie == -1){
                // Restaurer les fichiers avant de passer à la question suivante
                nomFichierQuestion = oldQ;
                nomFichierReponse = oldR;
                nomFichierQcm = oldQcm;
                println("Aucune question disponible pour ce niveau (fichier vide ou introuvable).\n");
                continue; // passer à l'itération suivante
            }
            nb_lignes = ligneChoisie; // numéro de ligne valide
            // Question(nb_lignes);
            
            typePrint("\nQuestion n°"+ (i+1) +" :\n");
            typePrint(dump(newFile(repertoire + "/" + choixFichierQuestion()),nb_lignes) + "\n"); //affichage de la question
            String[] tab = reponseTableau(nb_lignes);
            int choixBonus = bonus(); //demander si l'utilisateur veut utiliser un bonus
            if(choixBonus == 1){
                bonus5050(nb_lignes);
            }else if(choixBonus == 2){
                bonusSauteQuestion();
                // Restaurer les fichiers avant de passer à la question suivante (mode réaliste)
                nomFichierQuestion = oldQ;
                nomFichierReponse = oldR;
                nomFichierQcm = oldQcm;
                continue;
            }else{
                for (int k = 0; k < length(tab); k++) {
                    typePrint((k+1) + ") " + tab[k] + "  ", 8);
                }
                typePrint("\n", 0);
            }
            
            do{ // void boucleindepent(nblignes,choixBonus)
                typePrint("Votre réponse (entrez le numéro correspondant) : ");
                reponseJoueur = readInt();
                if(reponseJoueur < 1 || reponseJoueur > 4){
                    println("\n"+"Réponse invalide, veuillez entrer un numéro entre 1 et 4." + "\n");
                }
            }while(reponseJoueur < 1 || reponseJoueur > 4);

            if(verifReponse(nb_lignes, reponseJoueur)){ //appel de la fonction verifReponse pour vérifier la réponse du joueur
                //ajout des points si la réponse est correcte
                if(choixBonus == 3){
                    points = points + 200; // double points pour cette question
                    typePrint("Bonne réponse ! Bonus double points : vous gagnez 200 points. Total : " + points + " points !\n");
                } else {
                    points = points + 100;
                    typePrint("Bonne réponse vous gagnez "+ points +" points !\n");
                }
            }else{
                perdu = true;
                //pas de points si la réponse est incorrecte
                typePrint("Mauvaise réponse, vous ne gagnez pas de point.\n");
                typePrint("La bonne réponse était : " + dump(newFile(repertoire + "/" + choixFichierReponse()), nb_lignes) + "\n");
                typePrint("La partie est maintenant terminée  "+points + "  points !\n");
                // Restaurer les fichiers avant de quitter la boucle (mode réaliste)
                nomFichierQuestion = oldQ;
                nomFichierReponse = oldR;
                nomFichierQcm = oldQcm;
                break;
            }
            // Restaurer les fichiers de niveau si on les avait modifiés pour le mode réaliste
            nomFichierQuestion = oldQ;
            nomFichierReponse = oldR;
            nomFichierQcm = oldQcm;
        }
    }

    void algorithm(){
        
        intro();  //appel du void intro pour débuter le jeu
        int points = 0; //initialisation des points du joueur à 0
        int nb_lignes = 0; //initialisation du numéro de la question

        while(jouer() && !perdu){  //tant que le joueur veut jouer
        
            println("\n"+"C'est parti !" + "\n" + "Bon courage " + nomjoueur + " !" + "\n");
            // Réinitialiser la disponibilité des bonus pour cette partie
            bonus5050Dispo = true;
            bonusSauteDispo = true;
            bonusDoubleDispo = true;
            
            Question(nb_lignes); //appel de la fonction question pour poser les question
             //mise à jour des points du joueur  
        }
    }
}