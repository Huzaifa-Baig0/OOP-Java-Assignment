package IO_File;

import java.io.File;

public class FileRename {
    public static void main(String[] args) {
        File f = new File("E:\\Files\\file.txt");
        File r = new File("E:\\Files\\huz.txt");

        if (f.exists()) {
            System.out.println(f.renameTo(r));
        }
        else{
            System.out.println("File doesn't exist..!");
        }
    }
}
