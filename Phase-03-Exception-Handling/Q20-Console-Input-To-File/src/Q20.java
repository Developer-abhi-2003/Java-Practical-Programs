import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data to store in file : ");
        String data = sc.nextLine();

        try {
            FileWriter fw = new FileWriter("Output.txt");
            fw.write(data);
            fw.close();

            System.out.println("Data succesfully stored in file.");
        }
        catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
        sc.close();
    }
}