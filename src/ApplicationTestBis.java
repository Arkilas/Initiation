import java.io.EOFException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ApplicationTestBis {

    public static void main(String[] args){

        try {
            var ois = new ObjectInputStream(new FileInputStream("utilisateur.bin"));
            
            while(true){
                try {
                    Utilisateur.listeUtilisateur.add((Utilisateur) ois.readObject());
                } catch (EOFException e) {
                    System.out.println("message d'erreur: " + e.getMessage());
                    break;
                }   
            }
            
            Utilisateur.listeUtilisateur.forEach(utilisateur -> System.out.println(utilisateur.toString()));

            Utilisateur.listeUtilisateur.forEach(utilisateur -> System.out.println(utilisateur.identificationDomain()));
            
            ois.close();

        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }    
}
