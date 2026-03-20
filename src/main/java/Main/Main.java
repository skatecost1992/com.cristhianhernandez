package Main;

import Objects.Productos;
import files.leerarchivos.ReadFiles;
import Cipheralgoritms.Cipher2;
import Objects.Persona;
import files.leerarchivos.ReadExcel;
import variables.Var;
import variables.Variables;

import static Cipheralgoritms.CipherAes256CBC.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Mi nombre es cristhian");
        System.out.println("Mi edad es 33 sños");
        System.out.println("oy ingeniero de sistemas");
        //variables
        Variables var =new  Variables();
        var.setVariables(24,300.54,'c', true);
        var.printVariables();
        //Persona
        Persona per = new Persona();
        per.setAltura(1.60);
        per.setNombreCompleto("Cristhian Camilo Hernandez Perez");
        per.setEdad(33);
        per.setEstadoCivil('C');
        per.setPaisOrige("Colombia");
        System.out.println("Datos "+ per.getNombreCompleto()+ "- " + per.getEdad()+ "- "+per.getAltura()+"-"+per.getPaisOrige()+"-"+per.getEstadoCivil());
        //Leer un excel
        ReadExcel re = new ReadExcel();
        re.leerArchivo("Data.xlsx");
        re.leerDatos();
        re.printData();
        //Leer archivo plano
        ReadFiles rf = new ReadFiles();
        rf.readFile("datos.txt");
        rf.readData(";");
        //Enviar un correo con archivo adjunto

        //Encriptado  Aes
        Cipher2 cp = new Cipher2();
        String data =cp.cipher("test");
        System.out.println("Encriptado : " + data );
        System.out.println(" Desencriptado : " + cp.inCipher(data));
        //encripcion con  decode
        String key = "uxjdNijiyJDyOj3RuxJdNijiyJdyOJ3R";
        String cadena = "Este es el valor que se va a encriptar";
        System.out.println("Encryptado AES256 : "+ encrypt(key,cadena) );
        System.out.println("DesEncryptado AES256 : "+ decrypt(key, encrypt(key,cadena)));
        //creacion de objeto productos
        Productos p  = new Productos();
        //Creacion de variables var
        Var vars = new Var();



    }
}