package Cipheralgoritms;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;


public class CipherAes256CBC {


    public static  String  initVector = "1234567812345678";

    //Clave
    public static SecretKeySpec createKey(){
        try {
            String key = "uxjdNijiyJDyOJ3RuxJdNijiyJDyOJ3R";
            byte [] cadena = key.getBytes("UTF8");
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            cadena =  md.digest(cadena);
            cadena = Arrays.copyOf(cadena,40);
            SecretKeySpec secretKeySpec = new SecretKeySpec(cadena, "AES");
            return secretKeySpec;
        }catch(Exception e){
            System.out.println(e.getCause());
            return null;
        }
    }

    public static String encrypt(String key, String value ){
        try {
            IvParameterSpec iv = new IvParameterSpec(initVector.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");

            Cipher cp = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cp.init(Cipher.ENCRYPT_MODE,secretKeySpec,iv);

            byte [] encripted = cp.doFinal(value.getBytes());
            return Base64.getEncoder().encodeToString(encripted);

        }catch (Exception e){
            System.out.println(e.getMessage() );
            return null;

        }
    }
    public static String decrypt(String key, String encrypted ){
        try {
            IvParameterSpec iv = new IvParameterSpec(initVector.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");

            Cipher cp = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cp.init(Cipher.DECRYPT_MODE,secretKeySpec,iv);
            byte [] original = cp.doFinal(Base64.getDecoder().decode(encrypted));
            return new String(original);
        }catch (Exception e){
                System.out.println(e.getCause() );
                return null;

        }
    }
}
