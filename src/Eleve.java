public class Eleve extends  Personne{

    String classe;

    public Eleve(String nom, int age, String classe) {
        super(nom, age);
        this.classe = classe;
    }

    @Override
    public void sePresenter(){
        System.out.println("Bonjour, je m'appelle " + nom + "je suis en " + classe);
    }

    
}
