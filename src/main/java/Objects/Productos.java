package Objects;

public class Productos {

    private String nombreProducto ="Casa";
    private int  dispinibilidad = 10 ;
    private int  vendidos= 5;
    private float precio = 1000;

    public Productos() {
            System.out.println("DATOS DEL PRODUCTO ");
            System.out.println("nombre :  " + nombreProducto);
            System.out.println("disponibilidad : "+ dispinibilidad );
            System.out.println("vendidos  : "+ vendidos );
            System.out.println("precio : "+ precio );
    }

}
