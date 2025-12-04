import java.util.Scanner;

public class MaxDeux {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        // Demander d////////// première valeur
        System.out.print("Entrez le premier entier : ");
        int a = clavier.nextInt();

        // Demander la deuxième valeur
        System.out.print("Entrez le deuxième entier : ");
        int b = clavier.nextInt();

        //////////Calcul du maximum avec Math.max
        int max = Math.max(a, b);

        /////////Affichage du résultat
        System.out.println("Le maximum est : " + max);

        clavier.close();
    }
}