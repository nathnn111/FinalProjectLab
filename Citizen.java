
/**
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 */
public class Citizen
{
    private String firstName;
    private String lastName;

    /**
     * no-arg constructor
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }
    /**
     * constructor that sets first and last name
     * @param inFirst first name
     * @param inLast last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }
    public String getFirstName()
    {
        return firstName;
    }
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }
    public String getLastName()
    {
        return lastName;
    }
    public String toString()
    {
        return firstName + " " + lastName;
    }
}