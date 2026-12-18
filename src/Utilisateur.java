import java.util.LinkedList;
import java.util.List;
import java.io.Serializable;

public record Utilisateur(String nom, String mail) implements IdDomain, Serializable{

    public static List<Utilisateur> listeUtilisateur = new LinkedList<Utilisateur>();

    public static Utilisateur creerUtilisateur(String nom, String mail){
        listeUtilisateur.add(new Utilisateur(nom, mail));
        return listeUtilisateur.getLast();
    }

    public Utilisateur{
        if(nom.isEmpty()) throw new IllegalArgumentException("le nom ne doit pas etre vide");
        if(nom.isBlank()) throw new IllegalArgumentException("le nom ne doit pas etre constitué d'espaces");
        if(!mail.matches("^(.+)@(\\S+)$")) throw new IllegalArgumentException("le mail doit etre du type texte@texte");
    }

    @Override
    public String identificationDomain(){
        return mail.substring(mail.indexOf('@')+1, mail.lastIndexOf('.'));
    }

}


