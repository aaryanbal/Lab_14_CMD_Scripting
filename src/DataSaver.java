import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class DataSaver {
    public static void main(String[] args) {


        ArrayList<String> records = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        String another = "Y";

        while (another.equalsIgnoreCase("Y")) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");
            String idNumber = SafeInput.getNonZeroLenString(in, "Enter a 6 Digit ID Number");
            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            System.out.print("Enter birth year:");
            int birthYear = in.nextInt();
            in.nextLine();

            StringBuilder record = new StringBuilder();
            record.append(firstName + ", ");
            record.append(lastName + ", ");
            record.append(idNumber + ", ");
            record.append(email + ", ");
            record.append(birthYear);

            records.add(record.toString());
            another = SafeInput.getNonZeroLenString(in, "Enter a record Y or N: ");
            }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name");


        try (PrintWriter out = new PrintWriter("src/" + fileName + ".csv")) {

            for (String record : records) {
                out.println(record);
            }

            System.out.println("File saved");

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
