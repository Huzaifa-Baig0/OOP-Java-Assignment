package IO_File;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileRead {
    public static void main(String[] args) throws IOException{
        BufferedReader f = new BufferedReader(new FileReader("E:\\Files\\file.txt"));
        try{
            String i ;
            while ((i= f.readLine()) != null) {
                System.out.print(i);
            }
        }
        finally{
            f.close();
        }
    }
}