import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ApplicationTest {

    public static void main(String[] args){

        System.out.println();
        System.out.println("nombre d'utilisateur: " + Utilisateur.listeUtilisateur.size());
        System.out.println();

        Utilisateur.creerUtilisateur("Jean", "jean@gmail.com");
        Utilisateur.creerUtilisateur("Lucas", "lucas@apple.com");
        
        System.out.println("nombre d'utilisateur: " + Utilisateur.listeUtilisateur.size());
        Utilisateur.listeUtilisateur.forEach(utilisateur -> System.out.println(utilisateur.toString()));
        System.out.println();

        try {
            Utilisateur.creerUtilisateur("Carole", "faux mail");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println();


        System.out.println("nombre d'utilisateur: " + Utilisateur.listeUtilisateur.size());
        System.out.println(Utilisateur.listeUtilisateur.getLast().toString());
        System.out.println();



        try {
            var oos = new ObjectOutputStream(new FileOutputStream("utilisateur.bin"));
            //Utilisateur.listeUtilisateur.forEach(utilisateur -> oos.writeObject(utilisateur));
            //ne fonctionne pas car un Consumer (utilisateur) est utilisé et il ne propage pas l'exeption.

            for (Utilisateur utilisateur : Utilisateur.listeUtilisateur) {
                oos.writeObject(utilisateur);
            }
            oos.writeObject(Utilisateur.creerUtilisateur("Sandra", "sandra75@orange.com"));
            oos.close();
        } 
            catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    
}


