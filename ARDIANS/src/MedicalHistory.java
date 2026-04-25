package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class MedicalHistory extends JPanel
implements ItemListener
{
    private static int ArrSize = 40;
    private Boolean NoBoxVar[] = new Boolean[ArrSize];
    private Boolean YesBoxVar[] = new Boolean[ArrSize];

    private JCheckBox NoBox[] = new JCheckBox[ArrSize];
    private JLabel FieldName[] = new JLabel[ArrSize];
    private JCheckBox YesBox[] = new JCheckBox[ArrSize];
    private JTextArea dispArea[] = new JTextArea[ArrSize];
    private String labelName[] = {"Are you under a physitian's care? if yes since when and why?",//0
        "Do you get regular physical exams?  when was your last physical exam?",                 //1
        "Are you taking any medication or substances?",                                          //2
        "Do you routinely take health related substances? (vitamins, herbal, and natural substances)",//3
        "Are you Alergic to any medications or substances?",                                     //4
        "Do you have any alergies or hives?",                                                    //5
        "Do you have problems with penecillin, antibiotics, anesthetic or other medications?",   //6
        "Are you sensetive to any metals or latex?",                                             //7
        "Are you pregnant or suspect you may be?",                                               //8
        "Do you use any birth control medication?",                                               //9
        "Have you ever been treated or been told you might have heart disease?",                  //10
        "Do you have a pacemaker, an artificial heart valve implant?",                            //11
        "Have you been diagnosed with mitral valve prelapse?",                                    //12
        "Have you ever had rheumatic fever?",                                                     //13
        "Are you aware of any heart murmurs?",                                                     //14
        "Do you have high or low blodd pressure?",                                                 //15
        "Have you ever had a serious illness or major surgery? if yes explain",                    //16
        "Have you ever had radiation treatment, chemo treatment for tumor, growth or other condition",//17
        "Have you ever taken Fosameax, Zometa, Aredia or any other oral or intravenous treatment (bisphoshponates) for bone tumors, excessive calcium in your blood, or osteoporosis?", //18
        "Do you have inflammatory diseases, such as arthritis or rheumatism?",                  //19
        "Do you have any artificial joints/prosthesis?",                                        //20
        "Do you have any blood disorders, such as anemia, leukemia, etc?",                       //21
        "Have you ever bled excessively after being cut or injured?",                            //22
        "Do you have any stomach problems?",                                                     //23
        "Do you have any kidney problems?",                                                      //24
        "Do you have any liver problems?",                                                       //25
        "Are you diabetic?",                                                                    //26
        "Do you have fainting or dizzy spells?",                                                //27
        "Do you have asthma?",                                                                  //28
        "Do you have epilepsy or seizure disorders?",                                           //29
        "Do you or have you had venereal disease?",                                             //30
        "Have you tested HIV positive?",                                                        //31
        "DO you have AIDS?",                                                                    //32
        "Have you had or do you test positive for hepatitis?",                                  //33
        "Do you or have you had T.B.?",                                                         //34
        "Do you smoke, chew, use snuff or any other forms of tobacco?",                          //35
        "Do you regularly consume more than one or two alcoholic beverages daily?",             //36
        "Do you habitually use controlled substances?",                                         //37
        "Have you taken psychiatric treatment?",                                                //38
        "Have you taken any prescription drugs fenfluramine, fenfluramino combined with phentermine, dexfenfluramine, or other weight loss products?"                                        //39
    };
    private String NumStr[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
        "31", "32", "33", "34", "35", "36", "37", "38", "39"};

    private String buttonCmd [] = new String [5];
    Color buttonColors[] = { Color.GRAY, Color.CYAN, Color.GREEN, Color.MAGENTA, Color.ORANGE, Color.PINK, Color.RED, Color.YELLOW };
    private Container cp; // our contentpane
    int buttonLabelIndex = 0;
    public static int counter;
    private String CommentFileName;
    private Scanner input;
    private Formatter output; //object used to output text to a file

    MedDentalRecord record = new MedDentalRecord();

    public MedicalHistory(String FileName)
    {
        JScrollPane jsp;
        //setLayout(new GridLayout(3, 5));
        setLayout(new GridLayout(ArrSize, 4, 1, 1));
        String LocalFileName;
        String tempFileNm = "_MedHistQuestion";
        boolean decision = false;
        CommentFileName = FileName;//for dental comments
        Box box[] = new Box[ArrSize];
        for (int i = 0; i < ArrSize; i++)
        {
            box[i] = Box.createHorizontalBox(); //create box
            NoBoxVar[i] = false;
            YesBoxVar[i] = false;
        }
        LocalFileName = FileName + tempFileNm;
        //debug code
        //openFileWr(tempFileNm);
        decision = openFile(LocalFileName);
        if(decision)
        {
            readMedHistFile();
            closeFile();
        }
        //WriteMedHistFile();

        for(int i = 0; i < ArrSize; i++)
        {
            NoBox[i] = new JCheckBox("No", NoBoxVar[i]);
            NoBox[i].addItemListener(this);
            add(NoBox[i]);

            FieldName[i] = new JLabel(labelName[i]);
            add(FieldName[i]);

            YesBox[i] = new JCheckBox("Yes", YesBoxVar[i]);
            YesBox[i].addItemListener(this);
            add(YesBox[i]);

            dispArea[i] = new JTextArea(10, 15);
            dispArea[i].setEditable(true);
            jsp = new JScrollPane(dispArea[i], ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, 
                    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            box[i].add(jsp);
            add(box[i]);
        }
        this.setPreferredSize(new Dimension(1000, this.getPreferredSize().height));
        readCommentFile();
    } //end constructor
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
    public void WriteMedHistFile()
    {
        try
        {
            for (int i = 0; i < ArrSize; i++)
            {
                record.setNoBox(NoBoxVar[i]);
                System.out.printf("NoBoxVar[%d] = %b\n", i, NoBoxVar[i]);
                record.setYesBox(YesBoxVar[i]);
                output.format("%b %b\n", record.getNoBox(), record.getYesBox());
                System.out.printf("NoBox: %b YesBox: %b\n", record.getNoBox(), record.getYesBox());
            }

        }
        catch (FormatterClosedException formatterClosedException)
        {
            System.err.println("Error writing to file.");
            return;
        }
    }
    public void WriteCommentFile()
    {
        String LocalFile = CommentFileName + "D" + NumStr[0];
        File f[] = new File[ArrSize];

        for(int i=0; i<ArrSize; i++)
        {
            LocalFile = CommentFileName + "D" + NumStr[i];
            f[i] = new File(LocalFile);
            try 
            {
                FileWriter writer = new FileWriter(f[i]);
                dispArea[i].write(writer);  // Use TextComponent write
            } 
            catch (IOException ioex) 
            {
                System.err.println("Error writing to file.");
                System.exit(1);
            }
        }
    }
    public void readCommentFile()
    {
        String LocalFile = CommentFileName + "D" + NumStr[0];
        File f[] = new File[ArrSize];

        for(int i=0; i<ArrSize; i++)
        {
            LocalFile = CommentFileName + "D" + NumStr[i];
            f[i] = new File(LocalFile);
            try 
            {
                FileReader reader = new FileReader(f[i]);
                dispArea[i].read(reader, "");  // Use TextComponent read
            } 
            catch (IOException ioex) 
            {
                System.out.println("Error reading comment file.");
                //System.exit(1);
            }
        }
    }

    public void readMedHistFile()
    {
        int LocalBoxNo = 1;
        int LocalBoxYes = 1;
        int index = 0;

        try
        {
            while (input.hasNext())
            {
                record.setNoBox(input.nextBoolean());
                record.setYesBox(input.nextBoolean());

                NoBoxVar[index] = record.getNoBox();
                YesBoxVar[index] = record.getYesBox();
                //System.out.printf("YesBoxVar[%d] = %b\n", index, YesBoxVar[index]);

                System.out.printf("NoBox: %b YesBox: %b\n", record.getNoBox(), record.getYesBox());
                index++;
            }
        }
        catch (NoSuchElementException elementException)
        {
            System.err.println("File improperly formed.");
            input.close();//close file
            System.exit(1); //exit with error
        }
    }

    public void closeFile()
    {
        if (input != null)
            input.close();//close file
        if (output != null)
            output.close();
    }

    public void itemStateChanged(ItemEvent e)
    {

        Object source = e.getItemSelectable();
        System.out.printf("itemStateChanged executing...\n");
        setState();
    }
    void setState()
    {
        for(int i = 0; i < ArrSize; i++)
        {
            if(NoBox[i].isSelected())
                NoBoxVar[i] = true;
            else
                NoBoxVar[i] = false;
            //System.out.printf("NoBoxVar[%d] = %b\n", i, NoBoxVar[i]);
        }
        for(int i = 0; i < ArrSize; i++)
        {
            if(YesBox[i].isSelected())
                YesBoxVar[i] = true;
            else
                YesBoxVar[i] = false;
        }
    }
}
