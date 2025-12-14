import java.io.*;
import java.util.Scanner;
/**
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    public void setFileNames() throws IOException
    {
        Scanner kb = new Scanner(System.in);
        File file;

        do
        {
            System.out.print("Enter path to registration.csv: ");
            inputFileName = kb.nextLine();
            file = new File(inputFileName);

        } while (!file.exists());

        System.out.print("Enter path for output.txt: ");
        outputFileName = kb.nextLine();
    }
    public int getArraySize() throws IOException
    {
        int count = 0;
        Scanner input = new Scanner(new File(inputFileName));

        input.nextLine(); // skip header

        while (input.hasNextLine())
        {
            input.nextLine();
            count++;
        }

        input.close();
        return count;
    }
    public void processTextToArray(CarOwner[] inArray)
    {
        try
        {
            Scanner input = new Scanner(new File(inputFileName));
            input.nextLine(); // skip header

            int element = 0;

            while (input.hasNextLine())
            {
                String line = input.nextLine();
                String[] parts = line.split(",");

                String last = parts[0];
                String first = parts[1];
                String license = parts[2];
                int month = Integer.parseInt(parts[3]);
                int year = Integer.parseInt(parts[4]);

                inArray[element] =
                    new CarOwner(first, last, license, month, year);

                element++;
            }
            input.close();
        }
        catch (IOException e)
        {
            System.out.println("File error.");
        }
    }
    public void printArrayToFile(CarOwner[] inArray, String inMsg)
        throws IOException
    {
        PrintWriter out =
            new PrintWriter(new FileWriter(outputFileName, true));

        out.println(inMsg);
        out.println("--------------------------------");

        for (int i = 0; i < inArray.length; i++)
        {
            out.println(inArray[i]);
        }

        out.println();
        out.close();
    }
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            if (totalMonths - ownerMonths > 12)
                count++;
        }

        CarOwner[] overdue = new CarOwner[count];
        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            if (totalMonths - ownerMonths > 12)
            {
                overdue[index] = inArray[i];
                index++;
            }
        }
        return overdue;
    }
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            int diff = totalMonths - ownerMonths;

            if (diff > 9 && diff <= 12)
                count++;
        }

        CarOwner[] almostDue = new CarOwner[count];
        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            int diff = totalMonths - ownerMonths;

            if (diff > 9 && diff <= 12)
            {
                almostDue[index] = inArray[i];
                index++;
            }
        }
        return almostDue;
    }
    public String getOutputFileName()
    {
        return outputFileName;
    }
}