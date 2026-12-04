import java.util.Scanner;

public class Main {
    public static  void main(String[] args){
    
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer le premier nombre : ");
        double nbr1 = scanner.nextDouble();
        System.err.print("");

        System.out.print("Entrez le deuxième nombre : ");
        double nbr2 = scanner.nextDouble();

        System.out.println("Choisir une option \n1.Addition \n2.Soutraction \n3.Multiplication \n4.Division");
        System.out.print("Entrez le numero correspodant à l'opération souhaitée : ");
        int optionNum = scanner.nextInt();

        switch (optionNum) {
            case 1:
                System.out.println(nbr1 + " + " + nbr2 + " = " + (nbr1 + nbr2));
                break;
            case 2:
                System.out.println(nbr1 + " - " + nbr2 + " = " + (nbr1 - nbr2));
                break;
            case 3:
                System.out.println(nbr1 + " x " + nbr2 + " = " + (nbr1 * nbr2));
                break;
            case 4:
                if(nbr2 == 0) return ;
                System.out.println(nbr1 + " : " + nbr2 + " = " + (nbr1 / nbr2));
                break;
        
            default:
                System.out.println("Numéro d'option non reconnu !");
                break;
        }

        // System.out.print("Entrez votre age : ");
        // int number = scanner.nextInt();
    
        scanner.close();
    }
}