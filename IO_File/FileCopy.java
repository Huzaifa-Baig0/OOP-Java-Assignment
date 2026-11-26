package IO_File;
import java.io.*;

public class FileCopy {
    public static void main(String[] args) throws IOException{
        FileInputStream r = new FileInputStream("E:\\Files\\huz.txt");
        FileOutputStream w = new FileOutputStream("E:\\Files\\file.txt");
        int i;
        while ((i = r.read()) != -1) {
            w.write((char)i);
        }
        System.out.println("Data copied..!");
        r.close();
        w.close();

    }
}
