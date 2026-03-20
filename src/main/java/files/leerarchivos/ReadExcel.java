package files.leerarchivos;


import org.apache.poi.ss.usermodel.*;


import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class ReadExcel {
    private Workbook wb;
    private Sheet sheet;
    private int iRow= 0;
    private int cellvalue =0;
    String [][] datos;

    public void  leerArchivo(String fileName){
        try {
            File f = new File(".\\src\\main\\resources\\inputfiles");
            String path = f.getAbsolutePath().replace(".\\","")+"\\" + fileName;
            f= new File(path);
            InputStream inp = new FileInputStream(f);
            wb = WorkbookFactory.create(inp);
            sheet = wb.getSheetAt(0);
        }catch (Exception e){
            System.out.println("Se evidencia el error "+ e);
        }

    }

    public void  leerDatos(){
        Row row = sheet.getRow(iRow);
        Cell cell = row.getCell(cellvalue);
        int valueInt = 0;
        String value= "";
        int numberRows = sheet.getLastRowNum();
        int numberCells = row.getLastCellNum();
        System.out.println(numberRows+ " - "+ numberCells);
        datos = new String[numberRows+1][numberCells];
        while(iRow<=numberRows)
        {
            cell = row.getCell(cellvalue);
            while(cell!=null){
                if( cell.getCellType().name().equals("NUMERIC") ){
                    datos[iRow][cellvalue] = String.valueOf( cell.getNumericCellValue());
                }else{
                    datos[iRow][cellvalue] = String.valueOf(cell.getStringCellValue());
                }
                cellvalue++;
                cell = row.getCell(cellvalue);
            }
            cellvalue=0;
            iRow++;
            row = sheet.getRow(iRow);
        }
    }


    public void printData(){
        for(int i = 0 ; i< datos.length;i++){
            for(int e = 0 ; e< datos[i].length;e++){
                System.out.print(datos[i][e]+ " ");
            }
            System.out.println();
        }

    }

}
