package variables;

public class Variables {

    int edad;
    double  disponible;
    char  genero ;
    boolean esCasado;


    public void setVariables(int edad , double disponible, char genero, boolean esCasado ){
        this.edad = edad ;
        this.disponible = disponible;
        this.genero= genero;
        this.esCasado= esCasado;
    }

    public void printVariables(){
        System.out.println("Ea edad es : " + edad);
        System.out.println("El disponible es : " + disponible);
        System.out.println("El genero es es : " + genero   ) ;
        System.out.println("Es casado :  " + esCasado   ) ;
    }

}
