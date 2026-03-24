package com.hashdev.app;
import com.hashdev.model.Etudiant;

import java.util.HashMap;
import java.util.Map;

public class IndexationRecherche {
    public static void main(){
        Map<String,Etudiant> classe = new HashMap<>();
        classe.put("A001", new Etudiant("A001","Laure",17.5));
        classe.put("A002", new Etudiant("A002","Kyle",15.75));
        classe.put("J105", new Etudiant("J105","Rose",10.00));
        classe.put("J103", new Etudiant("J103","Jeffrey",8.00));
        classe.put("J104", new Etudiant("J104","Amy",7.00));
        classe.put("M005", new Etudiant("M005","Noel",16.00));

        String recherche = "A003";
        Etudiant e = classe.getOrDefault(recherche,new Etudiant(recherche,"Inexistant",0.0));

        IO.println(e);
    }
}
