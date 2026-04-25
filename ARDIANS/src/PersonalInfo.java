//File: PersonalInfo.java
//Purpose: Implement User Interface for the Personal Information tab.
//******************************************************
package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;
// Pesronal info GUI class it is derived from JPanel
public class PersonalInfo extends JPanel
{
    private static int ArrSize = 6; //private member
                                    //Private: Data Members:
    private JLabel Name;
    private JTextField NameField;
    private JLabel Phone;
    private JTextField PhoneField;
    private JLabel Address;
    private JTextField AddressField;
    private JLabel State;
    private JTextField StateField;
    private JLabel Zip;
    private JTextField ZipField;
    private JLabel insurance;
    private JTextArea insuranceField;
    private Box thebox;
    private JScrollPane jsp;
    private Formatter output; //object used to output text to a file
    private Scanner input;
    PersonalRecord record;

    //	private JLabel Spacers[] = new JLabel[ArrSize];
    //	private JLabel SpacerRow[] = new JLabel[ArrSize];
    //Function: PersonalInfo Constructor
    //Purpose: Personal Info Class constructor
    //Parameters: FileName parameter
    public PersonalInfo(String FileName)
    {
        boolean decision = false;
        String personalnm = "_Personal";
        String LocalPersonalFileName = FileName + personalnm;

        //                           Row,Col
        setLayout(new GridLayout(6, 2, 5, 20));
        //row 1
        Name = new JLabel("Name: "); //column 1
        NameField = new JTextField(""); //column 2
        NameField.setEditable(true);
        add(Name);
        add(NameField);
        //row 2
        Phone = new JLabel("Phone: ");
        PhoneField = new JTextField("");
        PhoneField.setEditable(true);
        add(Phone);
        add(PhoneField);
        //row 3
        Address = new JLabel("Address: ");
        AddressField = new JTextField("");
        AddressField.setEditable(true);
        add(Address);
        add(AddressField);
        //row 4
        State = new JLabel("State: ");
        StateField = new JTextField("");
        StateField.setEditable(true);
        add(State);
        add(StateField);
        //row 5
        Zip = new JLabel("Zip: ");
        ZipField = new JTextField("");
        ZipField.setEditable(true);
        add(Zip);
        add(ZipField);
        //row 6
        thebox = Box.createHorizontalBox();
        insurance = new JLabel("Insurance: ");
        insuranceField = new JTextArea("");
        insuranceField.setEditable(true);

        jsp = new JScrollPane(insuranceField, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, 
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        thebox.add(jsp);
        add(insurance);
        add(thebox);

        decision = openFile(LocalPersonalFileName);
        if(decision)
        {
            record = new PersonalRecord();
            readPersonal();
            closeFile();
            NameField.setText(record.getName());
            PhoneField.setText(record.getPhone());
            AddressField.setText(record.getAddress());
            StateField.setText(record.getState());
            ZipField.setText(record.getZip());
            insuranceField.setText(record.getInsurance());
        }
    }
    //Function: opens file for writing
    public void openFileWr(String FileName)
    {
        try
        {
            output = new Formatter(FileName);
        }
        catch (SecurityException securityException)
        {
            System.err.println("you do not have write access to this file.");
            System.exit(1);
        }
        catch (FileNotFoundException filesNotFoundException)
        {
            System.err.println("Error creating file.\n");
            System.exit(1);
        }
    }
    //Function: write to history file
    public void WritePersonal()
    {
        try
        {
            record = new PersonalRecord(NameField.getText(), 
                    PhoneField.getText(), 
                    AddressField.getText(), 
                    StateField.getText(),
                    ZipField.getText(), 
                    insuranceField.getText());
            record.WriteToFile(output);
        }
        catch (FormatterClosedException formatterClosedException)
        {
            System.err.println("Error writing to file.");
            return;
        }
    }
    //Function: openFile for reading
    public boolean openFile(String FileName)
    {
        try
        {
            input = new Scanner(new File(FileName));
            return true;
        }
        catch (FileNotFoundException fileNotFoundException)
        {
            System.err.println("Error opening file.");
            return false;//exit if no file
        }
    }
    public void readPersonal()
    {
        try // read records from file using Scanner object
        {
            record = record.ReadFromFile(input);
        }
        catch (NoSuchElementException elementException)
        {
            System.err.println("Personal Info Record File improperly formed.");
            input.close();//close file
            System.exit(1); //exit with error
        }
    }
    //Function: close all files
    public void closeFile()
    {
        if (input != null)
            input.close();
        if (output != null)
            output.close();
    }
}
