package files.leerarchivos;


import java.io.File;                  // Import the File class
import java.util.*;


public class ReadFiles {

    private Scanner myReader;
    private List<Map<String,String>> data;
    private String [] rowData;
    private Map<String, String> map;
    private String headers [] ;

    public ReadFiles(){
        data = new ArrayList<>();
    }

    public void  readFile(String fileBName){
        try {
            File f = new File(".\\src\\main\\resources\\inputfiles");
            String path = f.getAbsolutePath().replace(".\\","")+"\\"+fileBName;
            f= new File(path);
            myReader = new Scanner(f);

        }catch (Exception e){
            System.out.println("Se evidencia el error "+ e);
        }
    }

    public void readData(String character){
        int rows = 0;
        String data = myReader.nextLine();
        headers = data.split(character);
        while (myReader.hasNextLine()) {
            data = myReader.nextLine();
            System.out.println("Estos  son los datos de la primera linea"+  data);
            rowData =data.split(character);
            rows = rows +1;
            printData();
        }
    }
    public void printData(){
        Map<String, String> map = new HashMap<String, String>();
        for(int i = 0 ; i< rowData.length;i++){
             map.put(headers[i],rowData[i]);
        }
        data.add(map);

    }
}


