
import java.util.Scanner;

public class TestDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le premier nombre (dividende) : ");
        double a = scanner.nextDouble();

        System.out.print("Entrez le deuxième nombre (diviseur) : ");
        double b = scanner.nextDouble();

        if (b == 0) {
            System.out.println("Erreur : Division par zéro n'est pas autorisée.");
        } else {
            System.out.println("Résultat méthode de classe : " + Division.diviser_classe(a, b));
            Division d = new Division();
            System.out.println("Résultat méthode d'instance : " + d.diviser_instance(a, b));
        }
        
        scanner.close();
    }
}