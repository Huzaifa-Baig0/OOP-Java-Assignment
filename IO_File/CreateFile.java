package IO_File;
import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) throws IOException{
        File f = new File("E:\\Files\\file.txt");
        if (f.createNewFile()) {
            System.out.println("File created sucessfully..!");
        }
        else{
            System.out.println("File already exists..!");
        }
    }
}
