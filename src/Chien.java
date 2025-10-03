import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Chien extends Animal{
    private static Map<Integer,String> chiens = new HashMap<>();
    public Chien(int id,String nom){
        super(id,nom);

    }

    public void add(String nom) throws RuntimeException{
        chiens.put(chiens.size(),nom);
        throw new RuntimeException("rien ajouter  ");
    }
    public void afficher(){
        chiens.entrySet().stream().forEach(System.out::println);
    }

}
