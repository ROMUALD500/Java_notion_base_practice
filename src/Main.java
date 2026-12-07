import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void direBonjour(String nom){
        System.out.print("Bonjour " + nom);
    }

    public  static  double somme(double nbr1, double nbr2)
    {
        return  nbr1 + nbr2;
    }

    public static  void main(String[] args){
    
        Scanner scanner = new Scanner(System.in);

        // int i = 0;

        // while (i <= 100) {
        //     System.out.println(i);
        //     i++;
        // }

        // for(int i = 0; i <= 10; i++) 
        //     System.out.println(i);

        // String rep = "";

        // do {
        //     System.out.print("Voulez-vous continuer ? (o/n): ");
        //     rep = scanner.nextLine();

        // } while (rep == "O" || rep == "o");
    
        // System.out.print("");
        // System.err.println("Fin du programme");

        // int[][] nbrList = {
        //                     {1,2,3,4,5},
        //                     {3,4,9}
        //                 };

        // for (int i : nbrList) {
        //     System.err.println(i);
        // }

        // System.out.println(nbrList[1][1]);


        // ArrayList<String> noms = new ArrayList<String>();
        // noms.add("Hello");
        // noms.remove("Hello");
        
        // System.out.println(noms);

        // ArrayList<Integer> nbrs = new ArrayList<Integer>();
        // nbrs.add(4);
        // nbrs.add(40);

        // for(int nbr : nbrs){
        //     System.out.println(nbr);
        // }

        // HashMap<String, Integer> ages = new HashMap<String, Integer>();
        // ages.put("Alice", 18);
        // ages.put("Linda", 20);
        // ages.put("Sauda", 19);
        
        // for(var key : ages.keySet()){
        //     System.out.println(ages.get(key));
        // }

        // Set<Integer> ensemble = new TreeSet<>();
        // ensemble.add(45);
        // ensemble.add(20);
        // ensemble.add(450);

        // ensemble.forEach(System.out::println);


        // ArrayList<Double> notes = new ArrayList<Double>();
        // notes.add(12.0);
        // notes.add(16.0);
        // notes.add(17.0);
        // notes.add(13.2);
        // notes.add(12.9);
        // notes.add(14.8);
        // notes.add(16.8);
        // notes.add(14.4);
        // notes.add(10.7);

        // double min = 20;
        // double max = 0;
        // double sommeNotes = 0;
        // double nbrNotes = 0;

        // System.out.println("===== Voici les note des élèves de la Lic1 =========");

        // for(double note : notes){

        //     sommeNotes += note; 
        //     nbrNotes ++;

        //     if(note < min){
        //         min = note;
        //     }

        //     if(note > max){
        //         max = note;
        //     }

        //     System.out.print(note + "; ");
        // }

        // System.out.println("");
        // System.out.println("La note moyenne de la classe est " + (sommeNotes/nbrNotes));
        // System.out.println("La note la plus basse de la classe est :  " + min);
        // System.out.println("La note la plus élevée de la classe est " + max);
        // direBonjour("Romuald");
        // System.out.println(somme(12, 7));

        Personne p = new Eleve("Romuald", 19, "LIC3 LGL");
        // p.nom = "Romuald";
        // p.age = 19;

        // System.out.println(p.nom);
        // System.out.println(p.age);

        p.sePresenter();

        List<Double> notes = Arrays.asList(4.0,4.3);

        scanner.close();
    }

    
}