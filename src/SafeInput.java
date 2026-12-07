import java.util.Scanner;

public class SafeInput
{   
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; 
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if (retString.isEmpty())
            {
                System.out.println("You must enter at least one character");
            }

        } while (retString.isEmpty());

        return retString;
    }
}
