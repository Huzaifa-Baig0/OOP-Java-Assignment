package IO_File;

import java.io.File;

public class FileInfo {
    public static void main(String[] args) {
        File f = new File("E:\\Files\\file.txt");
        if (f.exists()) {
            System.out.println("File Name: " + f.getName());
            System.out.println("File Path: " + f.getAbsolutePath());
            System.out.println("File Readable: " + f.canRead());
            System.out.println("File Writeable: " + f.canWrite());
            System.out.println("File Size: " + f.length() + "kb");
            System.out.println("File Removed: " + f.delete());
        }
        else{
            System.out.println("File doesn't exists..!");
        }
        
    }
}
