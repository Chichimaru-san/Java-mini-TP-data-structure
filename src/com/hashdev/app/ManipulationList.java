package com.hashdev.app;

import com.hashdev.model.Etudiant;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ManipulationList {
    public static void main (){
        List<Etudiant> classe = new ArrayList<>();

        classe.add(new Etudiant("A001","Laure",17.5));
        classe.add( new Etudiant("A002","Kyle",15.75));
        classe.add( new Etudiant("J105","Rose",10.00));
        classe.add( new Etudiant("J103","Jeffrey",8.00));
        classe.add( new Etudiant("J104","Amy",7.00));
        classe.add( new Etudiant("M005","Noel",16.00));

        classe.removeIf(e -> e.getNote() < 10);
        classe.sort(Comparator.comparing(Etudiant::getNom));

        classe.forEach(e -> IO.println(e));
    }
}
