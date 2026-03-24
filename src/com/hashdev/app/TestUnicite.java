package com.hashdev.app;

import com.hashdev.model.Etudiant;

import java.util.Comparator;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class TestUnicite {
    public static void main() {
        Set<Etudiant> classe = new HashSet<>();

        classe.add(new Etudiant("A001", "Laure", 17.5));
        classe.add( new Etudiant("J105","Rose",10.00));
        classe.add( new Etudiant("J103","Jeffrey",8.00));
        classe.add( new Etudiant("J104","Amy",7.00));
        // doublon on purpose
        classe.add(new Etudiant("A002", "Kyle", 15.75));
        classe.add(new Etudiant("A002", "Kyle", 15.75));

        // sans equals / hashCode les 3 instances s'affichent
        /*
        matricule :'A002', nom :'Kyle', note :15.75
        matricule :'A001', nom :'Laure', note :17.5
        matricule :'A002', nom :'Kyle', note :15.75
         */

        // avec equals / hashCode il n'y a plus de doublons
        classe.forEach(IO::println);

        IO.println("________________________________________");

        Set<Etudiant> classeTree = new TreeSet<>(Comparator.comparing(Etudiant::getNom));

        classeTree.add(new Etudiant("A001", "Laure", 17.5));
        classeTree.add( new Etudiant("J105","Rose",10.00));
        classeTree.add( new Etudiant("J103","Jeffrey",8.00));
        classeTree.add( new Etudiant("J104","Amy",7.00));
        // doublon on purpose
        classeTree.add(new Etudiant("A002", "Kyle", 15.75));
        classeTree.add(new Etudiant("A002", "Kyle", 15.75));

        classeTree.forEach(IO::println);

    }
}
