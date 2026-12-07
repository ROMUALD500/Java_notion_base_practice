public class Personne {

    String  nom;
    int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;       
    }

    public void sePresenter(){
        System.out.println("Bonjour je m'appelle " + nom + ", j'ai " + age + " ans");
    }

}
