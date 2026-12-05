import java.io.IOException;

public class Task5 {

    static void checkfile() throws IOException{
        throw new IOException("File could not be accessed.");
    }
    public static void main(String[] args) {

        try {
            checkfile();
        }
        catch (IOException e){
            System.out.println("Exception caught : " + e.getMessage());
        }

        System.out.println("Program Execution completed.");
    }
}