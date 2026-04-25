package ARDIANS;
import java.util.*;
import java.awt.event.*;

public class PersonalRecord
{
    private String Name;
    private String Phone;
    private String Address;
    private String State;
    private String Zip;
    private String Insurance;

    public PersonalRecord()
    {
        Name = new String("");
        Phone = new String("");
        Address = new String("");
        State = new String("");
        Zip = new String("");
        Insurance = new String("");	
    }
    public PersonalRecord(String NameParam, 
            String PhoneParam,
            String AddressParam, 
            String StateParam, 
            String ZipParam, 
            String InsuranceParam)
    {
        Name = new String(NameParam);
        Phone = new String(PhoneParam);
        Address = new String(AddressParam);
        State = new String(StateParam);
        Zip = new String(ZipParam);
        Insurance = new String(InsuranceParam);
    }
    public String getName()
    {
        return Name;
    }
    public String getPhone()
    {
        return Phone;
    }
    public String getAddress()
    {
        return Address;
    }
    public String getState()
    {
        return State;
    }
    public String getZip()
    {
        return Zip;
    }
    public String getInsurance()
    {
        return Insurance;
    }
    public void WriteToFile(Formatter output)
    {
        output.format("%s\n", this.Name);
        output.format("%s\n", this.Phone);
        output.format("%s\n", this.Address);
        output.format("%s\n", this.State);
        output.format("%s\n", this.Zip);
        output.format("%s\n", this.Insurance);
    }
    public PersonalRecord ReadFromFile(Scanner input)
    {
        PersonalRecord retval;

        String Name = input.nextLine();
        String Phone = input.nextLine();
        String Address = input.nextLine();
        String State = input.nextLine();
        String Zip = input.nextLine();

        String insurance = "";
        while (input.hasNext())
        {
            insurance += input.nextLine();
            insurance += "\n";
        }
        retval = new PersonalRecord(Name, Phone, Address, State, Zip, insurance);

        return retval;
    }
}

