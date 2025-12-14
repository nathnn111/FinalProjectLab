
/**
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 */
public class RegistrationDemo
{
    public static void main(String[] args) throws Exception
    {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile(
            ltState, "List of Car Owners");

        CarOwner[] overdue =
            dmv.flagOverdueOwners(ltState);

        dmv.printArrayToFile(
            overdue, "Owners with Expired Registration");

        CarOwner[] almostDue =
            dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile(
            almostDue,
            "Owners with registration expiring in three months or less");

        System.out.println(
            "Output file located at: " +
            dmv.getOutputFileName());
    }
}