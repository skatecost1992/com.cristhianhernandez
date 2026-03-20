package Cipheralgoritms;

import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Arrays;

public class Cipher2 {

    String key = "uxjdNijiyJDyOj3RuxJdNijiyJdyOJ3R";
    //Clave
    public SecretKeySpec createKey(){
        try {
            byte [] cadena = key.getBytes("UTF8");
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            cadena =  md.digest(cadena);
            cadena = Arrays.copyOf(cadena,32);
            SecretKeySpec secretKeySpec = new SecretKeySpec(cadena, "AES");
            return secretKeySpec;
        }catch(Exception e){
            System.out.println(e.getCause());
            return null;
        }
    }

    //encrptar
    public String cipher(String cadena){
        try{
            SecretKeySpec secret = createKey();
            Cipher cp = Cipher.getInstance("AES");
            cp.init(Cipher.ENCRYPT_MODE,secret);
            byte [] cadenaBytes = cadena.getBytes("UTF-8");
            byte [] encriptada = cp.doFinal(cadenaBytes);
            String CadenaFinal= Base64.getEncoder().encodeToString(encriptada);
            return CadenaFinal;
        }catch (Exception e ){
            return null;
        }

    }

    //Desencruptar
    public String inCipher(String unCipher){
        try{
            SecretKeySpec secret = createKey();
            Cipher cp = Cipher.getInstance("AES");
            cp.init(Cipher.DECRYPT_MODE,secret);

            byte [] cadena  = Base64.getDecoder().decode(unCipher);
            byte [] encriptada = cp.doFinal(cadena);
            System.out.println("Cadena antes de ser un string"+encriptada);
            String CadenaFinal= new String (encriptada);
            return CadenaFinal;
        }catch (Exception e ){
            return null;
        }

    }

}
