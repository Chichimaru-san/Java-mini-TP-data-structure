package com.hashdev.app;

import com.hashdev.model.Etudiant;

public class TableauStatique {
    public static void main(){

        Etudiant[] classe = new Etudiant[5];

        classe[0] = new Etudiant("A001","Laure",17.5);
        classe[1] = new Etudiant("A002","Kyle",15.75);
        classe[2] = new Etudiant("J103","Rose",10.00);

        for ( int i = 0; i < classe.length; ++i ){
            if (classe[i] != null )
                if (classe[i].getNote() > 12)
                    IO.println(classe[i]);
        }



    }
}
