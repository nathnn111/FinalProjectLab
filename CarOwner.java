
/**
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * no-arg constructor
     */
    public CarOwner()
    {
        super("No Name", "No Name");
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    /**
     * constructor that sets all instance variables
     * @param inFirst first name
     * @param inLast last name
     * @param inLicense license plate
     * @param inMonth registration month
     * @param inYear registration year
     */
    public CarOwner(String inFirst, String inLast,
                    String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }
    public String getLicense()
    {
        return license;
    }
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }
    public int getMonth()
    {
        return month;
    }
    public void setYear(int inYear)
    {
        year = inYear;
    }
    public int getYear()
    {
        return year;
    }
    public String toString()
    {
        return super.toString() + "\t\t" +
               license + "\t\t" +
               month + "/" + year;
    }
}