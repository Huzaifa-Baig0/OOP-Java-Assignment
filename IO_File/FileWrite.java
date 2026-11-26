package IO_File;

import java.io.*;

public class FileWrite {
    public static void main(String[] args) throws IOException{
        FileWriter f = new FileWriter("E:\\Files\\file.txt");
        try{
            f.write("Huzaifa");
        }
        finally{
            f.close();
        }
        System.out.println("Successfully Done..!");
    }
}
