package dao;

import Config.Connexion;
import model.Enseignat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnseignatDAO {
    public void sauvegarder(Enseignat ens1){
        String sql = "INSERT INTO enseignat(nom,prenom,matiere) VALUES (?,?,?)";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1,ens1.getNom());
            ps.setString(2, ens1.getPrenom());
            ps.setString(3, ens1.getMatiere());
            ps.executeUpdate();

        }catch (SQLException ex){
            System.out.println("Erreur : "+ex.getMessage());
        }


    }
}
