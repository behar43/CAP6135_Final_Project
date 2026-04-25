package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.*;
import java.lang.*;

public class FullCustomDataDisplay extends JPanel
implements ActionListener
{
    //Private Data Members
    private String LfileName = "";
    private Scanner input;
    private Formatter output; //object used to output text to a file
    private static int ArrSize = 330;

    private static String lname[] = new String[ArrSize];
    private static String lwidgetName[] = new String[ArrSize];
    private static String bname[] = new String[ArrSize];
    private static String tname[] = new String[ArrSize];
    private static String fname[] = new String[ArrSize];
    private static String rname[] = new String[ArrSize];
    private static String sname[] = new String[ArrSize];
    private static String sorientation[] = new String[ArrSize];
    private static int Xpos[] = new int[ArrSize];
    private static int Ypos[] = new int[ArrSize];
    private static int bXpos[] = new int[ArrSize];
    private static int bYpos[] = new int[ArrSize];
    private static int rXpos[] = new int[ArrSize];
    private static int rYpos[] = new int[ArrSize];
    private static int sXpos[] = new int[ArrSize];
    private static int sYpos[] = new int[ArrSize];
    private static int tXpos[] = new int[ArrSize];
    private static int tYpos[] = new int[ArrSize];
    private static int fXpos[] = new int[ArrSize];
    private static int fYpos[] = new int[ArrSize];
    private static int tWidth[] = new int[ArrSize];
    private static int tHeight[] = new int[ArrSize];
    private static int bWidth[] = new int[ArrSize];
    private static int bHeight[] = new int[ArrSize];
    private static int rWidth[] = new int[ArrSize];
    private static int rHeight[] = new int[ArrSize];
    private static int sWidth[] = new int[ArrSize];
    private static int sHeight[] = new int[ArrSize];
    private static String risVisible[] = new String[ArrSize];
    private static String sisVisible[] = new String[ArrSize];
    private static int counter;
    private static int bcounter;
    private static int tcounter;
    private static int fcounter;
    private static int rcounter;
    private static int scounter;
    private JLabel labelArr[] = new JLabel[ArrSize];
    private JButton buttonArr[] = new JButton[ArrSize];
    private JTextArea dispArea[] = new JTextArea[ArrSize];
    private JTextField textFieldArr[] = new JTextField[ArrSize];
    private RoundButton roundbuttonArr[] = new RoundButton[ArrSize];
    private PolygonButton segmentbuttonArr[] = new PolygonButton[ArrSize];
    private ImageIcon cup[] = new ImageIcon[ArrSize];

    Color buttonColors[] = { Color.WHITE, Color.BLUE, Color.RED, Color.BLACK, Color.ORANGE, Color.PINK, Color.GREEN, Color.YELLOW };


    private static double datax_south[] = {13.66, 14.44, 15.29, 16.17, 17.1, 18.05, 19.02, 20, 20.98, 21.95, 22.9, 23.73, 24.71, 25.56, 26.34, 27.07, 27.73, 28.31,
        29.52, 28.33, 27.07, 25.74, 24.35, 22.93, 21.47, 20, 18.53, 17.07, 15.65, 14.26, 12.93, 11.67, 10.48, 11.69, 12.27, 12.93, 13.66};
    private static double datay_south[] = {27.73, 28.31, 28.82, 29.24, 29.57, 29.81, 29.95, 30, 29.95, 29.81, 29.57, 29.24, 28.82, 28.31, 27.73, 27.07, 26.34, 25.56,
        31.6, 32.47, 33.23, 33.86, 34.35, 34.71, 34.93, 35, 34.93, 34.71, 34.35, 33.86, 33.23, 32.47, 31.6, 25.56, 26.34, 27.07, 27.73};
    private static int npts_south = 37;
    private static double offset_south_x = 10.66; //13.66;
    private static double offset_south_y = 27.73;

    private static double datax_west[] = {5, 5.07, 5.29, 5.65, 6.14, 6.77, 7.53, 8.4, 9.39, 10.48, 13.66, 12.93, 12.27, 11.69, 11.18, 10.76, 10.43, 
        10.19, 10.05, 10, 10.05, 10.19, 10.43, 10.76, 11.18, 11.69, 12.27, 12.93, 13.66, 10.48, 9.39, 8.4, 7.53, 6.77, 6.14, 5.65, 5.29,
        5.07, 5};
    private static double datay_west[] = {20, 21.47, 22.93, 24.35, 25.74, 27.07, 28.33, 29.52, 30.61, 31.6, 27.73, 27.07, 26.34, 25.56, 24.71, 23.83,
        22.9, 21.95, 20.98, 20, 19.02, 18.05, 17.1, 16.17, 15.29, 14.44, 13.66, 12.93, 12.27, 8.4, 9.39, 10.48, 11.67, 12.93, 14.26, 15.65, 17.07,
        18.53, 20};
    private static int npts_west = 39;
    private static double offset_west_x = 5;
    private static double offset_west_y = 10;//20;

    private static double datax_north[] = {20, 21.47, 22.93, 24.35, 25.74, 27.07, 28.33, 29.52, 25.56, 24.71, 23.83, 22.9, 21.95, 20.98, 20, 19.02,
        18.05, 17.1, 16.17, 15.29, 14.44, 13.66, 10.48, 11.67, 12.93, 14.26, 15.65, 17.07, 18.53, 20};
    private static double datay_north[] = {5, 5.07, 5.29, 5.65, 6.14, 6.77, 7.53, 8.4, 12.27, 11.69, 11.18, 10.76, 10.43, 10.19, 10.05, 10, 10.05,
        10.19, 10.43, 10.76, 11.18, 11.69, 12.27, 8.4, 7.53, 6.77, 6.14, 5.65, 5.29, 5.07, 5};
    private static int npts_north = 30;
    private static double offset_north_x = 9.52;//20;
    private static double offset_north_y = 5;

    private static double datax_east[] = {26.34, 27.07, 27.73, 28.31, 28.82, 29.24, 29.57, 29.81, 29.95, 30, 29.95, 29.81, 29.57, 29.24, 28.82, 28.31,
        27.73, 27.07, 26.34, 29.52, 30.61, 31.6, 32.47, 33.23, 33.86, 34.35, 34.71, 34.93, 35, 34.93, 34.71, 34.35, 33.86, 33.23, 32.47, 31.6,
        30.61, 29.52, 26.34};
    private static double datay_east[] = {12.27, 12.93, 13.66, 14.44, 15.29, 16.17, 17.1, 18.05, 19.02, 20, 20.98, 21.95, 22.9, 23.83, 24.71, 25.56,
        26.34, 27.07, 27.73, 31.6, 30.61, 29.52, 28.33, 27.07, 25.74, 24.35, 22.93, 21.47, 20, 18.53, 17.07, 15.65, 14.26, 12.93, 11.67, 10.48,
        9.39, 8.4, 12.27};
    private static int npts_east = 39;
    private static double offset_east_x = 26.34;
    private static double offset_east_y = 8.4;//12.27;

    private static int datax_bridge[] = {0, 50, 50, 47, 47, 3, 3, 0, 0};
    private static int datay_bridge[] = {0, 0, 6, 6, 3, 3, 6, 6, 0};
    private static int npts_bridge = 9;

    private static int datax_anchor[] = {0, 0, 3, 3, 0};
    private static int datay_anchor[] = {0, 6, 6, 0, 0};
    private static int npts_anchor = 5;

    //private PolygonButton TestButton;
    //private static String TestString = "gray";

    //local object
    private CustomDataRecord record = new CustomDataRecord();

    public FullCustomDataDisplay() 
    {
    }
    public FullCustomDataDisplay(String FileName)
    {
        int i = 0;
        boolean decision = false;
        Insets insets;
        Dimension size;
        JScrollPane jsp;
        String testStr = "Tooth";
        String tempFileNm = "dentalTeeth.nim";
        String orientation_south = "south";
        String orientation_west = "west";
        String orientation_north = "north";
        String orientation_east = "east";
        String orientation_bridge = "bridge";
        String orientation_anchor = "anchor";

        Polygon p_south = new Polygon();
        Polygon p_west = new Polygon();
        Polygon p_north = new Polygon();
        Polygon p_east = new Polygon();
        Polygon p_bridge = new Polygon();
        Polygon p_anchor = new Polygon();

        //Polygon p_temp = new Polygon();
        //Polygon vertices;
        //double corrx [] = {10.5, 20.2, 30.3, 10.5};
        //double corry [] = {10.6, 30.3, 30.3, 10.6};
        //int npts_temp = 3;

        //FullCustomDataDisplay listener = new FullCustomDataDisplay();//this causes a crash unknown origin
        //temp variable
        //cup[0] = new ImageIcon("tooth1.jpg");  
        Box box[] = new Box[ArrSize];
        for (i = 0; i < ArrSize; i++)
        {
            box[i] = Box.createHorizontalBox(); //create box
        }
        LfileName = FileName;
        decision = openFile(FileName);
        System.out.printf("finish opening config file\n");
        if(!decision)
        {
            openFile(tempFileNm);
            readConfigFile();
            closeFile();
            openFileWr(FileName);
            WriteConfigFile();
            closeFile();
        }
        else
        {
            readConfigFile();
            closeFile();
        }

        setLayout(null);

        for (i = 0; i < counter; i++)
        {
            labelArr[i] = new JLabel(lname[i]);
            add(labelArr[i]);
            insets = getInsets();
            size = labelArr[i].getPreferredSize();
            labelArr[i].setBounds(Xpos[i] + insets.left, Ypos[i] + insets.top, size.width, size.height);
        }
        for (i = 0; i < bcounter; i++)
        {
            //buttonArr[i] = new JButton(bname[i]);
            cup[i] = new ImageIcon(bname[i]);
            buttonArr[i] = new JButton(cup[i]);
            testStr = "Tooth" + i;
            buttonArr[i].setActionCommand(testStr);
            buttonArr[i].addActionListener(this);
            add(buttonArr[i]);
            insets = getInsets();
            size = buttonArr[i].getPreferredSize();
            //buttonArr[i].setBounds(bXpos[i] + insets.left, bYpos[i] + insets.top, size.width, size.height);
            buttonArr[i].setBounds(bXpos[i] + insets.left, bYpos[i] + insets.top, bWidth[i], bHeight[i]);
            //buttonArr[i].setBounds(bXpos[i] + insets.left, bYpos[i] + insets.top, 25, 25);
        }
        for (i = 0; i < rcounter; i++)
        {
            testStr = "Seg" + i;
            roundbuttonArr[i] = new RoundButton(testStr);
            //roundbuttonArr[i].addActionListener(listener);//this crashes the code
            roundbuttonArr[i].addActionListener(this);
            add(roundbuttonArr[i]);
            insets = getInsets();
            size = roundbuttonArr[i].getPreferredSize();
            if((rname[i].compareTo("gray")) == 0)
            {
                roundbuttonArr[i].setBackground(buttonColors[0]);
            }
            else if((rname[i].compareTo("blue")) == 0)
            {
                roundbuttonArr[i].setBackground(buttonColors[1]);
            }
            else if((rname[i].compareTo("red")) == 0)
            {
                roundbuttonArr[i].setBackground(buttonColors[2]);
            }
            if((risVisible[i].compareTo("true")) == 0)
                roundbuttonArr[i].setVisible(true);
            else
                roundbuttonArr[i].setVisible(false);
            roundbuttonArr[i].setBounds(rXpos[i] + insets.left, rYpos[i] + insets.top, rWidth[i], rHeight[i]);
            //roundbuttonArr[i].setBounds(rXpos[i] + insets.left, bYpos[i] + insets.top, 10, 10);
        }
        // set polygon coordinates
        for(int j = 0; j<npts_south; j++)
        {
            double tempx = datax_south[j] - offset_south_x;
            double tempy = datay_south[j] - offset_south_y;
            p_south.addPoint((int)tempx, (int)tempy);
        }
        for(int j = 0; j<npts_west; j++)
        {
            double tempx = datax_west[j] - offset_west_x;
            double tempy = datay_west[j] - offset_west_y;
            p_west.addPoint((int)tempx, (int)tempy);
        }
        for(int j = 0; j<npts_north; j++)
        {
            double tempx = datax_north[j] - offset_north_x;
            double tempy = datay_north[j] - offset_north_y;
            p_north.addPoint((int)tempx, (int)tempy);
        }
        for(int j = 0; j<npts_east; j++)
        {
            double tempx = datax_east[j] - offset_east_x;
            double tempy = datay_east[j] - offset_east_y;
            p_east.addPoint((int)tempx, (int)tempy);
        }
        for(int j = 0; j<npts_bridge; j++)
        {
            p_bridge.addPoint(datax_bridge[j], datay_bridge[j]);
        }
        for(int j = 0; j<npts_anchor; j++)
        {
            p_anchor.addPoint(datax_anchor[j], datay_anchor[j]);
        }
        //Actualy place polygon in User Interface
        for (i = 0; i < scounter; i++)
        {
            testStr = "polySeg" + i;
            if(sorientation[i].compareTo(orientation_south) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_south);
            else if(sorientation[i].compareTo(orientation_west) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_west);
            else if(sorientation[i].compareTo(orientation_north) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_north);
            else if(sorientation[i].compareTo(orientation_east) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_east);
            else if(sorientation[i].compareTo(orientation_bridge) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_bridge);
            else if(sorientation[i].compareTo(orientation_anchor) == 0)
                segmentbuttonArr[i] = new PolygonButton(p_anchor);
            segmentbuttonArr[i].setText(testStr);
            //roundbuttonArr[i].addActionListener(listener);//this crashes the code
            segmentbuttonArr[i].addActionListener(this);
            add(segmentbuttonArr[i]);
            insets = getInsets();
            size = segmentbuttonArr[i].getPreferredSize();
            if((sname[i].compareTo("gray")) == 0)
            {
                segmentbuttonArr[i].setBackground(buttonColors[0]);
            }
            else if((sname[i].compareTo("blue")) == 0)
            {
                segmentbuttonArr[i].setBackground(buttonColors[1]);
            }
            else if((sname[i].compareTo("red")) == 0)
            {
                segmentbuttonArr[i].setBackground(buttonColors[2]);
            }
            else
            {
                segmentbuttonArr[i].setBackground(buttonColors[3]);
            }
            if((sisVisible[i].compareTo("true")) == 0)
                segmentbuttonArr[i].setVisible(true);
            else
                segmentbuttonArr[i].setVisible(false);
            Rectangle r = new Rectangle (sXpos[i] + insets.left, sYpos[i] + insets.top, size.width, size.height);
            segmentbuttonArr[i].setBounds(r);
        }
        for (i = 0; i < tcounter; i++)
        {
            dispArea[i] = new JTextArea(10, 15);
            dispArea[i].setEditable(true);
            jsp = new JScrollPane(dispArea[i], ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            box[i].add(jsp);
            add(box[i]);
            insets = getInsets();
            size = labelArr[i].getPreferredSize();
            box[i].setBounds(tXpos[i] + insets.left, tYpos[i] + insets.top, tWidth[i] + size.width, tHeight[i] + size.height);
        }
        for (i = 0; i < fcounter; i++)
        {
            textFieldArr[i] = new JTextField(fname[i]);
            add(textFieldArr[i]);
            insets = getInsets();
            size = textFieldArr[i].getPreferredSize();
            textFieldArr[i].setBounds(fXpos[i] + insets.left, fYpos[i] + insets.top, size.width, size.height);
        }
        readNotesFile(FileName);
    }

    //Function: opens config file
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
            System.err.println("Error creating file.");
            System.exit(1);
        }
    }
    public void WriteConfigFile()
    {
        String labelWidgName = "label_widget";
        String buttonWidgName = "button_widget";
        String textWidgName = "display_widget";
        String textFieldWidgName = "textfield_widget";
        String roundSegWidgName = "roundseg_widget";
        String polygonSegWidgName = "polygon_widget";
        String tvisible = "true";

        try
        {

            for (int i = 0; i < counter; i++)
            {
                record.setWidgetName(labelWidgName);
                record.setXpos(Xpos[i]);
                record.setYpos(Ypos[i]);
                record.setLabelName(lname[i]);

                output.format("%s %d %d %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName());
                System.out.printf("widget name: %s X: %d Y: %d name: %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName());
            }

            for (int i = 0; i < tcounter; i++)
            {
                record.setWidgetName(textWidgName);
                record.setXpos(tXpos[i]);
                record.setYpos(tYpos[i]);
                record.setLabelName(tname[i]);
                record.setWidth(tWidth[i]);
                record.setHeight(tHeight[i]);

                output.format("%s %d %d %s %d %d\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight() );
                System.out.printf("widget name: %s X: %d Y: %d name: %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName());
            }

            for (int i = 0; i < bcounter; i++)
            {
                record.setWidgetName(buttonWidgName);
                record.setXpos(bXpos[i]);
                record.setYpos(bYpos[i]);
                record.setLabelName(bname[i]);
                record.setWidth(bWidth[i]);
                record.setHeight(bHeight[i]);

                output.format("%s %d %d %s %d %d\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight());
                System.out.printf("widget name: %s X: %d Y: %d name: %s Width %d Height %d\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight());
            }
            for (int i = 0; i < rcounter; i++)
            {
                record.setWidgetName(roundSegWidgName);
                record.setXpos(rXpos[i]);
                record.setYpos(rYpos[i]);
                record.setLabelName(rname[i]);
                record.setWidth(rWidth[i]);
                record.setHeight(rHeight[i]);
                record.setVisibility(risVisible[i]);

                output.format("%s %d %d %s %d %d %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight(), record.getVisibility());
                System.out.printf("widget name: %s X: %d Y: %d name: %s Width %d Height %d Visibility %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight(), record.getVisibility());
            }
            for (int i = 0; i < scounter; i++)
            {
                record.setWidgetName(polygonSegWidgName);
                record.setXpos(sXpos[i]);
                record.setYpos(sYpos[i]);
                record.setLabelName(sname[i]);
                record.setOrientation(sorientation[i]);
                record.setVisibility(sisVisible[i]);

                output.format("%s %d %d %s %s %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getOrientation(), record.getVisibility());
                System.out.printf("widget name: %s X: %d Y: %d name: %s Orientation %s Visibility %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getOrientation(), record.getVisibility());
            }
        }
        catch (FormatterClosedException formatterClosedException)
        {
            System.err.println("Error writing to file.");
            return;
        }
    }
    public void readConfigFile()
    {
        String labelWidgName = "label_widget";
        String buttonWidgName = "button_widget";
        String textWidgName = "display_widget";
        String textFieldWidgName = "textfield_widget";
        String roundSegWidgName = "roundseg_widget";
        String polygonSegWidgName = "polygon_widget";

        counter = 0;
        bcounter = 0;
        tcounter = 0;
        fcounter = 0;
        rcounter = 0;
        scounter = 0;

        try // read records from file using Scanner object
        {
            while (input.hasNext())
            {
                record = record.ReadFromFile(input);

                System.out.printf("widget name: %s X: %d Y: %d name: %s Width %d Height %d Orientation %s Visibility %s\n", record.getWidgetName(), record.getXpos(), record.getYpos(), record.getLabelName(), record.getWidth(), record.getHeight(), record.getOrientation(), record.getVisibility());
                if ((record.getWidgetName().compareTo(labelWidgName)) == 0)
                {
                    //lwidgetName[counter] = record.getWidgetName();
                    lname[counter] = record.getLabelName();
                    Xpos[counter] = record.getXpos();
                    Ypos[counter] = record.getYpos();
                    counter++;
                }
                else if ((record.getWidgetName().compareTo(buttonWidgName)) == 0)
                {
                    bname[bcounter] = record.getLabelName();
                    bXpos[bcounter] = record.getXpos();
                    bYpos[bcounter] = record.getYpos();
                    bWidth[bcounter] = record.getWidth();
                    bHeight[bcounter] = record.getHeight();
                    bcounter++;
                }
                else if ((record.getWidgetName().compareTo(roundSegWidgName)) == 0)
                {
                    rname[rcounter] = record.getLabelName();
                    rXpos[rcounter] = record.getXpos();
                    rYpos[rcounter] = record.getYpos();
                    rWidth[rcounter] = record.getWidth();
                    rHeight[rcounter] = record.getHeight();
                    risVisible[rcounter] = record.getVisibility();
                    rcounter++;
                }
                else if ((record.getWidgetName().compareTo(polygonSegWidgName)) == 0)
                {
                    sname[scounter] = record.getLabelName();
                    sXpos[scounter] = record.getXpos();
                    sYpos[scounter] = record.getYpos();
                    sWidth[scounter] = record.getWidth();
                    sHeight[scounter] = record.getHeight();
                    sorientation[scounter] = record.getOrientation();
                    sisVisible[scounter] = record.getVisibility();
                    scounter++;
                }
                else if ((record.getWidgetName().compareTo(textWidgName)) == 0)
                {
                    tname[tcounter] = record.getLabelName();
                    tXpos[tcounter] = record.getXpos();
                    tYpos[tcounter] = record.getYpos();
                    tWidth[tcounter] = record.getWidth();
                    tHeight[tcounter] = record.getHeight();
                    tcounter++;
                }
                else if ((record.getWidgetName().compareTo(textFieldWidgName)) == 0)
                {
                    fname[fcounter] = record.getLabelName();
                    fXpos[fcounter] = record.getXpos();
                    fYpos[fcounter] = record.getYpos();
                    fcounter++;
                }
            }//END while(input.hasNext())
        }//END try
        catch (NoSuchElementException elementException)
        {
            System.err.println("File improperly formed.");
            input.close();//close file
            System.exit(1); //exit with error
        }
    }// END void readConfigFile()
     //Function:closeFile
    public void closeFile()
    {
        if (input != null)
            input.close();//close file
        if (output != null)
        {
            output.close();
            //System.out.printf("DEBUG: output.close\n");
        }
    }
    public void WriteNotesFile(String FileName)
    {
        String LocalFile = "";
        File f[] = new File[tcounter];

        for(int i=0; i<tcounter; i++)
        {
            LocalFile = FileName + "N" + String.valueOf(i);
            f[i] = new File(LocalFile);
            try 
            {
                FileWriter writer = new FileWriter(f[i]);
                dispArea[i].write(writer);  // Use TextComponent write
            } 
            catch (IOException ioex) 
            {
                System.err.println("Error writing to notes file.");
                System.exit(1);
            }
        }
    }
    public void readNotesFile(String FileName)
    {
        String LocalFile = "";
        File f[] = new File[tcounter];

        for(int i=0; i<tcounter; i++)
        {
            LocalFile = FileName + "N" + String.valueOf(i);
            f[i] = new File(LocalFile);
            try 
            {
                FileReader reader = new FileReader(f[i]);
                dispArea[i].read(reader, "");  // Use TextComponent read
            } 
            catch (IOException ioex) 
            {
                System.out.println("Error reading notes file.");
                //System.exit(1);
            }
        }
    }
    public void actionPerformed(ActionEvent ae)
    {
        String cblue = "blue";
        String cgray = "gray";
        String cred = "red";

        Insets insets;
        Dimension size;

        String ac = ae.getActionCommand();//action listener to execute command

        System.out.println("Button Pressed: " + ae.getActionCommand());

        if(ac.equals("Tooth0"))
        {
            if(risVisible[0].compareTo("true") == 0)
            {
                roundbuttonArr[0].setVisible(false);
                for(int i = 0; i<=3; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[0] = "false";
            }
            else
            {
                roundbuttonArr[0].setVisible(true);
                for(int i = 0; i<=3; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[0] = "true";
            }
            System.out.println("risVisible: " + risVisible[0]);
        }
        else if(ac.equals("Tooth1"))
        {
            if((risVisible[1].compareTo("true") == 0) && (sisVisible[64].compareTo("false") == 0))
            {
                roundbuttonArr[1].setVisible(false);
                for(int i = 4; i<=7; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[1] = "false";
                sisVisible[64] = "true";
                segmentbuttonArr[64].setVisible(true);
            }
            else if((risVisible[1].compareTo("false") == 0) && (sisVisible[64].compareTo("true") == 0))
            {
                roundbuttonArr[1].setVisible(true);
                for(int i = 4; i<=7; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[1] = "true";
                sisVisible[64] = "true";
                segmentbuttonArr[64].setVisible(true);
            }
            else if((risVisible[1].compareTo("true") == 0) && (sisVisible[64].compareTo("true") == 0))
            {
                roundbuttonArr[1].setVisible(false);
                for(int i = 4; i<=7; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[1] = "false";
                sisVisible[64] = "false";
                segmentbuttonArr[64].setVisible(false);
            }
            else
            {
                roundbuttonArr[1].setVisible(true);
                for(int i = 4; i<=7; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[1] = "true";
                sisVisible[64] = "false";
                segmentbuttonArr[64].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[1]);
        }
        else if(ac.equals("Tooth2"))
        {
            if((risVisible[2].compareTo("true") == 0) && (sisVisible[65].compareTo("false") == 0))
            {
                roundbuttonArr[2].setVisible(false);
                for(int i = 8; i<=11; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[2] = "false";
                sisVisible[65] = "true";
                segmentbuttonArr[65].setVisible(true);
            }
            else if((risVisible[2].compareTo("false") == 0) && (sisVisible[65].compareTo("true") == 0))
            {
                roundbuttonArr[2].setVisible(true);
                for(int i = 8; i<=11; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[2] = "true";
                sisVisible[65] = "true";
                segmentbuttonArr[65].setVisible(true);
            }
            else if((risVisible[2].compareTo("true") == 0) && (sisVisible[65].compareTo("true") == 0))
            {
                roundbuttonArr[2].setVisible(false);
                for(int i = 8; i<=11; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[2] = "false";
                sisVisible[65] = "false";
                segmentbuttonArr[65].setVisible(false);
            }
            else
            {
                roundbuttonArr[2].setVisible(true);
                for(int i = 8; i<=11; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[2] = "true";
                sisVisible[65] = "false";
                segmentbuttonArr[65].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[2]);
        }
        else if(ac.equals("Tooth3"))
        {
            if((risVisible[3].compareTo("true") == 0) && (sisVisible[66].compareTo("false") == 0))
            {
                roundbuttonArr[3].setVisible(false);
                for(int i = 12; i<=15; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[3] = "false";
                sisVisible[66] = "true";
                segmentbuttonArr[66].setVisible(true);
            }
            else if((risVisible[3].compareTo("false") == 0) && (sisVisible[66].compareTo("true") == 0))
            {
                roundbuttonArr[3].setVisible(true);
                for(int i = 12; i<=15; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[3] = "true";
                sisVisible[66] = "true";
                segmentbuttonArr[66].setVisible(true);
            }
            else if((risVisible[3].compareTo("true") == 0) && (sisVisible[66].compareTo("true") == 0))
            {
                roundbuttonArr[3].setVisible(false);
                for(int i = 12; i<=15; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[3] = "false";
                sisVisible[66] = "false";
                segmentbuttonArr[66].setVisible(false);
            }
            else
            {
                roundbuttonArr[3].setVisible(true);
                for(int i = 12; i<=15; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[3] = "true";
                sisVisible[66] = "false";
                segmentbuttonArr[66].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[3]);
        }
        else if(ac.equals("Tooth4"))
        {
            if((risVisible[4].compareTo("true") == 0) && (sisVisible[67].compareTo("false") == 0))
            {
                roundbuttonArr[4].setVisible(false);
                for(int i = 16; i<=19; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[4] = "false";
                sisVisible[67] = "true";
                segmentbuttonArr[67].setVisible(true);
            }
            else if((risVisible[4].compareTo("false") == 0) && (sisVisible[67].compareTo("true") == 0))
            {
                roundbuttonArr[4].setVisible(true);
                for(int i = 16; i<=19; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[4] = "true";
                sisVisible[67] = "true";
                segmentbuttonArr[67].setVisible(true);
            }
            else if((risVisible[4].compareTo("true") == 0) && (sisVisible[67].compareTo("true") == 0))
            {
                roundbuttonArr[4].setVisible(false);
                for(int i = 16; i<=19; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[4] = "false";
                sisVisible[67] = "false";
                segmentbuttonArr[67].setVisible(false);
            }
            else
            {
                roundbuttonArr[4].setVisible(true);
                for(int i = 16; i<=19; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[4] = "true";
                sisVisible[67] = "false";
                segmentbuttonArr[67].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[4]);
        }
        else if(ac.equals("Tooth5"))
        {
            if((risVisible[5].compareTo("true") == 0) && (sisVisible[68].compareTo("false") == 0))
            {
                roundbuttonArr[5].setVisible(false);
                for(int i = 20; i<=23; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[5] = "false";
                sisVisible[68] = "true";
                segmentbuttonArr[68].setVisible(true);
            }
            else if((risVisible[5].compareTo("false") == 0) && (sisVisible[68].compareTo("true") == 0))
            {
                roundbuttonArr[5].setVisible(true);
                for(int i = 20; i<=23; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[5] = "true";
                sisVisible[68] = "true";
                segmentbuttonArr[68].setVisible(true);
            }
            else if((risVisible[5].compareTo("true") == 0) && (sisVisible[68].compareTo("true") == 0))
            {
                roundbuttonArr[5].setVisible(false);
                for(int i = 20; i<=23; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[5] = "false";
                sisVisible[68] = "false";
                segmentbuttonArr[68].setVisible(false);
            }
            else
            {
                roundbuttonArr[5].setVisible(true);
                for(int i = 20; i<=23; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[5] = "true";
                sisVisible[68] = "false";
                segmentbuttonArr[68].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[5]);
        }
        else if(ac.equals("Tooth6"))
        {
            if((risVisible[6].compareTo("true") == 0) && (sisVisible[69].compareTo("false") == 0))
            {
                roundbuttonArr[6].setVisible(false);
                for(int i = 24; i<=27; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[6] = "false";
                sisVisible[69] = "true";
                segmentbuttonArr[69].setVisible(true);
            }
            else if((risVisible[6].compareTo("false") == 0) && (sisVisible[69].compareTo("true") == 0))
            {
                roundbuttonArr[6].setVisible(true);
                for(int i = 24; i<=27; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[6] = "true";
                sisVisible[69] = "true";
                segmentbuttonArr[69].setVisible(true);
            }
            else if((risVisible[6].compareTo("true") == 0) && (sisVisible[69].compareTo("true") == 0))
            {
                roundbuttonArr[6].setVisible(false);
                for(int i = 24; i<=27; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[6] = "false";
                sisVisible[69] = "false";
                segmentbuttonArr[69].setVisible(false);
            }
            else
            {
                roundbuttonArr[6].setVisible(true);
                for(int i = 24; i<=27; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[6] = "true";
                sisVisible[69] = "false";
                segmentbuttonArr[69].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[6]);
        }
        else if(ac.equals("Tooth7"))
        {
            if((risVisible[7].compareTo("true") == 0) && (sisVisible[70].compareTo("false") == 0))
            {
                roundbuttonArr[7].setVisible(false);
                for(int i = 28; i<=31; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[7] = "false";
                sisVisible[70] = "true";
                segmentbuttonArr[70].setVisible(true);
            }
            else if((risVisible[7].compareTo("false") == 0) && (sisVisible[70].compareTo("true") == 0))
            {
                roundbuttonArr[7].setVisible(true);
                for(int i = 28; i<=31; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[7] = "true";
                sisVisible[70] = "true";
                segmentbuttonArr[70].setVisible(true);
            }
            else if((risVisible[7].compareTo("true") == 0) && (sisVisible[70].compareTo("true") == 0))
            {
                roundbuttonArr[7].setVisible(false);
                for(int i = 28; i<=31; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[7] = "false";
                sisVisible[70] = "false";
                segmentbuttonArr[70].setVisible(false);
            }
            else
            {
                roundbuttonArr[7].setVisible(true);
                for(int i = 28; i<=31; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[7] = "true";
                sisVisible[70] = "false";
                segmentbuttonArr[70].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[7]);
        }
        else if(ac.equals("Tooth8"))
        {
            if((risVisible[8].compareTo("true") == 0) && (sisVisible[71].compareTo("false") == 0))
            {
                roundbuttonArr[8].setVisible(false);
                for(int i = 32; i<=35; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[8] = "false";
                sisVisible[71] = "true";
                segmentbuttonArr[71].setVisible(true);
            }
            else if((risVisible[8].compareTo("false") == 0) && (sisVisible[71].compareTo("true") == 0))
            {
                roundbuttonArr[8].setVisible(true);
                for(int i = 32; i<=35; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[8] = "true";
                sisVisible[71] = "true";
                segmentbuttonArr[71].setVisible(true);
            }
            else if((risVisible[8].compareTo("true") == 0) && (sisVisible[71].compareTo("true") == 0))
            {
                roundbuttonArr[8].setVisible(false);
                for(int i = 32; i<=35; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[8] = "false";
                sisVisible[71] = "false";
                segmentbuttonArr[71].setVisible(false);
            }
            else
            {
                roundbuttonArr[8].setVisible(true);
                for(int i = 32; i<=35; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[8] = "true";
                sisVisible[71] = "false";
                segmentbuttonArr[71].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[8]);
        }
        else if(ac.equals("Tooth9"))
        {
            if((risVisible[9].compareTo("true") == 0) && (sisVisible[72].compareTo("false") == 0))
            {
                roundbuttonArr[9].setVisible(false);
                for(int i = 36; i<=39; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[9] = "false";
                sisVisible[72] = "true";
                segmentbuttonArr[72].setVisible(true);
            }
            else if((risVisible[9].compareTo("false") == 0) && (sisVisible[72].compareTo("true") == 0))
            {
                roundbuttonArr[9].setVisible(true);
                for(int i = 36; i<=39; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[9] = "true";
                sisVisible[72] = "true";
                segmentbuttonArr[72].setVisible(true);
            }
            else if((risVisible[9].compareTo("true") == 0) && (sisVisible[72].compareTo("true") == 0))
            {
                roundbuttonArr[9].setVisible(false);
                for(int i = 36; i<=39; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[9] = "false";
                sisVisible[72] = "false";
                segmentbuttonArr[72].setVisible(false);
            }
            else
            {
                roundbuttonArr[9].setVisible(true);
                for(int i = 36; i<=39; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[9] = "true";
                sisVisible[72] = "false";
                segmentbuttonArr[72].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[9]);
        }
        else if(ac.equals("Tooth10"))
        {
            if((risVisible[10].compareTo("true") == 0) && (sisVisible[73].compareTo("false") == 0))
            {
                roundbuttonArr[10].setVisible(false);
                for(int i = 40; i<=43; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[10] = "false";
                sisVisible[73] = "true";
                segmentbuttonArr[73].setVisible(true);
            }
            else if((risVisible[10].compareTo("false") == 0) && (sisVisible[73].compareTo("true") == 0))
            {
                roundbuttonArr[10].setVisible(true);
                for(int i = 40; i<=43; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[10] = "true";
                sisVisible[73] = "true";
                segmentbuttonArr[73].setVisible(true);
            }
            else if((risVisible[10].compareTo("true") == 0) && (sisVisible[73].compareTo("true") == 0))
            {
                roundbuttonArr[10].setVisible(false);
                for(int i = 40; i<=43; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[10] = "false";
                sisVisible[73] = "false";
                segmentbuttonArr[73].setVisible(false);
            }
            else
            {
                roundbuttonArr[10].setVisible(true);
                for(int i = 40; i<=43; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[10] = "true";
                sisVisible[73] = "false";
                segmentbuttonArr[73].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[10]);
        }
        else if(ac.equals("Tooth11"))
        {
            if((risVisible[11].compareTo("true") == 0) && (sisVisible[74].compareTo("false") == 0))
            {
                roundbuttonArr[11].setVisible(false);
                for(int i = 44; i<=47; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[11] = "false";
                sisVisible[74] = "true";
                segmentbuttonArr[74].setVisible(true);
            }
            else if((risVisible[11].compareTo("false") == 0) && (sisVisible[74].compareTo("true") == 0))
            {
                roundbuttonArr[11].setVisible(true);
                for(int i = 44; i<=47; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[11] = "true";
                sisVisible[74] = "true";
                segmentbuttonArr[74].setVisible(true);
            }
            else if((risVisible[11].compareTo("true") == 0) && (sisVisible[74].compareTo("true") == 0))
            {
                roundbuttonArr[11].setVisible(false);
                for(int i = 44; i<=47; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[11] = "false";
                sisVisible[74] = "false";
                segmentbuttonArr[74].setVisible(false);
            }
            else
            {
                roundbuttonArr[11].setVisible(true);
                for(int i = 44; i<=47; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[11] = "true";
                sisVisible[74] = "false";
                segmentbuttonArr[74].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[11]);
        }
        else if(ac.equals("Tooth12"))
        {
            if((risVisible[12].compareTo("true") == 0) && (sisVisible[75].compareTo("false") == 0))
            {
                roundbuttonArr[12].setVisible(false);
                for(int i = 48; i<=51; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[12] = "false";
                sisVisible[75] = "true";
                segmentbuttonArr[75].setVisible(true);
            }
            else if((risVisible[12].compareTo("false") == 0) && (sisVisible[75].compareTo("true") == 0))
            {
                roundbuttonArr[12].setVisible(true);
                for(int i = 48; i<=51; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[12] = "true";
                sisVisible[75] = "true";
                segmentbuttonArr[75].setVisible(true);
            }
            else if((risVisible[12].compareTo("true") == 0) && (sisVisible[75].compareTo("true") == 0))
            {
                roundbuttonArr[12].setVisible(false);
                for(int i = 48; i<=51; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[12] = "false";
                sisVisible[75] = "false";
                segmentbuttonArr[75].setVisible(false);
            }
            else
            {
                roundbuttonArr[12].setVisible(true);
                for(int i = 48; i<=51; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[12] = "true";
                sisVisible[75] = "false";
                segmentbuttonArr[75].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[12]);
        }
        else if(ac.equals("Tooth13"))
        {
            if((risVisible[13].compareTo("true") == 0) && (sisVisible[76].compareTo("false") == 0))
            {
                roundbuttonArr[13].setVisible(false);
                for(int i = 52; i<=55; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[13] = "false";
                sisVisible[76] = "true";
                segmentbuttonArr[76].setVisible(true);
            }
            else if((risVisible[13].compareTo("false") == 0) && (sisVisible[76].compareTo("true") == 0))
            {
                roundbuttonArr[13].setVisible(true);
                for(int i = 52; i<=55; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[13] = "true";
                sisVisible[76] = "true";
                segmentbuttonArr[76].setVisible(true);
            }
            else if((risVisible[13].compareTo("true") == 0) && (sisVisible[76].compareTo("true") == 0))
            {
                roundbuttonArr[13].setVisible(false);
                for(int i = 52; i<=55; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[13] = "false";
                sisVisible[76] = "false";
                segmentbuttonArr[76].setVisible(false);
            }
            else
            {
                roundbuttonArr[13].setVisible(true);
                for(int i = 52; i<=55; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[13] = "true";
                sisVisible[76] = "false";
                segmentbuttonArr[76].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[13]);
        }
        else if(ac.equals("Tooth14"))
        {
            if((risVisible[14].compareTo("true") == 0) && (sisVisible[77].compareTo("false") == 0))
            {
                roundbuttonArr[14].setVisible(false);
                for(int i = 56; i<=59; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[14] = "false";
                sisVisible[77] = "true";
                segmentbuttonArr[77].setVisible(true);
            }
            else if((risVisible[14].compareTo("false") == 0) && (sisVisible[77].compareTo("true") == 0))
            {
                roundbuttonArr[14].setVisible(true);
                for(int i = 56; i<=59; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[14] = "true";
                sisVisible[77] = "true";
                segmentbuttonArr[77].setVisible(true);
            }
            else if((risVisible[14].compareTo("true") == 0) && (sisVisible[77].compareTo("true") == 0))
            {
                roundbuttonArr[14].setVisible(false);
                for(int i = 56; i<=59; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[14] = "false";
                sisVisible[77] = "false";
                segmentbuttonArr[77].setVisible(false);
            }
            else
            {
                roundbuttonArr[14].setVisible(true);
                for(int i = 56; i<=59; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[14] = "true";
                sisVisible[77] = "false";
                segmentbuttonArr[77].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[14]);
        }
        else if(ac.equals("Tooth15"))
        {
            if(risVisible[15].compareTo("true") == 0)
            {
                roundbuttonArr[15].setVisible(false);
                for(int i = 60; i<=63; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[15] = "false";
            }
            else
            {
                roundbuttonArr[15].setVisible(true);
                for(int i = 60; i<=63; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[15] = "true";
            }
            System.out.println("risVisible: " + risVisible[15]);
        }
        // BEGIN AnchorElementInsert
        else if(ac.equals("Tooth16")) //insert anchor element
        {
            if(risVisible[32].compareTo("true") == 0)
            {
                roundbuttonArr[32].setVisible(false);
                risVisible[32] = "false";
            }
            else
            {
                roundbuttonArr[32].setVisible(true);
                risVisible[32] = "true";
            }
        }
        else if(ac.equals("Tooth17")) //insert anchor element
        {
            if(risVisible[33].compareTo("true") == 0)
            {
                roundbuttonArr[33].setVisible(false);
                risVisible[33] = "false";
            }
            else
            {
                roundbuttonArr[33].setVisible(true);
                risVisible[33] = "true";
            }
        }
        else if(ac.equals("Tooth18")) //insert anchor element
        {
            if(risVisible[34].compareTo("true") == 0)
            {
                roundbuttonArr[34].setVisible(false);
                risVisible[34] = "false";
            }
            else
            {
                roundbuttonArr[34].setVisible(true);
                risVisible[34] = "true";
            }
        }
        else if(ac.equals("Tooth19")) //insert anchor element
        {
            if(risVisible[35].compareTo("true") == 0)
            {
                roundbuttonArr[35].setVisible(false);
                risVisible[35] = "false";
            }
            else
            {
                roundbuttonArr[35].setVisible(true);
                risVisible[35] = "true";
            }
        }
        else if(ac.equals("Tooth20")) //insert anchor element
        {
            if(risVisible[36].compareTo("true") == 0)
            {
                roundbuttonArr[36].setVisible(false);
                risVisible[36] = "false";
            }
            else
            {
                roundbuttonArr[36].setVisible(true);
                risVisible[36] = "true";
            }
        }
        else if(ac.equals("Tooth21")) //insert anchor element
        {
            if(risVisible[37].compareTo("true") == 0)
            {
                roundbuttonArr[37].setVisible(false);
                risVisible[37] = "false";
            }
            else
            {
                roundbuttonArr[37].setVisible(true);
                risVisible[37] = "true";
            }
        }
        else if(ac.equals("Tooth22")) //insert anchor element
        {
            if(risVisible[38].compareTo("true") == 0)
            {
                roundbuttonArr[38].setVisible(false);
                risVisible[38] = "false";
            }
            else
            {
                roundbuttonArr[38].setVisible(true);
                risVisible[38] = "true";
            }
        }
        else if(ac.equals("Tooth23")) //insert anchor element
        {
            if(risVisible[39].compareTo("true") == 0)
            {
                roundbuttonArr[39].setVisible(false);
                risVisible[39] = "false";
            }
            else
            {
                roundbuttonArr[39].setVisible(true);
                risVisible[39] = "true";
            }
        }
        else if(ac.equals("Tooth24")) //insert anchor element
        {
            if(risVisible[40].compareTo("true") == 0)
            {
                roundbuttonArr[40].setVisible(false);
                risVisible[40] = "false";
            }
            else
            {
                roundbuttonArr[40].setVisible(true);
                risVisible[40] = "true";
            }
        }
        else if(ac.equals("Tooth25")) //insert anchor element
        {
            if(risVisible[41].compareTo("true") == 0)
            {
                roundbuttonArr[41].setVisible(false);
                risVisible[41] = "false";
            }
            else
            {
                roundbuttonArr[41].setVisible(true);
                risVisible[41] = "true";
            }
        }
        else if(ac.equals("Tooth26")) //insert anchor element
        {
            if(risVisible[42].compareTo("true") == 0)
            {
                roundbuttonArr[42].setVisible(false);
                risVisible[42] = "false";
            }
            else
            {
                roundbuttonArr[42].setVisible(true);
                risVisible[42] = "true";
            }
        }
        else if(ac.equals("Tooth27")) //insert anchor element
        {
            if(risVisible[43].compareTo("true") == 0)
            {
                roundbuttonArr[43].setVisible(false);
                risVisible[43] = "false";
            }
            else
            {
                roundbuttonArr[43].setVisible(true);
                risVisible[43] = "true";
            }
        }
        else if(ac.equals("Tooth28")) //insert anchor element
        {
            if(risVisible[44].compareTo("true") == 0)
            {
                roundbuttonArr[44].setVisible(false);
                risVisible[44] = "false";
            }
            else
            {
                roundbuttonArr[44].setVisible(true);
                risVisible[44] = "true";
            }
        }
        else if(ac.equals("Tooth29")) //insert anchor element
        {
            if(risVisible[45].compareTo("true") == 0)
            {
                roundbuttonArr[45].setVisible(false);
                risVisible[45] = "false";
            }
            else
            {
                roundbuttonArr[45].setVisible(true);
                risVisible[45] = "true";
            }
        }
        else if(ac.equals("Tooth30")) //insert anchor element
        {
            if(risVisible[46].compareTo("true") == 0)
            {
                roundbuttonArr[46].setVisible(false);
                risVisible[46] = "false";
            }
            else
            {
                roundbuttonArr[46].setVisible(true);
                risVisible[46] = "true";
            }
        }
        else if(ac.equals("Tooth31")) //insert anchor element
        {
            if(risVisible[47].compareTo("true") == 0)
            {
                roundbuttonArr[47].setVisible(false);
                risVisible[47] = "false";
            }
            else
            {
                roundbuttonArr[47].setVisible(true);
                risVisible[47] = "true";
            }
        }
        else if(ac.equals("Tooth48")) //insert anchor element
        {
            if(risVisible[48].compareTo("true") == 0)
            {
                roundbuttonArr[48].setVisible(false);
                risVisible[48] = "false";
            }
            else
            {
                roundbuttonArr[48].setVisible(true);
                risVisible[48] = "true";
            }
        }
        else if(ac.equals("Tooth49")) //insert anchor element
        {
            if(risVisible[49].compareTo("true") == 0)
            {
                roundbuttonArr[49].setVisible(false);
                risVisible[49] = "false";
            }
            else
            {
                roundbuttonArr[49].setVisible(true);
                risVisible[49] = "true";
            }
        }
        else if(ac.equals("Tooth50")) //insert anchor element
        {
            if(risVisible[50].compareTo("true") == 0)
            {
                roundbuttonArr[50].setVisible(false);
                risVisible[50] = "false";
            }
            else
            {
                roundbuttonArr[50].setVisible(true);
                risVisible[50] = "true";
            }
        }
        else if(ac.equals("Tooth51")) //insert anchor element
        {
            if(risVisible[51].compareTo("true") == 0)
            {
                roundbuttonArr[51].setVisible(false);
                risVisible[51] = "false";
            }
            else
            {
                roundbuttonArr[51].setVisible(true);
                risVisible[51] = "true";
            }
        }
        else if(ac.equals("Tooth52")) //insert anchor element
        {
            if(risVisible[52].compareTo("true") == 0)
            {
                roundbuttonArr[52].setVisible(false);
                risVisible[52] = "false";
            }
            else
            {
                roundbuttonArr[52].setVisible(true);
                risVisible[52] = "true";
            }
        }
        else if(ac.equals("Tooth53")) //insert anchor element
        {
            if(risVisible[53].compareTo("true") == 0)
            {
                roundbuttonArr[53].setVisible(false);
                risVisible[53] = "false";
            }
            else
            {
                roundbuttonArr[53].setVisible(true);
                risVisible[53] = "true";
            }
        }
        else if(ac.equals("Tooth54")) //insert anchor element
        {
            if(risVisible[54].compareTo("true") == 0)
            {
                roundbuttonArr[54].setVisible(false);
                risVisible[54] = "false";
            }
            else
            {
                roundbuttonArr[54].setVisible(true);
                risVisible[54] = "true";
            }
        }
        else if(ac.equals("Tooth55")) //insert anchor element
        {
            if(risVisible[55].compareTo("true") == 0)
            {
                roundbuttonArr[55].setVisible(false);
                risVisible[55] = "false";
            }
            else
            {
                roundbuttonArr[55].setVisible(true);
                risVisible[55] = "true";
            }
        }
        else if(ac.equals("Tooth56")) //insert anchor element
        {
            if(risVisible[56].compareTo("true") == 0)
            {
                roundbuttonArr[56].setVisible(false);
                risVisible[56] = "false";
            }
            else
            {
                roundbuttonArr[56].setVisible(true);
                risVisible[56] = "true";
            }
        }
        else if(ac.equals("Tooth57")) //insert anchor element
        {
            if(risVisible[57].compareTo("true") == 0)
            {
                roundbuttonArr[57].setVisible(false);
                risVisible[57] = "false";
            }
            else
            {
                roundbuttonArr[57].setVisible(true);
                risVisible[57] = "true";
            }
        }
        else if(ac.equals("Tooth58")) //insert anchor element
        {
            if(risVisible[58].compareTo("true") == 0)
            {
                roundbuttonArr[58].setVisible(false);
                risVisible[58] = "false";
            }
            else
            {
                roundbuttonArr[58].setVisible(true);
                risVisible[58] = "true";
            }
        }
        else if(ac.equals("Tooth59")) //insert anchor element
        {
            if(risVisible[59].compareTo("true") == 0)
            {
                roundbuttonArr[59].setVisible(false);
                risVisible[59] = "false";
            }
            else
            {
                roundbuttonArr[59].setVisible(true);
                risVisible[59] = "true";
            }
        }
        else if(ac.equals("Tooth60")) //insert anchor element
        {
            if(risVisible[60].compareTo("true") == 0)
            {
                roundbuttonArr[60].setVisible(false);
                risVisible[60] = "false";
            }
            else
            {
                roundbuttonArr[60].setVisible(true);
                risVisible[60] = "true";
            }
        }
        else if(ac.equals("Tooth61")) //insert anchor element
        {
            if(risVisible[61].compareTo("true") == 0)
            {
                roundbuttonArr[61].setVisible(false);
                risVisible[61] = "false";
            }
            else
            {
                roundbuttonArr[61].setVisible(true);
                risVisible[61] = "true";
            }
        }
        else if(ac.equals("Tooth62")) //insert anchor element
        {
            if(risVisible[62].compareTo("true") == 0)
            {
                roundbuttonArr[62].setVisible(false);
                risVisible[62] = "false";
            }
            else
            {
                roundbuttonArr[62].setVisible(true);
                risVisible[62] = "true";
            }
        }
        else if(ac.equals("Tooth63")) //insert anchor element
        {
            if(risVisible[63].compareTo("true") == 0)
            {
                roundbuttonArr[63].setVisible(false);
                risVisible[63] = "false";
            }
            else
            {
                roundbuttonArr[63].setVisible(true);
                risVisible[63] = "true";
            }
        }
        // END AnchorElementInsert
        else if(ac.equals("Tooth32"))
        {
            if(risVisible[16].compareTo("true") == 0)
            {
                roundbuttonArr[16].setVisible(false);
                for(int i = 78; i<=81; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[16] = "false";
            }
            else
            {
                roundbuttonArr[16].setVisible(true);
                for(int i = 78; i<=81; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[16] = "true";
            }
            System.out.println("risVisible: " + risVisible[16]);
        }
        else if(ac.equals("Tooth33"))
        {
            if((risVisible[17].compareTo("true") == 0) && (sisVisible[142].compareTo("false") == 0))
            {
                roundbuttonArr[17].setVisible(false);
                for(int i = 82; i<=85; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[17] = "false";
                sisVisible[142] = "true";
                segmentbuttonArr[142].setVisible(true);
            }
            else if((risVisible[17].compareTo("false") == 0) && (sisVisible[142].compareTo("true") == 0))
            {
                roundbuttonArr[17].setVisible(true);
                for(int i = 82; i<=85; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[17] = "true";
                sisVisible[142] = "true";
                segmentbuttonArr[142].setVisible(true);
            }
            else if((risVisible[17].compareTo("true") == 0) && (sisVisible[142].compareTo("true") == 0))
            {
                roundbuttonArr[17].setVisible(false);
                for(int i = 82; i<=85; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[17] = "false";
                sisVisible[142] = "false";
                segmentbuttonArr[142].setVisible(false);
            }
            else
            {
                roundbuttonArr[17].setVisible(true);
                for(int i = 82; i<=85; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[17] = "true";
                sisVisible[142] = "false";
                segmentbuttonArr[142].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[17]);
        }
        else if(ac.equals("Tooth34"))
        {
            if((risVisible[18].compareTo("true") == 0) && (sisVisible[143].compareTo("false") == 0))
            {
                roundbuttonArr[18].setVisible(false);
                for(int i = 86; i<=89; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[18] = "false";
                sisVisible[143] = "true";
                segmentbuttonArr[143].setVisible(true);
            }
            else if((risVisible[18].compareTo("false") == 0) && (sisVisible[143].compareTo("true") == 0))
            {
                roundbuttonArr[18].setVisible(true);
                for(int i = 86; i<=89; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[18] = "true";
                sisVisible[143] = "true";
                segmentbuttonArr[143].setVisible(true);
            }
            else if((risVisible[18].compareTo("true") == 0) && (sisVisible[143].compareTo("true") == 0))
            {
                roundbuttonArr[18].setVisible(false);
                for(int i = 86; i<=89; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[18] = "false";
                sisVisible[143] = "false";
                segmentbuttonArr[143].setVisible(false);
            }
            else
            {
                roundbuttonArr[18].setVisible(true);
                for(int i = 86; i<=89; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[18] = "true";
                sisVisible[143] = "false";
                segmentbuttonArr[143].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[18]);
        }
        else if(ac.equals("Tooth35"))
        {
            if((risVisible[19].compareTo("true") == 0) && (sisVisible[144].compareTo("false") == 0))
            {
                roundbuttonArr[19].setVisible(false);
                for(int i = 90; i<=93; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[19] = "false";
                sisVisible[144] = "true";
                segmentbuttonArr[144].setVisible(true);
            }
            else if((risVisible[19].compareTo("false") == 0) && (sisVisible[144].compareTo("true") == 0))
            {
                roundbuttonArr[19].setVisible(true);
                for(int i = 90; i<=93; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[19] = "true";
                sisVisible[144] = "true";
                segmentbuttonArr[144].setVisible(true);
            }
            else if((risVisible[19].compareTo("true") == 0) && (sisVisible[144].compareTo("true") == 0))
            {
                roundbuttonArr[19].setVisible(false);
                for(int i = 90; i<=93; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[19] = "false";
                sisVisible[144] = "false";
                segmentbuttonArr[144].setVisible(false);
            }
            else
            {
                roundbuttonArr[19].setVisible(true);
                for(int i = 90; i<=93; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[19] = "true";
                sisVisible[144] = "false";
                segmentbuttonArr[144].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[19]);
        }
        else if(ac.equals("Tooth36"))
        {
            if((risVisible[20].compareTo("true") == 0) && (sisVisible[145].compareTo("false") == 0))
            {
                roundbuttonArr[20].setVisible(false);
                for(int i = 94; i<=97; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[20] = "false";
                sisVisible[145] = "true";
                segmentbuttonArr[145].setVisible(true);
            }
            else if((risVisible[20].compareTo("false") == 0) && (sisVisible[145].compareTo("true") == 0))
            {
                roundbuttonArr[20].setVisible(true);
                for(int i = 94; i<=97; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[20] = "true";
                sisVisible[145] = "true";
                segmentbuttonArr[145].setVisible(true);
            }
            else if((risVisible[20].compareTo("true") == 0) && (sisVisible[145].compareTo("true") == 0))
            {
                roundbuttonArr[20].setVisible(false);
                for(int i = 94; i<=97; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[20] = "false";
                sisVisible[145] = "false";
                segmentbuttonArr[145].setVisible(false);
            }
            else
            {
                roundbuttonArr[20].setVisible(true);
                for(int i = 94; i<=97; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[20] = "true";
                sisVisible[145] = "false";
                segmentbuttonArr[145].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[20]);
        }
        else if(ac.equals("Tooth37"))
        {
            if((risVisible[21].compareTo("true") == 0) && (sisVisible[146].compareTo("false") == 0))
            {
                roundbuttonArr[21].setVisible(false);
                for(int i = 98; i<=101; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[21] = "false";
                sisVisible[146] = "true";
                segmentbuttonArr[146].setVisible(true);
            }
            else if((risVisible[21].compareTo("false") == 0) && (sisVisible[146].compareTo("true") == 0))
            {
                roundbuttonArr[21].setVisible(true);
                for(int i = 98; i<=101; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[21] = "true";
                sisVisible[146] = "true";
                segmentbuttonArr[146].setVisible(true);
            }
            else if((risVisible[21].compareTo("true") == 0) && (sisVisible[146].compareTo("true") == 0))
            {
                roundbuttonArr[21].setVisible(false);
                for(int i = 98; i<=101; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[21] = "false";
                sisVisible[146] = "false";
                segmentbuttonArr[146].setVisible(false);
            }
            else
            {
                roundbuttonArr[21].setVisible(true);
                for(int i = 98; i<=101; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[21] = "true";
                sisVisible[146] = "false";
                segmentbuttonArr[146].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[21]);
        }
        else if(ac.equals("Tooth38"))
        {
            if((risVisible[22].compareTo("true") == 0) && (sisVisible[147].compareTo("false") == 0))
            {
                roundbuttonArr[22].setVisible(false);
                for(int i = 102; i<=105; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[22] = "false";
                sisVisible[147] = "true";
                segmentbuttonArr[147].setVisible(true);
            }
            else if((risVisible[22].compareTo("false") == 0) && (sisVisible[147].compareTo("true") == 0))
            {
                roundbuttonArr[22].setVisible(true);
                for(int i = 102; i<=105; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[22] = "true";
                sisVisible[147] = "true";
                segmentbuttonArr[147].setVisible(true);
            }
            else if((risVisible[22].compareTo("true") == 0) && (sisVisible[147].compareTo("true") == 0))
            {
                roundbuttonArr[22].setVisible(false);
                for(int i = 102; i<=105; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[22] = "false";
                sisVisible[147] = "false";
                segmentbuttonArr[147].setVisible(false);
            }
            else
            {
                roundbuttonArr[22].setVisible(true);
                for(int i = 102; i<=105; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[22] = "true";
                sisVisible[147] = "false";
                segmentbuttonArr[147].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[22]);
        }
        else if(ac.equals("Tooth39"))
        {
            if((risVisible[23].compareTo("true") == 0) && (sisVisible[148].compareTo("false") == 0))
            {
                roundbuttonArr[23].setVisible(false);
                for(int i = 106; i<=109; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[23] = "false";
                sisVisible[148] = "true";
                segmentbuttonArr[148].setVisible(true);
            }
            else if((risVisible[23].compareTo("false") == 0) && (sisVisible[148].compareTo("true") == 0))
            {
                roundbuttonArr[23].setVisible(true);
                for(int i = 106; i<=109; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[23] = "true";
                sisVisible[148] = "true";
                segmentbuttonArr[148].setVisible(true);
            }
            else if((risVisible[23].compareTo("true") == 0) && (sisVisible[148].compareTo("true") == 0))
            {
                roundbuttonArr[23].setVisible(false);
                for(int i = 106; i<=109; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[23] = "false";
                sisVisible[148] = "false";
                segmentbuttonArr[148].setVisible(false);
            }
            else
            {
                roundbuttonArr[23].setVisible(true);
                for(int i = 106; i<=109; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[23] = "true";
                sisVisible[148] = "false";
                segmentbuttonArr[148].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[23]);
        }
        else if(ac.equals("Tooth40"))
        {
            if((risVisible[24].compareTo("true") == 0) && (sisVisible[149].compareTo("false") == 0))
            {
                roundbuttonArr[24].setVisible(false);
                for(int i = 110; i<=113; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[24] = "false";
                sisVisible[149] = "true";
                segmentbuttonArr[149].setVisible(true);
            }
            else if((risVisible[24].compareTo("false") == 0) && (sisVisible[149].compareTo("true") == 0))
            {
                roundbuttonArr[24].setVisible(true);
                for(int i = 110; i<=113; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[24] = "true";
                sisVisible[149] = "true";
                segmentbuttonArr[149].setVisible(true);
            }
            else if((risVisible[24].compareTo("true") == 0) && (sisVisible[149].compareTo("true") == 0))
            {
                roundbuttonArr[24].setVisible(false);
                for(int i = 110; i<=113; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[24] = "false";
                sisVisible[149] = "false";
                segmentbuttonArr[149].setVisible(false);
            }
            else
            {
                roundbuttonArr[24].setVisible(true);
                for(int i = 110; i<=113; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[24] = "true";
                sisVisible[149] = "false";
                segmentbuttonArr[149].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[24]);
        }
        else if(ac.equals("Tooth41"))
        {
            if((risVisible[25].compareTo("true") == 0) && (sisVisible[150].compareTo("false") == 0))
            {
                roundbuttonArr[25].setVisible(false);
                for(int i = 114; i<=117; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[25] = "false";
                sisVisible[150] = "true";
                segmentbuttonArr[150].setVisible(true);
            }
            else if((risVisible[25].compareTo("false") == 0) && (sisVisible[150].compareTo("true") == 0))
            {
                roundbuttonArr[25].setVisible(true);
                for(int i = 114; i<=117; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[25] = "true";
                sisVisible[150] = "true";
                segmentbuttonArr[150].setVisible(true);
            }
            else if((risVisible[25].compareTo("true") == 0) && (sisVisible[150].compareTo("true") == 0))
            {
                roundbuttonArr[25].setVisible(false);
                for(int i = 114; i<=117; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[25] = "false";
                sisVisible[150] = "false";
                segmentbuttonArr[150].setVisible(false);
            }
            else
            {
                roundbuttonArr[25].setVisible(true);
                for(int i = 114; i<=117; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[25] = "true";
                sisVisible[150] = "false";
                segmentbuttonArr[150].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[25]);
        }
        else if(ac.equals("Tooth42"))
        {
            if((risVisible[26].compareTo("true") == 0) && (sisVisible[151].compareTo("false") == 0))
            {
                roundbuttonArr[26].setVisible(false);
                for(int i = 118; i<=121; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[26] = "false";
                sisVisible[151] = "true";
                segmentbuttonArr[151].setVisible(true);
            }
            else if((risVisible[26].compareTo("false") == 0) && (sisVisible[151].compareTo("true") == 0))
            {
                roundbuttonArr[26].setVisible(true);
                for(int i = 118; i<=121; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[26] = "true";
                sisVisible[151] = "true";
                segmentbuttonArr[151].setVisible(true);
            }
            else if((risVisible[26].compareTo("true") == 0) && (sisVisible[151].compareTo("true") == 0))
            {
                roundbuttonArr[26].setVisible(false);
                for(int i = 118; i<=121; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[26] = "false";
                sisVisible[151] = "false";
                segmentbuttonArr[151].setVisible(false);
            }
            else
            {
                roundbuttonArr[26].setVisible(true);
                for(int i = 118; i<=121; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[26] = "true";
                sisVisible[151] = "false";
                segmentbuttonArr[151].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[26]);
        }
        else if(ac.equals("Tooth43"))
        {
            if((risVisible[27].compareTo("true") == 0) && (sisVisible[152].compareTo("false") == 0))
            {
                roundbuttonArr[27].setVisible(false);
                for(int i = 122; i<=125; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[27] = "false";
                sisVisible[152] = "true";
                segmentbuttonArr[152].setVisible(true);
            }
            else if((risVisible[27].compareTo("false") == 0) && (sisVisible[152].compareTo("true") == 0))
            {
                roundbuttonArr[27].setVisible(true);
                for(int i = 122; i<=125; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[27] = "true";
                sisVisible[152] = "true";
                segmentbuttonArr[152].setVisible(true);
            }
            else if((risVisible[27].compareTo("true") == 0) && (sisVisible[152].compareTo("true") == 0))
            {
                roundbuttonArr[27].setVisible(false);
                for(int i = 122; i<=125; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[27] = "false";
                sisVisible[152] = "false";
                segmentbuttonArr[152].setVisible(false);
            }
            else
            {
                roundbuttonArr[27].setVisible(true);
                for(int i = 122; i<=125; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[27] = "true";
                sisVisible[152] = "false";
                segmentbuttonArr[152].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[27]);
        }
        else if(ac.equals("Tooth44"))
        {
            if((risVisible[28].compareTo("true") == 0) && (sisVisible[153].compareTo("false") == 0))
            {
                roundbuttonArr[28].setVisible(false);
                for(int i = 126; i<=129; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[28] = "false";
                sisVisible[153] = "true";
                segmentbuttonArr[153].setVisible(true);
            }
            else if((risVisible[28].compareTo("false") == 0) && (sisVisible[153].compareTo("true") == 0))
            {
                roundbuttonArr[28].setVisible(true);
                for(int i = 126; i<=129; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[28] = "true";
                sisVisible[153] = "true";
                segmentbuttonArr[153].setVisible(true);
            }
            else if((risVisible[28].compareTo("true") == 0) && (sisVisible[153].compareTo("true") == 0))
            {
                roundbuttonArr[28].setVisible(false);
                for(int i = 126; i<=129; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[28] = "false";
                sisVisible[153] = "false";
                segmentbuttonArr[153].setVisible(false);
            }
            else
            {
                roundbuttonArr[28].setVisible(true);
                for(int i = 126; i<=129; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[28] = "true";
                sisVisible[153] = "false";
                segmentbuttonArr[153].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[28]);
        }
        else if(ac.equals("Tooth45"))
        {
            if((risVisible[29].compareTo("true") == 0) && (sisVisible[154].compareTo("false") == 0))
            {
                roundbuttonArr[29].setVisible(false);
                for(int i = 130; i<=133; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[29] = "false";
                sisVisible[154] = "true";
                segmentbuttonArr[154].setVisible(true);
            }
            else if((risVisible[29].compareTo("false") == 0) && (sisVisible[154].compareTo("true") == 0))
            {
                roundbuttonArr[29].setVisible(true);
                for(int i = 130; i<=133; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[29] = "true";
                sisVisible[154] = "true";
                segmentbuttonArr[154].setVisible(true);
            }
            else if((risVisible[29].compareTo("true") == 0) && (sisVisible[154].compareTo("true") == 0))
            {
                roundbuttonArr[29].setVisible(false);
                for(int i = 130; i<=133; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[29] = "false";
                sisVisible[154] = "false";
                segmentbuttonArr[154].setVisible(false);
            }
            else
            {
                roundbuttonArr[29].setVisible(true);
                for(int i = 130; i<=133; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[29] = "true";
                sisVisible[154] = "false";
                segmentbuttonArr[154].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[29]);
        }
        else if(ac.equals("Tooth46"))
        {
            if((risVisible[30].compareTo("true") == 0) && (sisVisible[155].compareTo("false") == 0))
            {
                roundbuttonArr[30].setVisible(false);
                for(int i = 134; i<=137; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[30] = "false";
                sisVisible[155] = "true";
                segmentbuttonArr[155].setVisible(true);
            }
            else if((risVisible[30].compareTo("false") == 0) && (sisVisible[155].compareTo("true") == 0))
            {
                roundbuttonArr[30].setVisible(true);
                for(int i = 134; i<=137; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[30] = "true";
                sisVisible[155] = "true";
                segmentbuttonArr[155].setVisible(true);
            }
            else if((risVisible[30].compareTo("true") == 0) && (sisVisible[155].compareTo("true") == 0))
            {
                roundbuttonArr[30].setVisible(false);
                for(int i = 134; i<=137; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[30] = "false";
                sisVisible[155] = "false";
                segmentbuttonArr[155].setVisible(false);
            }
            else
            {
                roundbuttonArr[30].setVisible(true);
                for(int i = 134; i<=137; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[30] = "true";
                sisVisible[155] = "false";
                segmentbuttonArr[155].setVisible(false);
            }
            System.out.println("risVisible: " + risVisible[30]);
        }
        else if(ac.equals("Tooth47"))
        {
            if(risVisible[31].compareTo("true") == 0)
            {
                roundbuttonArr[31].setVisible(false);
                for(int i = 138; i<=141; i++)
                {
                    segmentbuttonArr[i].setVisible(false);
                    sisVisible[i] = "false";
                }
                risVisible[31] = "false";
            }
            else
            {
                roundbuttonArr[31].setVisible(true);
                for(int i = 138; i<=141; i++)
                {
                    segmentbuttonArr[i].setVisible(true);
                    sisVisible[i] = "true";
                }
                risVisible[31] = "true";
            }
            System.out.println("risVisible: " + risVisible[31]);
        }
        else if (ac.equals("Seg0"))
        {

            if (rname[0].compareTo(cgray) == 0)
            {
                rname[0] = "blue";
                roundbuttonArr[0].setBackground(buttonColors[1]);
            }
            else if (rname[0].compareTo(cblue) == 0)
            {
                rname[0] = "red";
                roundbuttonArr[0].setBackground(buttonColors[2]);
            }
            else
            {
                rname[0] = "gray";
                roundbuttonArr[0].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[0]);
        }
        else if (ac.equals("Seg1"))
        {

            if (rname[1].compareTo(cgray) == 0)
            {
                rname[1] = "blue";
                roundbuttonArr[1].setBackground(buttonColors[1]);
            }
            else if (rname[1].compareTo(cblue) == 0)
            {
                rname[1] = "red";
                roundbuttonArr[1].setBackground(buttonColors[2]);
            }
            else
            {
                rname[1] = "gray";
                roundbuttonArr[1].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[1]);
        }
        else if (ac.equals("Seg2"))
        {

            if (rname[2].compareTo(cgray) == 0)
            {
                rname[2] = "blue";
                roundbuttonArr[2].setBackground(buttonColors[1]);
            }
            else if (rname[2].compareTo(cblue) == 0)
            {
                rname[2] = "red";
                roundbuttonArr[2].setBackground(buttonColors[2]);
            }
            else
            {
                rname[2] = "gray";
                roundbuttonArr[2].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[2]);
        }
        else if (ac.equals("Seg3"))
        {

            if (rname[3].compareTo(cgray) == 0)
            {
                rname[3] = "blue";
                roundbuttonArr[3].setBackground(buttonColors[1]);
            }
            else if (rname[3].compareTo(cblue) == 0)
            {
                rname[3] = "red";
                roundbuttonArr[3].setBackground(buttonColors[2]);
            }
            else
            {
                rname[3] = "gray";
                roundbuttonArr[3].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[3]);
        }
        else if (ac.equals("Seg4"))
        {

            if (rname[4].compareTo(cgray) == 0)
            {
                rname[4] = "blue";
                roundbuttonArr[4].setBackground(buttonColors[1]);
            }
            else if (rname[4].compareTo(cblue) == 0)
            {
                rname[4] = "red";
                roundbuttonArr[4].setBackground(buttonColors[2]);
            }
            else
            {
                rname[4] = "gray";
                roundbuttonArr[4].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[4]);
        }
        else if (ac.equals("Seg5"))
        {

            if (rname[5].compareTo(cgray) == 0)
            {
                rname[5] = "blue";
                roundbuttonArr[5].setBackground(buttonColors[1]);
            }
            else if (rname[5].compareTo(cblue) == 0)
            {
                rname[5] = "red";
                roundbuttonArr[5].setBackground(buttonColors[2]);
            }
            else
            {
                rname[5] = "gray";
                roundbuttonArr[5].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[5]);
        }
        else if (ac.equals("Seg6"))
        {

            if (rname[6].compareTo(cgray) == 0)
            {
                rname[6] = "blue";
                roundbuttonArr[6].setBackground(buttonColors[1]);
            }
            else if (rname[6].compareTo(cblue) == 0)
            {
                rname[6] = "red";
                roundbuttonArr[6].setBackground(buttonColors[2]);
            }
            else
            {
                rname[6] = "gray";
                roundbuttonArr[6].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[6]);
        }
        else if (ac.equals("Seg7"))
        {

            if (rname[7].compareTo(cgray) == 0)
            {
                rname[7] = "blue";
                roundbuttonArr[7].setBackground(buttonColors[1]);
            }
            else if (rname[7].compareTo(cblue) == 0)
            {
                rname[7] = "red";
                roundbuttonArr[7].setBackground(buttonColors[2]);
            }
            else
            {
                rname[7] = "gray";
                roundbuttonArr[7].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[7]);
        }
        else if (ac.equals("Seg8"))
        {

            if (rname[8].compareTo(cgray) == 0)
            {
                rname[8] = "blue";
                roundbuttonArr[8].setBackground(buttonColors[1]);
            }
            else if (rname[8].compareTo(cblue) == 0)
            {
                rname[8] = "red";
                roundbuttonArr[8].setBackground(buttonColors[2]);
            }
            else
            {
                rname[8] = "gray";
                roundbuttonArr[8].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[8]);
        }
        else if (ac.equals("Seg9"))
        {

            if (rname[9].compareTo(cgray) == 0)
            {
                rname[9] = "blue";
                roundbuttonArr[9].setBackground(buttonColors[1]);
            }
            else if (rname[9].compareTo(cblue) == 0)
            {
                rname[9] = "red";
                roundbuttonArr[9].setBackground(buttonColors[2]);
            }
            else
            {
                rname[9] = "gray";
                roundbuttonArr[9].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[9]);
        }
        else if (ac.equals("Seg10"))
        {

            if (rname[10].compareTo(cgray) == 0)
            {
                rname[10] = "blue";
                roundbuttonArr[10].setBackground(buttonColors[1]);
            }
            else if (rname[10].compareTo(cblue) == 0)
            {
                rname[10] = "red";
                roundbuttonArr[10].setBackground(buttonColors[2]);
            }
            else
            {
                rname[10] = "gray";
                roundbuttonArr[10].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[10]);
        }
        else if (ac.equals("Seg11"))
        {

            if (rname[11].compareTo(cgray) == 0)
            {
                rname[11] = "blue";
                roundbuttonArr[11].setBackground(buttonColors[1]);
            }
            else if (rname[11].compareTo(cblue) == 0)
            {
                rname[11] = "red";
                roundbuttonArr[11].setBackground(buttonColors[2]);
            }
            else
            {
                rname[11] = "gray";
                roundbuttonArr[11].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[11]);
        }
        else if (ac.equals("Seg12"))
        {

            if (rname[12].compareTo(cgray) == 0)
            {
                rname[12] = "blue";
                roundbuttonArr[12].setBackground(buttonColors[1]);
            }
            else if (rname[12].compareTo(cblue) == 0)
            {
                rname[12] = "red";
                roundbuttonArr[12].setBackground(buttonColors[2]);
            }
            else
            {
                rname[12] = "gray";
                roundbuttonArr[12].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[12]);
        }
        else if (ac.equals("Seg13"))
        {

            if (rname[13].compareTo(cgray) == 0)
            {
                rname[13] = "blue";
                roundbuttonArr[13].setBackground(buttonColors[1]);
            }
            else if (rname[13].compareTo(cblue) == 0)
            {
                rname[13] = "red";
                roundbuttonArr[13].setBackground(buttonColors[2]);
            }
            else
            {
                rname[13] = "gray";
                roundbuttonArr[13].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[13]);
        }
        else if (ac.equals("Seg14"))
        {

            if (rname[14].compareTo(cgray) == 0)
            {
                rname[14] = "blue";
                roundbuttonArr[14].setBackground(buttonColors[1]);
            }
            else if (rname[14].compareTo(cblue) == 0)
            {
                rname[14] = "red";
                roundbuttonArr[14].setBackground(buttonColors[2]);
            }
            else
            {
                rname[14] = "gray";
                roundbuttonArr[14].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[14]);
        }
        else if (ac.equals("Seg15"))
        {

            if (rname[15].compareTo(cgray) == 0)
            {
                rname[15] = "blue";
                roundbuttonArr[15].setBackground(buttonColors[1]);
            }
            else if (rname[15].compareTo(cblue) == 0)
            {
                rname[15] = "red";
                roundbuttonArr[15].setBackground(buttonColors[2]);
            }
            else
            {
                rname[15] = "gray";
                roundbuttonArr[15].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[15]);
        }
        else if (ac.equals("Seg16"))
        {

            if (rname[16].compareTo(cgray) == 0)
            {
                rname[16] = "blue";
                roundbuttonArr[16].setBackground(buttonColors[1]);
            }
            else if (rname[16].compareTo(cblue) == 0)
            {
                rname[16] = "red";
                roundbuttonArr[16].setBackground(buttonColors[2]);
            }
            else
            {
                rname[16] = "gray";
                roundbuttonArr[16].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[16]);
        }
        else if (ac.equals("Seg17"))
        {

            if (rname[17].compareTo(cgray) == 0)
            {
                rname[17] = "blue";
                roundbuttonArr[17].setBackground(buttonColors[1]);
            }
            else if (rname[17].compareTo(cblue) == 0)
            {
                rname[17] = "red";
                roundbuttonArr[17].setBackground(buttonColors[2]);
            }
            else
            {
                rname[17] = "gray";
                roundbuttonArr[17].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[17]);
        }
        else if (ac.equals("Seg18"))
        {

            if (rname[18].compareTo(cgray) == 0)
            {
                rname[18] = "blue";
                roundbuttonArr[18].setBackground(buttonColors[1]);
            }
            else if (rname[18].compareTo(cblue) == 0)
            {
                rname[18] = "red";
                roundbuttonArr[18].setBackground(buttonColors[2]);
            }
            else
            {
                rname[18] = "gray";
                roundbuttonArr[18].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[18]);
        }
        else if (ac.equals("Seg19"))
        {

            if (rname[19].compareTo(cgray) == 0)
            {
                rname[19] = "blue";
                roundbuttonArr[19].setBackground(buttonColors[1]);
            }
            else if (rname[19].compareTo(cblue) == 0)
            {
                rname[19] = "red";
                roundbuttonArr[19].setBackground(buttonColors[2]);
            }
            else
            {
                rname[19] = "gray";
                roundbuttonArr[19].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[19]);
        }
        else if (ac.equals("Seg20"))
        {

            if (rname[20].compareTo(cgray) == 0)
            {
                rname[20] = "blue";
                roundbuttonArr[20].setBackground(buttonColors[1]);
            }
            else if (rname[20].compareTo(cblue) == 0)
            {
                rname[20] = "red";
                roundbuttonArr[20].setBackground(buttonColors[2]);
            }
            else
            {
                rname[20] = "gray";
                roundbuttonArr[20].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[20]);
        }
        else if (ac.equals("Seg21"))
        {

            if (rname[21].compareTo(cgray) == 0)
            {
                rname[21] = "blue";
                roundbuttonArr[21].setBackground(buttonColors[1]);
            }
            else if (rname[21].compareTo(cblue) == 0)
            {
                rname[21] = "red";
                roundbuttonArr[21].setBackground(buttonColors[2]);
            }
            else
            {
                rname[21] = "gray";
                roundbuttonArr[21].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[21]);
        }
        else if (ac.equals("Seg22"))
        {

            if (rname[22].compareTo(cgray) == 0)
            {
                rname[22] = "blue";
                roundbuttonArr[22].setBackground(buttonColors[1]);
            }
            else if (rname[22].compareTo(cblue) == 0)
            {
                rname[22] = "red";
                roundbuttonArr[22].setBackground(buttonColors[2]);
            }
            else
            {
                rname[22] = "gray";
                roundbuttonArr[22].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[22]);
        }
        else if (ac.equals("Seg23"))
        {

            if (rname[23].compareTo(cgray) == 0)
            {
                rname[23] = "blue";
                roundbuttonArr[23].setBackground(buttonColors[1]);
            }
            else if (rname[23].compareTo(cblue) == 0)
            {
                rname[23] = "red";
                roundbuttonArr[23].setBackground(buttonColors[2]);
            }
            else
            {
                rname[23] = "gray";
                roundbuttonArr[23].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[23]);
        }
        else if (ac.equals("Seg24"))
        {

            if (rname[24].compareTo(cgray) == 0)
            {
                rname[24] = "blue";
                roundbuttonArr[24].setBackground(buttonColors[1]);
            }
            else if (rname[24].compareTo(cblue) == 0)
            {
                rname[24] = "red";
                roundbuttonArr[24].setBackground(buttonColors[2]);
            }
            else
            {
                rname[24] = "gray";
                roundbuttonArr[24].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[24]);
        }
        else if (ac.equals("Seg25"))
        {

            if (rname[25].compareTo(cgray) == 0)
            {
                rname[25] = "blue";
                roundbuttonArr[25].setBackground(buttonColors[1]);
            }
            else if (rname[25].compareTo(cblue) == 0)
            {
                rname[25] = "red";
                roundbuttonArr[25].setBackground(buttonColors[2]);
            }
            else
            {
                rname[25] = "gray";
                roundbuttonArr[25].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[25]);
        }
        else if (ac.equals("Seg26"))
        {

            if (rname[26].compareTo(cgray) == 0)
            {
                rname[26] = "blue";
                roundbuttonArr[26].setBackground(buttonColors[1]);
            }
            else if (rname[26].compareTo(cblue) == 0)
            {
                rname[26] = "red";
                roundbuttonArr[26].setBackground(buttonColors[2]);
            }
            else
            {
                rname[26] = "gray";
                roundbuttonArr[26].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[26]);
        }
        else if (ac.equals("Seg27"))
        {

            if (rname[27].compareTo(cgray) == 0)
            {
                rname[27] = "blue";
                roundbuttonArr[27].setBackground(buttonColors[1]);
            }
            else if (rname[27].compareTo(cblue) == 0)
            {
                rname[27] = "red";
                roundbuttonArr[27].setBackground(buttonColors[2]);
            }
            else
            {
                rname[27] = "gray";
                roundbuttonArr[27].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[27]);
        }
        else if (ac.equals("Seg28"))
        {

            if (rname[28].compareTo(cgray) == 0)
            {
                rname[28] = "blue";
                roundbuttonArr[28].setBackground(buttonColors[1]);
            }
            else if (rname[28].compareTo(cblue) == 0)
            {
                rname[28] = "red";
                roundbuttonArr[28].setBackground(buttonColors[2]);
            }
            else
            {
                rname[28] = "gray";
                roundbuttonArr[28].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[28]);
        }
        else if (ac.equals("Seg29"))
        {

            if (rname[29].compareTo(cgray) == 0)
            {
                rname[29] = "blue";
                roundbuttonArr[29].setBackground(buttonColors[1]);
            }
            else if (rname[29].compareTo(cblue) == 0)
            {
                rname[29] = "red";
                roundbuttonArr[29].setBackground(buttonColors[2]);
            }
            else
            {
                rname[29] = "gray";
                roundbuttonArr[29].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[29]);
        }
        else if (ac.equals("Seg30"))
        {

            if (rname[30].compareTo(cgray) == 0)
            {
                rname[30] = "blue";
                roundbuttonArr[30].setBackground(buttonColors[1]);
            }
            else if (rname[30].compareTo(cblue) == 0)
            {
                rname[30] = "red";
                roundbuttonArr[30].setBackground(buttonColors[2]);
            }
            else
            {
                rname[30] = "gray";
                roundbuttonArr[30].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[30]);
        }
        else if (ac.equals("Seg31"))
        {

            if (rname[31].compareTo(cgray) == 0)
            {
                rname[31] = "blue";
                roundbuttonArr[31].setBackground(buttonColors[1]);
            }
            else if (rname[31].compareTo(cblue) == 0)
            {
                rname[31] = "red";
                roundbuttonArr[31].setBackground(buttonColors[2]);
            }
            else
            {
                rname[31] = "gray";
                roundbuttonArr[31].setBackground(buttonColors[0]);
            }
            System.out.println("rname: " + rname[31]);
        }
        //BEGIN AnchorButtons
        else if (ac.equals("Seg32"))
        {
            if (rname[32].compareTo(cblue) == 0)
            {
                rname[32] = "red";
                roundbuttonArr[32].setBackground(buttonColors[2]);
            }
            else
            {
                rname[32] = "blue";
                roundbuttonArr[32].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[32]);
        }
        else if (ac.equals("Seg33"))
        {
            if (rname[33].compareTo(cblue) == 0)
            {
                rname[33] = "red";
                roundbuttonArr[33].setBackground(buttonColors[2]);
            }
            else
            {
                rname[33] = "blue";
                roundbuttonArr[33].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[33]);
        }
        else if (ac.equals("Seg34"))
        {
            if (rname[34].compareTo(cblue) == 0)
            {
                rname[34] = "red";
                roundbuttonArr[34].setBackground(buttonColors[2]);
            }
            else
            {
                rname[34] = "blue";
                roundbuttonArr[34].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[34]);
        }
        else if (ac.equals("Seg35"))
        {
            if (rname[35].compareTo(cblue) == 0)
            {
                rname[35] = "red";
                roundbuttonArr[35].setBackground(buttonColors[2]);
            }
            else
            {
                rname[35] = "blue";
                roundbuttonArr[35].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[35]);
        }
        else if (ac.equals("Seg36"))
        {
            if (rname[36].compareTo(cblue) == 0)
            {
                rname[36] = "red";
                roundbuttonArr[36].setBackground(buttonColors[2]);
            }
            else
            {
                rname[36] = "blue";
                roundbuttonArr[36].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[36]);
        }
        else if (ac.equals("Seg37"))
        {
            if (rname[37].compareTo(cblue) == 0)
            {
                rname[37] = "red";
                roundbuttonArr[37].setBackground(buttonColors[2]);
            }
            else
            {
                rname[37] = "blue";
                roundbuttonArr[37].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[37]);
        }
        else if (ac.equals("Seg38"))
        {
            if (rname[38].compareTo(cblue) == 0)
            {
                rname[38] = "red";
                roundbuttonArr[38].setBackground(buttonColors[2]);
            }
            else
            {
                rname[38] = "blue";
                roundbuttonArr[38].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[38]);
        }
        else if (ac.equals("Seg39"))
        {
            if (rname[39].compareTo(cblue) == 0)
            {
                rname[39] = "red";
                roundbuttonArr[39].setBackground(buttonColors[2]);
            }
            else
            {
                rname[39] = "blue";
                roundbuttonArr[39].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[39]);
        }
        else if (ac.equals("Seg40"))
        {
            if (rname[40].compareTo(cblue) == 0)
            {
                rname[40] = "red";
                roundbuttonArr[40].setBackground(buttonColors[2]);
            }
            else
            {
                rname[40] = "blue";
                roundbuttonArr[40].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[40]);
        }
        else if (ac.equals("Seg41"))
        {
            if (rname[41].compareTo(cblue) == 0)
            {
                rname[41] = "red";
                roundbuttonArr[41].setBackground(buttonColors[2]);
            }
            else
            {
                rname[41] = "blue";
                roundbuttonArr[41].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[41]);
        }
        else if (ac.equals("Seg42"))
        {
            if (rname[42].compareTo(cblue) == 0)
            {
                rname[42] = "red";
                roundbuttonArr[42].setBackground(buttonColors[2]);
            }
            else
            {
                rname[42] = "blue";
                roundbuttonArr[42].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[42]);
        }
        else if (ac.equals("Seg43"))
        {
            if (rname[43].compareTo(cblue) == 0)
            {
                rname[43] = "red";
                roundbuttonArr[43].setBackground(buttonColors[2]);
            }
            else
            {
                rname[43] = "blue";
                roundbuttonArr[43].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[43]);
        }
        else if (ac.equals("Seg44"))
        {
            if (rname[44].compareTo(cblue) == 0)
            {
                rname[44] = "red";
                roundbuttonArr[44].setBackground(buttonColors[2]);
            }
            else
            {
                rname[44] = "blue";
                roundbuttonArr[44].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[44]);
        }
        else if (ac.equals("Seg45"))
        {
            if (rname[45].compareTo(cblue) == 0)
            {
                rname[45] = "red";
                roundbuttonArr[45].setBackground(buttonColors[2]);
            }
            else
            {
                rname[45] = "blue";
                roundbuttonArr[45].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[45]);
        }
        else if (ac.equals("Seg46"))
        {
            if (rname[46].compareTo(cblue) == 0)
            {
                rname[46] = "red";
                roundbuttonArr[46].setBackground(buttonColors[2]);
            }
            else
            {
                rname[46] = "blue";
                roundbuttonArr[46].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[46]);
        }
        else if (ac.equals("Seg47"))
        {
            if (rname[47].compareTo(cblue) == 0)
            {
                rname[47] = "red";
                roundbuttonArr[47].setBackground(buttonColors[2]);
            }
            else
            {
                rname[47] = "blue";
                roundbuttonArr[47].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[47]);
        }
        else if (ac.equals("Seg48"))
        {
            if (rname[48].compareTo(cblue) == 0)
            {
                rname[48] = "red";
                roundbuttonArr[48].setBackground(buttonColors[2]);
            }
            else
            {
                rname[48] = "blue";
                roundbuttonArr[48].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[48]);
        }
        else if (ac.equals("Seg49"))
        {
            if (rname[49].compareTo(cblue) == 0)
            {
                rname[49] = "red";
                roundbuttonArr[49].setBackground(buttonColors[2]);
            }
            else
            {
                rname[49] = "blue";
                roundbuttonArr[49].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[49]);
        }
        else if (ac.equals("Seg50"))
        {
            if (rname[50].compareTo(cblue) == 0)
            {
                rname[50] = "red";
                roundbuttonArr[50].setBackground(buttonColors[2]);
            }
            else
            {
                rname[50] = "blue";
                roundbuttonArr[50].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[50]);
        }
        else if (ac.equals("Seg51"))
        {
            if (rname[51].compareTo(cblue) == 0)
            {
                rname[51] = "red";
                roundbuttonArr[51].setBackground(buttonColors[2]);
            }
            else
            {
                rname[51] = "blue";
                roundbuttonArr[51].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[51]);
        }
        else if (ac.equals("Seg52"))
        {
            if (rname[52].compareTo(cblue) == 0)
            {
                rname[52] = "red";
                roundbuttonArr[52].setBackground(buttonColors[2]);
            }
            else
            {
                rname[52] = "blue";
                roundbuttonArr[52].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[52]);
        }
        else if (ac.equals("Seg53"))
        {
            if (rname[53].compareTo(cblue) == 0)
            {
                rname[53] = "red";
                roundbuttonArr[53].setBackground(buttonColors[2]);
            }
            else
            {
                rname[53] = "blue";
                roundbuttonArr[53].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[53]);
        }
        else if (ac.equals("Seg54"))
        {
            if (rname[54].compareTo(cblue) == 0)
            {
                rname[54] = "red";
                roundbuttonArr[54].setBackground(buttonColors[2]);
            }
            else
            {
                rname[54] = "blue";
                roundbuttonArr[54].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[54]);
        }
        else if (ac.equals("Seg55"))
        {
            if (rname[55].compareTo(cblue) == 0)
            {
                rname[55] = "red";
                roundbuttonArr[55].setBackground(buttonColors[2]);
            }
            else
            {
                rname[55] = "blue";
                roundbuttonArr[55].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[55]);
        }
        else if (ac.equals("Seg56"))
        {
            if (rname[56].compareTo(cblue) == 0)
            {
                rname[56] = "red";
                roundbuttonArr[56].setBackground(buttonColors[2]);
            }
            else
            {
                rname[56] = "blue";
                roundbuttonArr[56].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[56]);
        }
        else if (ac.equals("Seg57"))
        {
            if (rname[57].compareTo(cblue) == 0)
            {
                rname[57] = "red";
                roundbuttonArr[57].setBackground(buttonColors[2]);
            }
            else
            {
                rname[57] = "blue";
                roundbuttonArr[57].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[57]);
        }
        else if (ac.equals("Seg58"))
        {
            if (rname[58].compareTo(cblue) == 0)
            {
                rname[58] = "red";
                roundbuttonArr[58].setBackground(buttonColors[2]);
            }
            else
            {
                rname[58] = "blue";
                roundbuttonArr[58].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[58]);
        }
        else if (ac.equals("Seg59"))
        {
            if (rname[59].compareTo(cblue) == 0)
            {
                rname[59] = "red";
                roundbuttonArr[59].setBackground(buttonColors[2]);
            }
            else
            {
                rname[59] = "blue";
                roundbuttonArr[59].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[59]);
        }
        else if (ac.equals("Seg60"))
        {
            if (rname[60].compareTo(cblue) == 0)
            {
                rname[60] = "red";
                roundbuttonArr[60].setBackground(buttonColors[2]);
            }
            else
            {
                rname[60] = "blue";
                roundbuttonArr[60].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[60]);
        }
        else if (ac.equals("Seg61"))
        {
            if (rname[61].compareTo(cblue) == 0)
            {
                rname[61] = "red";
                roundbuttonArr[61].setBackground(buttonColors[2]);
            }
            else
            {
                rname[61] = "blue";
                roundbuttonArr[61].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[61]);
        }
        else if (ac.equals("Seg62"))
        {
            if (rname[62].compareTo(cblue) == 0)
            {
                rname[62] = "red";
                roundbuttonArr[62].setBackground(buttonColors[2]);
            }
            else
            {
                rname[62] = "blue";
                roundbuttonArr[62].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[62]);
        }
        else if (ac.equals("Seg63"))
        {
            if (rname[63].compareTo(cblue) == 0)
            {
                rname[63] = "red";
                roundbuttonArr[63].setBackground(buttonColors[2]);
            }
            else
            {
                rname[63] = "blue";
                roundbuttonArr[63].setBackground(buttonColors[1]);
            }
            System.out.println("rname: " + rname[63]);
        }
        //END AnchorButtons
        else if (ac.equals("polySeg0"))
        {
            if (sname[0].compareTo(cgray) == 0)
            {
                sname[0] = "blue";
                segmentbuttonArr[0].setBackground(buttonColors[1]);
            }
            else if (sname[0].compareTo(cblue) == 0)
            {
                sname[0] = "red";
                segmentbuttonArr[0].setBackground(buttonColors[2]);
            }
            else
            {
                sname[0] = "gray";
                segmentbuttonArr[0].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[0]);
        }
        else if (ac.equals("polySeg1"))
        {
            if (sname[1].compareTo(cgray) == 0)
            {
                sname[1] = "blue";
                segmentbuttonArr[1].setBackground(buttonColors[1]);
            }
            else if (sname[1].compareTo(cblue) == 0)
            {
                sname[1] = "red";
                segmentbuttonArr[1].setBackground(buttonColors[2]);
            }
            else
            {
                sname[1] = "gray";
                segmentbuttonArr[1].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[1]);
        }
        else if (ac.equals("polySeg2"))
        {
            if (sname[2].compareTo(cgray) == 0)
            {
                sname[2] = "blue";
                segmentbuttonArr[2].setBackground(buttonColors[1]);
            }
            else if (sname[2].compareTo(cblue) == 0)
            {
                sname[2] = "red";
                segmentbuttonArr[2].setBackground(buttonColors[2]);
            }
            else
            {
                sname[2] = "gray";
                segmentbuttonArr[2].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[2]);
        }
        else if (ac.equals("polySeg3"))
        {
            if (sname[3].compareTo(cgray) == 0)
            {
                sname[3] = "blue";
                segmentbuttonArr[3].setBackground(buttonColors[1]);
            }
            else if (sname[3].compareTo(cblue) == 0)
            {
                sname[3] = "red";
                segmentbuttonArr[3].setBackground(buttonColors[2]);
            }
            else
            {
                sname[3] = "gray";
                segmentbuttonArr[3].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[3]);
        }
        else if (ac.equals("polySeg4"))
        {
            if (sname[4].compareTo(cgray) == 0)
            {
                sname[4] = "blue";
                segmentbuttonArr[4].setBackground(buttonColors[1]);
            }
            else if (sname[4].compareTo(cblue) == 0)
            {
                sname[4] = "red";
                segmentbuttonArr[4].setBackground(buttonColors[2]);
            }
            else
            {
                sname[4] = "gray";
                segmentbuttonArr[4].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[4]);
        }
        else if (ac.equals("polySeg5"))
        {
            if (sname[5].compareTo(cgray) == 0)
            {
                sname[5] = "blue";
                segmentbuttonArr[5].setBackground(buttonColors[1]);
            }
            else if (sname[5].compareTo(cblue) == 0)
            {
                sname[5] = "red";
                segmentbuttonArr[5].setBackground(buttonColors[2]);
            }
            else
            {
                sname[5] = "gray";
                segmentbuttonArr[5].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[5]);
        }
        else if (ac.equals("polySeg6"))
        {
            if (sname[6].compareTo(cgray) == 0)
            {
                sname[6] = "blue";
                segmentbuttonArr[6].setBackground(buttonColors[1]);
            }
            else if (sname[6].compareTo(cblue) == 0)
            {
                sname[6] = "red";
                segmentbuttonArr[6].setBackground(buttonColors[2]);
            }
            else
            {
                sname[6] = "gray";
                segmentbuttonArr[6].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[6]);
        }
        else if (ac.equals("polySeg7"))
        {
            if (sname[7].compareTo(cgray) == 0)
            {
                sname[7] = "blue";
                segmentbuttonArr[7].setBackground(buttonColors[1]);
            }
            else if (sname[7].compareTo(cblue) == 0)
            {
                sname[7] = "red";
                segmentbuttonArr[7].setBackground(buttonColors[2]);
            }
            else
            {
                sname[7] = "gray";
                segmentbuttonArr[7].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[7]);
        }
        else if (ac.equals("polySeg8"))
        {
            if (sname[8].compareTo(cgray) == 0)
            {
                sname[8] = "blue";
                segmentbuttonArr[8].setBackground(buttonColors[1]);
            }
            else if (sname[8].compareTo(cblue) == 0)
            {
                sname[8] = "red";
                segmentbuttonArr[8].setBackground(buttonColors[2]);
            }
            else
            {
                sname[8] = "gray";
                segmentbuttonArr[8].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[8]);
        }
        else if (ac.equals("polySeg9"))
        {
            if (sname[9].compareTo(cgray) == 0)
            {
                sname[9] = "blue";
                segmentbuttonArr[9].setBackground(buttonColors[1]);
            }
            else if (sname[9].compareTo(cblue) == 0)
            {
                sname[9] = "red";
                segmentbuttonArr[9].setBackground(buttonColors[2]);
            }
            else
            {
                sname[9] = "gray";
                segmentbuttonArr[9].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[9]);
        }
        else if (ac.equals("polySeg10"))
        {
            if (sname[10].compareTo(cgray) == 0)
            {
                sname[10] = "blue";
                segmentbuttonArr[10].setBackground(buttonColors[1]);
            }
            else if (sname[10].compareTo(cblue) == 0)
            {
                sname[10] = "red";
                segmentbuttonArr[10].setBackground(buttonColors[2]);
            }
            else
            {
                sname[10] = "gray";
                segmentbuttonArr[10].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[10]);
        }
        else if (ac.equals("polySeg11"))
        {
            if (sname[11].compareTo(cgray) == 0)
            {
                sname[11] = "blue";
                segmentbuttonArr[11].setBackground(buttonColors[1]);
            }
            else if (sname[11].compareTo(cblue) == 0)
            {
                sname[11] = "red";
                segmentbuttonArr[11].setBackground(buttonColors[2]);
            }
            else
            {
                sname[11] = "gray";
                segmentbuttonArr[11].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[11]);
        }
        else if (ac.equals("polySeg12"))
        {
            if (sname[12].compareTo(cgray) == 0)
            {
                sname[12] = "blue";
                segmentbuttonArr[12].setBackground(buttonColors[1]);
            }
            else if (sname[12].compareTo(cblue) == 0)
            {
                sname[12] = "red";
                segmentbuttonArr[12].setBackground(buttonColors[2]);
            }
            else
            {
                sname[12] = "gray";
                segmentbuttonArr[12].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[12]);
        }
        else if (ac.equals("polySeg13"))
        {
            if (sname[13].compareTo(cgray) == 0)
            {
                sname[13] = "blue";
                segmentbuttonArr[13].setBackground(buttonColors[1]);
            }
            else if (sname[13].compareTo(cblue) == 0)
            {
                sname[13] = "red";
                segmentbuttonArr[13].setBackground(buttonColors[2]);
            }
            else
            {
                sname[13] = "gray";
                segmentbuttonArr[13].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[13]);
        }
        else if (ac.equals("polySeg14"))
        {
            if (sname[14].compareTo(cgray) == 0)
            {
                sname[14] = "blue";
                segmentbuttonArr[14].setBackground(buttonColors[1]);
            }
            else if (sname[14].compareTo(cblue) == 0)
            {
                sname[14] = "red";
                segmentbuttonArr[14].setBackground(buttonColors[2]);
            }
            else
            {
                sname[14] = "gray";
                segmentbuttonArr[14].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[14]);
        }
        else if (ac.equals("polySeg15"))
        {
            if (sname[15].compareTo(cgray) == 0)
            {
                sname[15] = "blue";
                segmentbuttonArr[15].setBackground(buttonColors[1]);
            }
            else if (sname[15].compareTo(cblue) == 0)
            {
                sname[15] = "red";
                segmentbuttonArr[15].setBackground(buttonColors[2]);
            }
            else
            {
                sname[15] = "gray";
                segmentbuttonArr[15].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[15]);
        }
        else if (ac.equals("polySeg16"))
        {
            if (sname[16].compareTo(cgray) == 0)
            {
                sname[16] = "blue";
                segmentbuttonArr[16].setBackground(buttonColors[1]);
            }
            else if (sname[16].compareTo(cblue) == 0)
            {
                sname[16] = "red";
                segmentbuttonArr[16].setBackground(buttonColors[2]);
            }
            else
            {
                sname[16] = "gray";
                segmentbuttonArr[16].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[16]);
        }
        else if (ac.equals("polySeg17"))
        {
            if (sname[17].compareTo(cgray) == 0)
            {
                sname[17] = "blue";
                segmentbuttonArr[17].setBackground(buttonColors[1]);
            }
            else if (sname[17].compareTo(cblue) == 0)
            {
                sname[17] = "red";
                segmentbuttonArr[17].setBackground(buttonColors[2]);
            }
            else
            {
                sname[17] = "gray";
                segmentbuttonArr[17].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[17]);
        }
        else if (ac.equals("polySeg18"))
        {
            if (sname[18].compareTo(cgray) == 0)
            {
                sname[18] = "blue";
                segmentbuttonArr[18].setBackground(buttonColors[1]);
            }
            else if (sname[18].compareTo(cblue) == 0)
            {
                sname[18] = "red";
                segmentbuttonArr[18].setBackground(buttonColors[2]);
            }
            else
            {
                sname[18] = "gray";
                segmentbuttonArr[18].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[18]);
        }
        else if (ac.equals("polySeg19"))
        {
            if (sname[19].compareTo(cgray) == 0)
            {
                sname[19] = "blue";
                segmentbuttonArr[19].setBackground(buttonColors[1]);
            }
            else if (sname[19].compareTo(cblue) == 0)
            {
                sname[19] = "red";
                segmentbuttonArr[19].setBackground(buttonColors[2]);
            }
            else
            {
                sname[19] = "gray";
                segmentbuttonArr[19].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[19]);
        }
        else if (ac.equals("polySeg20"))
        {
            if (sname[20].compareTo(cgray) == 0)
            {
                sname[20] = "blue";
                segmentbuttonArr[20].setBackground(buttonColors[1]);
            }
            else if (sname[20].compareTo(cblue) == 0)
            {
                sname[20] = "red";
                segmentbuttonArr[20].setBackground(buttonColors[2]);
            }
            else
            {
                sname[20] = "gray";
                segmentbuttonArr[20].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[20]);
        }
        else if (ac.equals("polySeg21"))
        {
            if (sname[21].compareTo(cgray) == 0)
            {
                sname[21] = "blue";
                segmentbuttonArr[21].setBackground(buttonColors[1]);
            }
            else if (sname[21].compareTo(cblue) == 0)
            {
                sname[21] = "red";
                segmentbuttonArr[21].setBackground(buttonColors[2]);
            }
            else
            {
                sname[21] = "gray";
                segmentbuttonArr[21].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[21]);
        }
        else if (ac.equals("polySeg22"))
        {
            if (sname[22].compareTo(cgray) == 0)
            {
                sname[22] = "blue";
                segmentbuttonArr[22].setBackground(buttonColors[1]);
            }
            else if (sname[22].compareTo(cblue) == 0)
            {
                sname[22] = "red";
                segmentbuttonArr[22].setBackground(buttonColors[2]);
            }
            else
            {
                sname[22] = "gray";
                segmentbuttonArr[22].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[22]);
        }
        else if (ac.equals("polySeg23"))
        {
            if (sname[23].compareTo(cgray) == 0)
            {
                sname[23] = "blue";
                segmentbuttonArr[23].setBackground(buttonColors[1]);
            }
            else if (sname[23].compareTo(cblue) == 0)
            {
                sname[23] = "red";
                segmentbuttonArr[23].setBackground(buttonColors[2]);
            }
            else
            {
                sname[23] = "gray";
                segmentbuttonArr[23].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[23]);
        }
        else if (ac.equals("polySeg24"))
        {
            if (sname[24].compareTo(cgray) == 0)
            {
                sname[24] = "blue";
                segmentbuttonArr[24].setBackground(buttonColors[1]);
            }
            else if (sname[24].compareTo(cblue) == 0)
            {
                sname[24] = "red";
                segmentbuttonArr[24].setBackground(buttonColors[2]);
            }
            else
            {
                sname[24] = "gray";
                segmentbuttonArr[24].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[24]);
        }
        else if (ac.equals("polySeg25"))
        {
            if (sname[25].compareTo(cgray) == 0)
            {
                sname[25] = "blue";
                segmentbuttonArr[25].setBackground(buttonColors[1]);
            }
            else if (sname[25].compareTo(cblue) == 0)
            {
                sname[25] = "red";
                segmentbuttonArr[25].setBackground(buttonColors[2]);
            }
            else
            {
                sname[25] = "gray";
                segmentbuttonArr[25].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[25]);
        }
        else if (ac.equals("polySeg26"))
        {
            if (sname[26].compareTo(cgray) == 0)
            {
                sname[26] = "blue";
                segmentbuttonArr[26].setBackground(buttonColors[1]);
            }
            else if (sname[26].compareTo(cblue) == 0)
            {
                sname[26] = "red";
                segmentbuttonArr[26].setBackground(buttonColors[2]);
            }
            else
            {
                sname[26] = "gray";
                segmentbuttonArr[26].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[26]);
        }
        else if (ac.equals("polySeg27"))
        {
            if (sname[27].compareTo(cgray) == 0)
            {
                sname[27] = "blue";
                segmentbuttonArr[27].setBackground(buttonColors[1]);
            }
            else if (sname[27].compareTo(cblue) == 0)
            {
                sname[27] = "red";
                segmentbuttonArr[27].setBackground(buttonColors[2]);
            }
            else
            {
                sname[27] = "gray";
                segmentbuttonArr[27].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[27]);
        }
        else if (ac.equals("polySeg28"))
        {
            if (sname[28].compareTo(cgray) == 0)
            {
                sname[28] = "blue";
                segmentbuttonArr[28].setBackground(buttonColors[1]);
            }
            else if (sname[28].compareTo(cblue) == 0)
            {
                sname[28] = "red";
                segmentbuttonArr[28].setBackground(buttonColors[2]);
            }
            else
            {
                sname[28] = "gray";
                segmentbuttonArr[28].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[28]);
        }
        else if (ac.equals("polySeg29"))
        {
            if (sname[29].compareTo(cgray) == 0)
            {
                sname[29] = "blue";
                segmentbuttonArr[29].setBackground(buttonColors[1]);
            }
            else if (sname[29].compareTo(cblue) == 0)
            {
                sname[29] = "red";
                segmentbuttonArr[29].setBackground(buttonColors[2]);
            }
            else
            {
                sname[29] = "gray";
                segmentbuttonArr[29].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[29]);
        }
        else if (ac.equals("polySeg30"))
        {
            if (sname[30].compareTo(cgray) == 0)
            {
                sname[30] = "blue";
                segmentbuttonArr[30].setBackground(buttonColors[1]);
            }
            else if (sname[30].compareTo(cblue) == 0)
            {
                sname[30] = "red";
                segmentbuttonArr[30].setBackground(buttonColors[2]);
            }
            else
            {
                sname[30] = "gray";
                segmentbuttonArr[30].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[30]);
        }
        else if (ac.equals("polySeg31"))
        {
            if (sname[31].compareTo(cgray) == 0)
            {
                sname[31] = "blue";
                segmentbuttonArr[31].setBackground(buttonColors[1]);
            }
            else if (sname[31].compareTo(cblue) == 0)
            {
                sname[31] = "red";
                segmentbuttonArr[31].setBackground(buttonColors[2]);
            }
            else
            {
                sname[31] = "gray";
                segmentbuttonArr[31].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[31]);
        }
        else if (ac.equals("polySeg32"))
        {
            if (sname[32].compareTo(cgray) == 0)
            {
                sname[32] = "blue";
                segmentbuttonArr[32].setBackground(buttonColors[1]);
            }
            else if (sname[32].compareTo(cblue) == 0)
            {
                sname[32] = "red";
                segmentbuttonArr[32].setBackground(buttonColors[2]);
            }
            else
            {
                sname[32] = "gray";
                segmentbuttonArr[32].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[32]);
        }
        else if (ac.equals("polySeg33"))
        {
            if (sname[33].compareTo(cgray) == 0)
            {
                sname[33] = "blue";
                segmentbuttonArr[33].setBackground(buttonColors[1]);
            }
            else if (sname[33].compareTo(cblue) == 0)
            {
                sname[33] = "red";
                segmentbuttonArr[33].setBackground(buttonColors[2]);
            }
            else
            {
                sname[33] = "gray";
                segmentbuttonArr[33].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[33]);
        }
        else if (ac.equals("polySeg34"))
        {
            if (sname[34].compareTo(cgray) == 0)
            {
                sname[34] = "blue";
                segmentbuttonArr[34].setBackground(buttonColors[1]);
            }
            else if (sname[34].compareTo(cblue) == 0)
            {
                sname[34] = "red";
                segmentbuttonArr[34].setBackground(buttonColors[2]);
            }
            else
            {
                sname[34] = "gray";
                segmentbuttonArr[34].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[34]);
        }
        else if (ac.equals("polySeg35"))
        {
            if (sname[35].compareTo(cgray) == 0)
            {
                sname[35] = "blue";
                segmentbuttonArr[35].setBackground(buttonColors[1]);
            }
            else if (sname[35].compareTo(cblue) == 0)
            {
                sname[35] = "red";
                segmentbuttonArr[35].setBackground(buttonColors[2]);
            }
            else
            {
                sname[35] = "gray";
                segmentbuttonArr[35].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[35]);
        }
        else if (ac.equals("polySeg36"))
        {
            if (sname[36].compareTo(cgray) == 0)
            {
                sname[36] = "blue";
                segmentbuttonArr[36].setBackground(buttonColors[1]);
            }
            else if (sname[36].compareTo(cblue) == 0)
            {
                sname[36] = "red";
                segmentbuttonArr[36].setBackground(buttonColors[2]);
            }
            else
            {
                sname[36] = "gray";
                segmentbuttonArr[36].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[36]);
        }
        else if (ac.equals("polySeg37"))
        {
            if (sname[37].compareTo(cgray) == 0)
            {
                sname[37] = "blue";
                segmentbuttonArr[37].setBackground(buttonColors[1]);
            }
            else if (sname[37].compareTo(cblue) == 0)
            {
                sname[37] = "red";
                segmentbuttonArr[37].setBackground(buttonColors[2]);
            }
            else
            {
                sname[37] = "gray";
                segmentbuttonArr[37].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[37]);
        }
        else if (ac.equals("polySeg38"))
        {
            if (sname[38].compareTo(cgray) == 0)
            {
                sname[38] = "blue";
                segmentbuttonArr[38].setBackground(buttonColors[1]);
            }
            else if (sname[38].compareTo(cblue) == 0)
            {
                sname[38] = "red";
                segmentbuttonArr[38].setBackground(buttonColors[2]);
            }
            else
            {
                sname[38] = "gray";
                segmentbuttonArr[38].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[38]);
        }
        else if (ac.equals("polySeg39"))
        {
            if (sname[39].compareTo(cgray) == 0)
            {
                sname[39] = "blue";
                segmentbuttonArr[39].setBackground(buttonColors[1]);
            }
            else if (sname[39].compareTo(cblue) == 0)
            {
                sname[39] = "red";
                segmentbuttonArr[39].setBackground(buttonColors[2]);
            }
            else
            {
                sname[39] = "gray";
                segmentbuttonArr[39].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[39]);
        }
        else if (ac.equals("polySeg40"))
        {
            if (sname[40].compareTo(cgray) == 0)
            {
                sname[40] = "blue";
                segmentbuttonArr[40].setBackground(buttonColors[1]);
            }
            else if (sname[40].compareTo(cblue) == 0)
            {
                sname[40] = "red";
                segmentbuttonArr[40].setBackground(buttonColors[2]);
            }
            else
            {
                sname[40] = "gray";
                segmentbuttonArr[40].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[40]);
        }
        else if (ac.equals("polySeg41"))
        {
            if (sname[41].compareTo(cgray) == 0)
            {
                sname[41] = "blue";
                segmentbuttonArr[41].setBackground(buttonColors[1]);
            }
            else if (sname[41].compareTo(cblue) == 0)
            {
                sname[41] = "red";
                segmentbuttonArr[41].setBackground(buttonColors[2]);
            }
            else
            {
                sname[41] = "gray";
                segmentbuttonArr[41].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[41]);
        }
        else if (ac.equals("polySeg42"))
        {
            if (sname[42].compareTo(cgray) == 0)
            {
                sname[42] = "blue";
                segmentbuttonArr[42].setBackground(buttonColors[1]);
            }
            else if (sname[42].compareTo(cblue) == 0)
            {
                sname[42] = "red";
                segmentbuttonArr[42].setBackground(buttonColors[2]);
            }
            else
            {
                sname[42] = "gray";
                segmentbuttonArr[42].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[42]);
        }
        else if (ac.equals("polySeg43"))
        {
            if (sname[43].compareTo(cgray) == 0)
            {
                sname[43] = "blue";
                segmentbuttonArr[43].setBackground(buttonColors[1]);
            }
            else if (sname[43].compareTo(cblue) == 0)
            {
                sname[43] = "red";
                segmentbuttonArr[43].setBackground(buttonColors[2]);
            }
            else
            {
                sname[43] = "gray";
                segmentbuttonArr[43].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[43]);
        }
        else if (ac.equals("polySeg44"))
        {
            if (sname[44].compareTo(cgray) == 0)
            {
                sname[44] = "blue";
                segmentbuttonArr[44].setBackground(buttonColors[1]);
            }
            else if (sname[44].compareTo(cblue) == 0)
            {
                sname[44] = "red";
                segmentbuttonArr[44].setBackground(buttonColors[2]);
            }
            else
            {
                sname[44] = "gray";
                segmentbuttonArr[44].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[44]);
        }
        else if (ac.equals("polySeg45"))
        {
            if (sname[45].compareTo(cgray) == 0)
            {
                sname[45] = "blue";
                segmentbuttonArr[45].setBackground(buttonColors[1]);
            }
            else if (sname[45].compareTo(cblue) == 0)
            {
                sname[45] = "red";
                segmentbuttonArr[45].setBackground(buttonColors[2]);
            }
            else
            {
                sname[45] = "gray";
                segmentbuttonArr[45].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[45]);
        }
        else if (ac.equals("polySeg46"))
        {
            if (sname[46].compareTo(cgray) == 0)
            {
                sname[46] = "blue";
                segmentbuttonArr[46].setBackground(buttonColors[1]);
            }
            else if (sname[46].compareTo(cblue) == 0)
            {
                sname[46] = "red";
                segmentbuttonArr[46].setBackground(buttonColors[2]);
            }
            else
            {
                sname[46] = "gray";
                segmentbuttonArr[46].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[46]);
        }
        else if (ac.equals("polySeg47"))
        {
            if (sname[47].compareTo(cgray) == 0)
            {
                sname[47] = "blue";
                segmentbuttonArr[47].setBackground(buttonColors[1]);
            }
            else if (sname[47].compareTo(cblue) == 0)
            {
                sname[47] = "red";
                segmentbuttonArr[47].setBackground(buttonColors[2]);
            }
            else
            {
                sname[47] = "gray";
                segmentbuttonArr[47].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[47]);
        }
        else if (ac.equals("polySeg48"))
        {
            if (sname[48].compareTo(cgray) == 0)
            {
                sname[48] = "blue";
                segmentbuttonArr[48].setBackground(buttonColors[1]);
            }
            else if (sname[48].compareTo(cblue) == 0)
            {
                sname[48] = "red";
                segmentbuttonArr[48].setBackground(buttonColors[2]);
            }
            else
            {
                sname[48] = "gray";
                segmentbuttonArr[48].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[48]);
        }
        else if (ac.equals("polySeg49"))
        {
            if (sname[49].compareTo(cgray) == 0)
            {
                sname[49] = "blue";
                segmentbuttonArr[49].setBackground(buttonColors[1]);
            }
            else if (sname[49].compareTo(cblue) == 0)
            {
                sname[49] = "red";
                segmentbuttonArr[49].setBackground(buttonColors[2]);
            }
            else
            {
                sname[49] = "gray";
                segmentbuttonArr[49].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[49]);
        }
        else if (ac.equals("polySeg50"))
        {
            if (sname[50].compareTo(cgray) == 0)
            {
                sname[50] = "blue";
                segmentbuttonArr[50].setBackground(buttonColors[1]);
            }
            else if (sname[50].compareTo(cblue) == 0)
            {
                sname[50] = "red";
                segmentbuttonArr[50].setBackground(buttonColors[2]);
            }
            else
            {
                sname[50] = "gray";
                segmentbuttonArr[50].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[50]);
        }
        else if (ac.equals("polySeg51"))
        {
            if (sname[51].compareTo(cgray) == 0)
            {
                sname[51] = "blue";
                segmentbuttonArr[51].setBackground(buttonColors[1]);
            }
            else if (sname[51].compareTo(cblue) == 0)
            {
                sname[51] = "red";
                segmentbuttonArr[51].setBackground(buttonColors[2]);
            }
            else
            {
                sname[51] = "gray";
                segmentbuttonArr[51].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[51]);
        }
        else if (ac.equals("polySeg52"))
        {
            if (sname[52].compareTo(cgray) == 0)
            {
                sname[52] = "blue";
                segmentbuttonArr[52].setBackground(buttonColors[1]);
            }
            else if (sname[52].compareTo(cblue) == 0)
            {
                sname[52] = "red";
                segmentbuttonArr[52].setBackground(buttonColors[2]);
            }
            else
            {
                sname[52] = "gray";
                segmentbuttonArr[52].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[52]);
        }
        else if (ac.equals("polySeg53"))
        {
            if (sname[53].compareTo(cgray) == 0)
            {
                sname[53] = "blue";
                segmentbuttonArr[53].setBackground(buttonColors[1]);
            }
            else if (sname[53].compareTo(cblue) == 0)
            {
                sname[53] = "red";
                segmentbuttonArr[53].setBackground(buttonColors[2]);
            }
            else
            {
                sname[53] = "gray";
                segmentbuttonArr[53].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[53]);
        }
        else if (ac.equals("polySeg54"))
        {
            if (sname[54].compareTo(cgray) == 0)
            {
                sname[54] = "blue";
                segmentbuttonArr[54].setBackground(buttonColors[1]);
            }
            else if (sname[54].compareTo(cblue) == 0)
            {
                sname[54] = "red";
                segmentbuttonArr[54].setBackground(buttonColors[2]);
            }
            else
            {
                sname[54] = "gray";
                segmentbuttonArr[54].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[54]);
        }
        else if (ac.equals("polySeg55"))
        {
            if (sname[55].compareTo(cgray) == 0)
            {
                sname[55] = "blue";
                segmentbuttonArr[55].setBackground(buttonColors[1]);
            }
            else if (sname[55].compareTo(cblue) == 0)
            {
                sname[55] = "red";
                segmentbuttonArr[55].setBackground(buttonColors[2]);
            }
            else
            {
                sname[55] = "gray";
                segmentbuttonArr[55].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[55]);
        }
        else if (ac.equals("polySeg56"))
        {
            if (sname[56].compareTo(cgray) == 0)
            {
                sname[56] = "blue";
                segmentbuttonArr[56].setBackground(buttonColors[1]);
            }
            else if (sname[56].compareTo(cblue) == 0)
            {
                sname[56] = "red";
                segmentbuttonArr[56].setBackground(buttonColors[2]);
            }
            else
            {
                sname[56] = "gray";
                segmentbuttonArr[56].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[56]);
        }
        else if (ac.equals("polySeg57"))
        {
            if (sname[57].compareTo(cgray) == 0)
            {
                sname[57] = "blue";
                segmentbuttonArr[57].setBackground(buttonColors[1]);
            }
            else if (sname[57].compareTo(cblue) == 0)
            {
                sname[57] = "red";
                segmentbuttonArr[57].setBackground(buttonColors[2]);
            }
            else
            {
                sname[57] = "gray";
                segmentbuttonArr[57].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[57]);
        }
        else if (ac.equals("polySeg58"))
        {
            if (sname[58].compareTo(cgray) == 0)
            {
                sname[58] = "blue";
                segmentbuttonArr[58].setBackground(buttonColors[1]);
            }
            else if (sname[58].compareTo(cblue) == 0)
            {
                sname[58] = "red";
                segmentbuttonArr[58].setBackground(buttonColors[2]);
            }
            else
            {
                sname[58] = "gray";
                segmentbuttonArr[58].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[58]);
        }
        else if (ac.equals("polySeg59"))
        {
            if (sname[59].compareTo(cgray) == 0)
            {
                sname[59] = "blue";
                segmentbuttonArr[59].setBackground(buttonColors[1]);
            }
            else if (sname[59].compareTo(cblue) == 0)
            {
                sname[59] = "red";
                segmentbuttonArr[59].setBackground(buttonColors[2]);
            }
            else
            {
                sname[59] = "gray";
                segmentbuttonArr[59].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[59]);
        }
        else if (ac.equals("polySeg60"))
        {
            if (sname[60].compareTo(cgray) == 0)
            {
                sname[60] = "blue";
                segmentbuttonArr[60].setBackground(buttonColors[1]);
            }
            else if (sname[60].compareTo(cblue) == 0)
            {
                sname[60] = "red";
                segmentbuttonArr[60].setBackground(buttonColors[2]);
            }
            else
            {
                sname[60] = "gray";
                segmentbuttonArr[60].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[60]);
        }
        else if (ac.equals("polySeg61"))
        {
            if (sname[61].compareTo(cgray) == 0)
            {
                sname[61] = "blue";
                segmentbuttonArr[61].setBackground(buttonColors[1]);
            }
            else if (sname[61].compareTo(cblue) == 0)
            {
                sname[61] = "red";
                segmentbuttonArr[61].setBackground(buttonColors[2]);
            }
            else
            {
                sname[61] = "gray";
                segmentbuttonArr[61].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[61]);
        }
        else if (ac.equals("polySeg62"))
        {
            if (sname[62].compareTo(cgray) == 0)
            {
                sname[62] = "blue";
                segmentbuttonArr[62].setBackground(buttonColors[1]);
            }
            else if (sname[62].compareTo(cblue) == 0)
            {
                sname[62] = "red";
                segmentbuttonArr[62].setBackground(buttonColors[2]);
            }
            else
            {
                sname[62] = "gray";
                segmentbuttonArr[62].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[62]);
        }
        else if (ac.equals("polySeg63"))
        {
            if (sname[63].compareTo(cgray) == 0)
            {
                sname[63] = "blue";
                segmentbuttonArr[63].setBackground(buttonColors[1]);
            }
            else if (sname[63].compareTo(cblue) == 0)
            {
                sname[63] = "red";
                segmentbuttonArr[63].setBackground(buttonColors[2]);
            }
            else
            {
                sname[63] = "gray";
                segmentbuttonArr[63].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[63]);
        }
        else if (ac.equals("polySeg78"))
        {
            if (sname[78].compareTo(cgray) == 0)
            {
                sname[78] = "blue";
                segmentbuttonArr[78].setBackground(buttonColors[1]);
            }
            else if (sname[78].compareTo(cblue) == 0)
            {
                sname[78] = "red";
                segmentbuttonArr[78].setBackground(buttonColors[2]);
            }
            else
            {
                sname[78] = "gray";
                segmentbuttonArr[78].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[78]);
        }
        else if (ac.equals("polySeg79"))
        {
            if (sname[79].compareTo(cgray) == 0)
            {
                sname[79] = "blue";
                segmentbuttonArr[79].setBackground(buttonColors[1]);
            }
            else if (sname[79].compareTo(cblue) == 0)
            {
                sname[79] = "red";
                segmentbuttonArr[79].setBackground(buttonColors[2]);
            }
            else
            {
                sname[79] = "gray";
                segmentbuttonArr[79].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[79]);
        }
        else if (ac.equals("polySeg80"))
        {
            if (sname[80].compareTo(cgray) == 0)
            {
                sname[80] = "blue";
                segmentbuttonArr[80].setBackground(buttonColors[1]);
            }
            else if (sname[80].compareTo(cblue) == 0)
            {
                sname[80] = "red";
                segmentbuttonArr[80].setBackground(buttonColors[2]);
            }
            else
            {
                sname[80] = "gray";
                segmentbuttonArr[80].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[80]);
        }
        else if (ac.equals("polySeg81"))
        {
            if (sname[81].compareTo(cgray) == 0)
            {
                sname[81] = "blue";
                segmentbuttonArr[81].setBackground(buttonColors[1]);
            }
            else if (sname[81].compareTo(cblue) == 0)
            {
                sname[81] = "red";
                segmentbuttonArr[81].setBackground(buttonColors[2]);
            }
            else
            {
                sname[81] = "gray";
                segmentbuttonArr[81].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[81]);
        }
        else if (ac.equals("polySeg82"))
        {
            if (sname[82].compareTo(cgray) == 0)
            {
                sname[82] = "blue";
                segmentbuttonArr[82].setBackground(buttonColors[1]);
            }
            else if (sname[82].compareTo(cblue) == 0)
            {
                sname[82] = "red";
                segmentbuttonArr[82].setBackground(buttonColors[2]);
            }
            else
            {
                sname[82] = "gray";
                segmentbuttonArr[82].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[82]);
        }
        else if (ac.equals("polySeg83"))
        {
            if (sname[83].compareTo(cgray) == 0)
            {
                sname[83] = "blue";
                segmentbuttonArr[83].setBackground(buttonColors[1]);
            }
            else if (sname[83].compareTo(cblue) == 0)
            {
                sname[83] = "red";
                segmentbuttonArr[83].setBackground(buttonColors[2]);
            }
            else
            {
                sname[83] = "gray";
                segmentbuttonArr[83].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[83]);
        }
        else if (ac.equals("polySeg84"))
        {
            if (sname[84].compareTo(cgray) == 0)
            {
                sname[84] = "blue";
                segmentbuttonArr[84].setBackground(buttonColors[1]);
            }
            else if (sname[84].compareTo(cblue) == 0)
            {
                sname[84] = "red";
                segmentbuttonArr[84].setBackground(buttonColors[2]);
            }
            else
            {
                sname[84] = "gray";
                segmentbuttonArr[84].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[84]);
        }
        else if (ac.equals("polySeg85"))
        {
            if (sname[85].compareTo(cgray) == 0)
            {
                sname[85] = "blue";
                segmentbuttonArr[85].setBackground(buttonColors[1]);
            }
            else if (sname[85].compareTo(cblue) == 0)
            {
                sname[85] = "red";
                segmentbuttonArr[85].setBackground(buttonColors[2]);
            }
            else
            {
                sname[85] = "gray";
                segmentbuttonArr[85].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[85]);
        }
        else if (ac.equals("polySeg86"))
        {
            if (sname[86].compareTo(cgray) == 0)
            {
                sname[86] = "blue";
                segmentbuttonArr[86].setBackground(buttonColors[1]);
            }
            else if (sname[86].compareTo(cblue) == 0)
            {
                sname[86] = "red";
                segmentbuttonArr[86].setBackground(buttonColors[2]);
            }
            else
            {
                sname[86] = "gray";
                segmentbuttonArr[86].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[86]);
        }
        else if (ac.equals("polySeg87"))
        {
            if (sname[87].compareTo(cgray) == 0)
            {
                sname[87] = "blue";
                segmentbuttonArr[87].setBackground(buttonColors[1]);
            }
            else if (sname[87].compareTo(cblue) == 0)
            {
                sname[87] = "red";
                segmentbuttonArr[87].setBackground(buttonColors[2]);
            }
            else
            {
                sname[87] = "gray";
                segmentbuttonArr[87].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[87]);
        }
        else if (ac.equals("polySeg88"))
        {
            if (sname[88].compareTo(cgray) == 0)
            {
                sname[88] = "blue";
                segmentbuttonArr[88].setBackground(buttonColors[1]);
            }
            else if (sname[88].compareTo(cblue) == 0)
            {
                sname[88] = "red";
                segmentbuttonArr[88].setBackground(buttonColors[2]);
            }
            else
            {
                sname[88] = "gray";
                segmentbuttonArr[88].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[88]);
        }
        else if (ac.equals("polySeg89"))
        {
            if (sname[89].compareTo(cgray) == 0)
            {
                sname[89] = "blue";
                segmentbuttonArr[89].setBackground(buttonColors[1]);
            }
            else if (sname[89].compareTo(cblue) == 0)
            {
                sname[89] = "red";
                segmentbuttonArr[89].setBackground(buttonColors[2]);
            }
            else
            {
                sname[89] = "gray";
                segmentbuttonArr[89].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[89]);
        }
        else if (ac.equals("polySeg90"))
        {
            if (sname[90].compareTo(cgray) == 0)
            {
                sname[90] = "blue";
                segmentbuttonArr[90].setBackground(buttonColors[1]);
            }
            else if (sname[90].compareTo(cblue) == 0)
            {
                sname[90] = "red";
                segmentbuttonArr[90].setBackground(buttonColors[2]);
            }
            else
            {
                sname[90] = "gray";
                segmentbuttonArr[90].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[90]);
        }
        else if (ac.equals("polySeg91"))
        {
            if (sname[91].compareTo(cgray) == 0)
            {
                sname[91] = "blue";
                segmentbuttonArr[91].setBackground(buttonColors[1]);
            }
            else if (sname[91].compareTo(cblue) == 0)
            {
                sname[91] = "red";
                segmentbuttonArr[91].setBackground(buttonColors[2]);
            }
            else
            {
                sname[91] = "gray";
                segmentbuttonArr[91].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[91]);
        }
        else if (ac.equals("polySeg92"))
        {
            if (sname[92].compareTo(cgray) == 0)
            {
                sname[92] = "blue";
                segmentbuttonArr[92].setBackground(buttonColors[1]);
            }
            else if (sname[92].compareTo(cblue) == 0)
            {
                sname[92] = "red";
                segmentbuttonArr[92].setBackground(buttonColors[2]);
            }
            else
            {
                sname[92] = "gray";
                segmentbuttonArr[92].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[92]);
        }
        else if (ac.equals("polySeg93"))
        {
            if (sname[93].compareTo(cgray) == 0)
            {
                sname[93] = "blue";
                segmentbuttonArr[93].setBackground(buttonColors[1]);
            }
            else if (sname[93].compareTo(cblue) == 0)
            {
                sname[93] = "red";
                segmentbuttonArr[93].setBackground(buttonColors[2]);
            }
            else
            {
                sname[93] = "gray";
                segmentbuttonArr[93].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[93]);
        }
        else if (ac.equals("polySeg94"))
        {
            if (sname[94].compareTo(cgray) == 0)
            {
                sname[94] = "blue";
                segmentbuttonArr[94].setBackground(buttonColors[1]);
            }
            else if (sname[94].compareTo(cblue) == 0)
            {
                sname[94] = "red";
                segmentbuttonArr[94].setBackground(buttonColors[2]);
            }
            else
            {
                sname[94] = "gray";
                segmentbuttonArr[94].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[94]);
        }
        else if (ac.equals("polySeg95"))
        {
            if (sname[95].compareTo(cgray) == 0)
            {
                sname[95] = "blue";
                segmentbuttonArr[95].setBackground(buttonColors[1]);
            }
            else if (sname[95].compareTo(cblue) == 0)
            {
                sname[95] = "red";
                segmentbuttonArr[95].setBackground(buttonColors[2]);
            }
            else
            {
                sname[95] = "gray";
                segmentbuttonArr[95].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[95]);
        }
        else if (ac.equals("polySeg96"))
        {
            if (sname[96].compareTo(cgray) == 0)
            {
                sname[96] = "blue";
                segmentbuttonArr[96].setBackground(buttonColors[1]);
            }
            else if (sname[96].compareTo(cblue) == 0)
            {
                sname[96] = "red";
                segmentbuttonArr[96].setBackground(buttonColors[2]);
            }
            else
            {
                sname[96] = "gray";
                segmentbuttonArr[96].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[96]);
        }
        else if (ac.equals("polySeg97"))
        {
            if (sname[97].compareTo(cgray) == 0)
            {
                sname[97] = "blue";
                segmentbuttonArr[97].setBackground(buttonColors[1]);
            }
            else if (sname[97].compareTo(cblue) == 0)
            {
                sname[97] = "red";
                segmentbuttonArr[97].setBackground(buttonColors[2]);
            }
            else
            {
                sname[97] = "gray";
                segmentbuttonArr[97].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[97]);
        }
        else if (ac.equals("polySeg98"))
        {
            if (sname[98].compareTo(cgray) == 0)
            {
                sname[98] = "blue";
                segmentbuttonArr[98].setBackground(buttonColors[1]);
            }
            else if (sname[98].compareTo(cblue) == 0)
            {
                sname[98] = "red";
                segmentbuttonArr[98].setBackground(buttonColors[2]);
            }
            else
            {
                sname[98] = "gray";
                segmentbuttonArr[98].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[98]);
        }
        else if (ac.equals("polySeg99"))
        {
            if (sname[99].compareTo(cgray) == 0)
            {
                sname[99] = "blue";
                segmentbuttonArr[99].setBackground(buttonColors[1]);
            }
            else if (sname[99].compareTo(cblue) == 0)
            {
                sname[99] = "red";
                segmentbuttonArr[99].setBackground(buttonColors[2]);
            }
            else
            {
                sname[99] = "gray";
                segmentbuttonArr[99].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[99]);
        }
        else if (ac.equals("polySeg100"))
        {
            if (sname[100].compareTo(cgray) == 0)
            {
                sname[100] = "blue";
                segmentbuttonArr[100].setBackground(buttonColors[1]);
            }
            else if (sname[100].compareTo(cblue) == 0)
            {
                sname[100] = "red";
                segmentbuttonArr[100].setBackground(buttonColors[2]);
            }
            else
            {
                sname[100] = "gray";
                segmentbuttonArr[100].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[100]);
        }
        else if (ac.equals("polySeg101"))
        {
            if (sname[101].compareTo(cgray) == 0)
            {
                sname[101] = "blue";
                segmentbuttonArr[101].setBackground(buttonColors[1]);
            }
            else if (sname[101].compareTo(cblue) == 0)
            {
                sname[101] = "red";
                segmentbuttonArr[101].setBackground(buttonColors[2]);
            }
            else
            {
                sname[101] = "gray";
                segmentbuttonArr[101].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[101]);
        }
        else if (ac.equals("polySeg102"))
        {
            if (sname[102].compareTo(cgray) == 0)
            {
                sname[102] = "blue";
                segmentbuttonArr[102].setBackground(buttonColors[1]);
            }
            else if (sname[102].compareTo(cblue) == 0)
            {
                sname[102] = "red";
                segmentbuttonArr[102].setBackground(buttonColors[2]);
            }
            else
            {
                sname[102] = "gray";
                segmentbuttonArr[102].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[102]);
        }
        else if (ac.equals("polySeg103"))
        {
            if (sname[103].compareTo(cgray) == 0)
            {
                sname[103] = "blue";
                segmentbuttonArr[103].setBackground(buttonColors[1]);
            }
            else if (sname[103].compareTo(cblue) == 0)
            {
                sname[103] = "red";
                segmentbuttonArr[103].setBackground(buttonColors[2]);
            }
            else
            {
                sname[103] = "gray";
                segmentbuttonArr[103].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[103]);
        }
        else if (ac.equals("polySeg104"))
        {
            if (sname[104].compareTo(cgray) == 0)
            {
                sname[104] = "blue";
                segmentbuttonArr[104].setBackground(buttonColors[1]);
            }
            else if (sname[104].compareTo(cblue) == 0)
            {
                sname[104] = "red";
                segmentbuttonArr[104].setBackground(buttonColors[2]);
            }
            else
            {
                sname[104] = "gray";
                segmentbuttonArr[104].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[104]);
        }
        else if (ac.equals("polySeg105"))
        {
            if (sname[105].compareTo(cgray) == 0)
            {
                sname[105] = "blue";
                segmentbuttonArr[105].setBackground(buttonColors[1]);
            }
            else if (sname[105].compareTo(cblue) == 0)
            {
                sname[105] = "red";
                segmentbuttonArr[105].setBackground(buttonColors[2]);
            }
            else
            {
                sname[105] = "gray";
                segmentbuttonArr[105].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[105]);
        }
        else if (ac.equals("polySeg106"))
        {
            if (sname[106].compareTo(cgray) == 0)
            {
                sname[106] = "blue";
                segmentbuttonArr[106].setBackground(buttonColors[1]);
            }
            else if (sname[106].compareTo(cblue) == 0)
            {
                sname[106] = "red";
                segmentbuttonArr[106].setBackground(buttonColors[2]);
            }
            else
            {
                sname[106] = "gray";
                segmentbuttonArr[106].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[106]);
        }
        else if (ac.equals("polySeg107"))
        {
            if (sname[107].compareTo(cgray) == 0)
            {
                sname[107] = "blue";
                segmentbuttonArr[107].setBackground(buttonColors[1]);
            }
            else if (sname[107].compareTo(cblue) == 0)
            {
                sname[107] = "red";
                segmentbuttonArr[107].setBackground(buttonColors[2]);
            }
            else
            {
                sname[107] = "gray";
                segmentbuttonArr[107].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[107]);
        }
        else if (ac.equals("polySeg108"))
        {
            if (sname[108].compareTo(cgray) == 0)
            {
                sname[108] = "blue";
                segmentbuttonArr[108].setBackground(buttonColors[1]);
            }
            else if (sname[108].compareTo(cblue) == 0)
            {
                sname[108] = "red";
                segmentbuttonArr[108].setBackground(buttonColors[2]);
            }
            else
            {
                sname[108] = "gray";
                segmentbuttonArr[108].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[108]);
        }
        else if (ac.equals("polySeg109"))
        {
            if (sname[109].compareTo(cgray) == 0)
            {
                sname[109] = "blue";
                segmentbuttonArr[109].setBackground(buttonColors[1]);
            }
            else if (sname[109].compareTo(cblue) == 0)
            {
                sname[109] = "red";
                segmentbuttonArr[109].setBackground(buttonColors[2]);
            }
            else
            {
                sname[109] = "gray";
                segmentbuttonArr[109].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[109]);
        }
        else if (ac.equals("polySeg109"))
        {
            if (sname[109].compareTo(cgray) == 0)
            {
                sname[109] = "blue";
                segmentbuttonArr[109].setBackground(buttonColors[1]);
            }
            else if (sname[109].compareTo(cblue) == 0)
            {
                sname[109] = "red";
                segmentbuttonArr[109].setBackground(buttonColors[2]);
            }
            else
            {
                sname[109] = "gray";
                segmentbuttonArr[109].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[109]);
        }
        else if (ac.equals("polySeg110"))
        {
            if (sname[110].compareTo(cgray) == 0)
            {
                sname[110] = "blue";
                segmentbuttonArr[110].setBackground(buttonColors[1]);
            }
            else if (sname[110].compareTo(cblue) == 0)
            {
                sname[110] = "red";
                segmentbuttonArr[110].setBackground(buttonColors[2]);
            }
            else
            {
                sname[110] = "gray";
                segmentbuttonArr[110].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[110]);
        }
        else if (ac.equals("polySeg111"))
        {
            if (sname[111].compareTo(cgray) == 0)
            {
                sname[111] = "blue";
                segmentbuttonArr[111].setBackground(buttonColors[1]);
            }
            else if (sname[111].compareTo(cblue) == 0)
            {
                sname[111] = "red";
                segmentbuttonArr[111].setBackground(buttonColors[2]);
            }
            else
            {
                sname[111] = "gray";
                segmentbuttonArr[111].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[111]);
        }
        else if (ac.equals("polySeg112"))
        {
            if (sname[112].compareTo(cgray) == 0)
            {
                sname[112] = "blue";
                segmentbuttonArr[112].setBackground(buttonColors[1]);
            }
            else if (sname[112].compareTo(cblue) == 0)
            {
                sname[112] = "red";
                segmentbuttonArr[112].setBackground(buttonColors[2]);
            }
            else
            {
                sname[112] = "gray";
                segmentbuttonArr[112].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[112]);
        }
        else if (ac.equals("polySeg113"))
        {
            if (sname[113].compareTo(cgray) == 0)
            {
                sname[113] = "blue";
                segmentbuttonArr[113].setBackground(buttonColors[1]);
            }
            else if (sname[113].compareTo(cblue) == 0)
            {
                sname[113] = "red";
                segmentbuttonArr[113].setBackground(buttonColors[2]);
            }
            else
            {
                sname[113] = "gray";
                segmentbuttonArr[113].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[113]);
        }
        else if (ac.equals("polySeg114"))
        {
            if (sname[114].compareTo(cgray) == 0)
            {
                sname[114] = "blue";
                segmentbuttonArr[114].setBackground(buttonColors[1]);
            }
            else if (sname[114].compareTo(cblue) == 0)
            {
                sname[114] = "red";
                segmentbuttonArr[114].setBackground(buttonColors[2]);
            }
            else
            {
                sname[114] = "gray";
                segmentbuttonArr[114].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[114]);
        }
        else if (ac.equals("polySeg115"))
        {
            if (sname[115].compareTo(cgray) == 0)
            {
                sname[115] = "blue";
                segmentbuttonArr[115].setBackground(buttonColors[1]);
            }
            else if (sname[115].compareTo(cblue) == 0)
            {
                sname[115] = "red";
                segmentbuttonArr[115].setBackground(buttonColors[2]);
            }
            else
            {
                sname[115] = "gray";
                segmentbuttonArr[115].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[115]);
        }
        else if (ac.equals("polySeg116"))
        {
            if (sname[116].compareTo(cgray) == 0)
            {
                sname[116] = "blue";
                segmentbuttonArr[116].setBackground(buttonColors[1]);
            }
            else if (sname[116].compareTo(cblue) == 0)
            {
                sname[116] = "red";
                segmentbuttonArr[116].setBackground(buttonColors[2]);
            }
            else
            {
                sname[116] = "gray";
                segmentbuttonArr[116].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[116]);
        }
        else if (ac.equals("polySeg117"))
        {
            if (sname[117].compareTo(cgray) == 0)
            {
                sname[117] = "blue";
                segmentbuttonArr[117].setBackground(buttonColors[1]);
            }
            else if (sname[117].compareTo(cblue) == 0)
            {
                sname[117] = "red";
                segmentbuttonArr[117].setBackground(buttonColors[2]);
            }
            else
            {
                sname[117] = "gray";
                segmentbuttonArr[117].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[117]);
        }
        else if (ac.equals("polySeg118"))
        {
            if (sname[118].compareTo(cgray) == 0)
            {
                sname[118] = "blue";
                segmentbuttonArr[118].setBackground(buttonColors[1]);
            }
            else if (sname[118].compareTo(cblue) == 0)
            {
                sname[118] = "red";
                segmentbuttonArr[118].setBackground(buttonColors[2]);
            }
            else
            {
                sname[118] = "gray";
                segmentbuttonArr[118].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[118]);
        }
        else if (ac.equals("polySeg119"))
        {
            if (sname[119].compareTo(cgray) == 0)
            {
                sname[119] = "blue";
                segmentbuttonArr[119].setBackground(buttonColors[1]);
            }
            else if (sname[119].compareTo(cblue) == 0)
            {
                sname[119] = "red";
                segmentbuttonArr[119].setBackground(buttonColors[2]);
            }
            else
            {
                sname[119] = "gray";
                segmentbuttonArr[119].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[119]);
        }
        else if (ac.equals("polySeg120"))
        {
            if (sname[120].compareTo(cgray) == 0)
            {
                sname[120] = "blue";
                segmentbuttonArr[120].setBackground(buttonColors[1]);
            }
            else if (sname[120].compareTo(cblue) == 0)
            {
                sname[120] = "red";
                segmentbuttonArr[120].setBackground(buttonColors[2]);
            }
            else
            {
                sname[120] = "gray";
                segmentbuttonArr[120].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[120]);
        }
        else if (ac.equals("polySeg121"))
        {
            if (sname[121].compareTo(cgray) == 0)
            {
                sname[121] = "blue";
                segmentbuttonArr[121].setBackground(buttonColors[1]);
            }
            else if (sname[121].compareTo(cblue) == 0)
            {
                sname[121] = "red";
                segmentbuttonArr[121].setBackground(buttonColors[2]);
            }
            else
            {
                sname[121] = "gray";
                segmentbuttonArr[121].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[121]);
        }
        else if (ac.equals("polySeg122"))
        {
            if (sname[122].compareTo(cgray) == 0)
            {
                sname[122] = "blue";
                segmentbuttonArr[122].setBackground(buttonColors[1]);
            }
            else if (sname[122].compareTo(cblue) == 0)
            {
                sname[122] = "red";
                segmentbuttonArr[122].setBackground(buttonColors[2]);
            }
            else
            {
                sname[122] = "gray";
                segmentbuttonArr[122].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[122]);
        }
        else if (ac.equals("polySeg123"))
        {
            if (sname[123].compareTo(cgray) == 0)
            {
                sname[123] = "blue";
                segmentbuttonArr[123].setBackground(buttonColors[1]);
            }
            else if (sname[123].compareTo(cblue) == 0)
            {
                sname[123] = "red";
                segmentbuttonArr[123].setBackground(buttonColors[2]);
            }
            else
            {
                sname[123] = "gray";
                segmentbuttonArr[123].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[123]);
        }
        else if (ac.equals("polySeg124"))
        {
            if (sname[124].compareTo(cgray) == 0)
            {
                sname[124] = "blue";
                segmentbuttonArr[124].setBackground(buttonColors[1]);
            }
            else if (sname[124].compareTo(cblue) == 0)
            {
                sname[124] = "red";
                segmentbuttonArr[124].setBackground(buttonColors[2]);
            }
            else
            {
                sname[124] = "gray";
                segmentbuttonArr[124].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[124]);
        }
        else if (ac.equals("polySeg125"))
        {
            if (sname[125].compareTo(cgray) == 0)
            {
                sname[125] = "blue";
                segmentbuttonArr[125].setBackground(buttonColors[1]);
            }
            else if (sname[125].compareTo(cblue) == 0)
            {
                sname[125] = "red";
                segmentbuttonArr[125].setBackground(buttonColors[2]);
            }
            else
            {
                sname[125] = "gray";
                segmentbuttonArr[125].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[125]);
        }
        else if (ac.equals("polySeg126"))
        {
            if (sname[126].compareTo(cgray) == 0)
            {
                sname[126] = "blue";
                segmentbuttonArr[126].setBackground(buttonColors[1]);
            }
            else if (sname[126].compareTo(cblue) == 0)
            {
                sname[126] = "red";
                segmentbuttonArr[126].setBackground(buttonColors[2]);
            }
            else
            {
                sname[126] = "gray";
                segmentbuttonArr[126].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[126]);
        }
        else if (ac.equals("polySeg127"))
        {
            if (sname[127].compareTo(cgray) == 0)
            {
                sname[127] = "blue";
                segmentbuttonArr[127].setBackground(buttonColors[1]);
            }
            else if (sname[127].compareTo(cblue) == 0)
            {
                sname[127] = "red";
                segmentbuttonArr[127].setBackground(buttonColors[2]);
            }
            else
            {
                sname[127] = "gray";
                segmentbuttonArr[127].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[127]);
        }
        else if (ac.equals("polySeg128"))
        {
            if (sname[128].compareTo(cgray) == 0)
            {
                sname[128] = "blue";
                segmentbuttonArr[128].setBackground(buttonColors[1]);
            }
            else if (sname[128].compareTo(cblue) == 0)
            {
                sname[128] = "red";
                segmentbuttonArr[128].setBackground(buttonColors[2]);
            }
            else
            {
                sname[128] = "gray";
                segmentbuttonArr[128].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[128]);
        }
        else if (ac.equals("polySeg129"))
        {
            if (sname[129].compareTo(cgray) == 0)
            {
                sname[129] = "blue";
                segmentbuttonArr[129].setBackground(buttonColors[1]);
            }
            else if (sname[129].compareTo(cblue) == 0)
            {
                sname[129] = "red";
                segmentbuttonArr[129].setBackground(buttonColors[2]);
            }
            else
            {
                sname[129] = "gray";
                segmentbuttonArr[129].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[129]);
        }
        else if (ac.equals("polySeg130"))
        {
            if (sname[130].compareTo(cgray) == 0)
            {
                sname[130] = "blue";
                segmentbuttonArr[130].setBackground(buttonColors[1]);
            }
            else if (sname[130].compareTo(cblue) == 0)
            {
                sname[130] = "red";
                segmentbuttonArr[130].setBackground(buttonColors[2]);
            }
            else
            {
                sname[130] = "gray";
                segmentbuttonArr[130].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[130]);
        }
        else if (ac.equals("polySeg131"))
        {
            if (sname[131].compareTo(cgray) == 0)
            {
                sname[131] = "blue";
                segmentbuttonArr[131].setBackground(buttonColors[1]);
            }
            else if (sname[131].compareTo(cblue) == 0)
            {
                sname[131] = "red";
                segmentbuttonArr[131].setBackground(buttonColors[2]);
            }
            else
            {
                sname[131] = "gray";
                segmentbuttonArr[131].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[131]);
        }
        else if (ac.equals("polySeg132"))
        {
            if (sname[132].compareTo(cgray) == 0)
            {
                sname[132] = "blue";
                segmentbuttonArr[132].setBackground(buttonColors[1]);
            }
            else if (sname[132].compareTo(cblue) == 0)
            {
                sname[132] = "red";
                segmentbuttonArr[132].setBackground(buttonColors[2]);
            }
            else
            {
                sname[132] = "gray";
                segmentbuttonArr[132].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[132]);
        }
        else if (ac.equals("polySeg133"))
        {
            if (sname[133].compareTo(cgray) == 0)
            {
                sname[133] = "blue";
                segmentbuttonArr[133].setBackground(buttonColors[1]);
            }
            else if (sname[133].compareTo(cblue) == 0)
            {
                sname[133] = "red";
                segmentbuttonArr[133].setBackground(buttonColors[2]);
            }
            else
            {
                sname[133] = "gray";
                segmentbuttonArr[133].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[133]);
        }
        else if (ac.equals("polySeg134"))
        {
            if (sname[134].compareTo(cgray) == 0)
            {
                sname[134] = "blue";
                segmentbuttonArr[134].setBackground(buttonColors[1]);
            }
            else if (sname[134].compareTo(cblue) == 0)
            {
                sname[134] = "red";
                segmentbuttonArr[134].setBackground(buttonColors[2]);
            }
            else
            {
                sname[134] = "gray";
                segmentbuttonArr[134].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[134]);
        }
        else if (ac.equals("polySeg135"))
        {
            if (sname[135].compareTo(cgray) == 0)
            {
                sname[135] = "blue";
                segmentbuttonArr[135].setBackground(buttonColors[1]);
            }
            else if (sname[135].compareTo(cblue) == 0)
            {
                sname[135] = "red";
                segmentbuttonArr[135].setBackground(buttonColors[2]);
            }
            else
            {
                sname[135] = "gray";
                segmentbuttonArr[135].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[135]);
        }
        else if (ac.equals("polySeg136"))
        {
            if (sname[136].compareTo(cgray) == 0)
            {
                sname[136] = "blue";
                segmentbuttonArr[136].setBackground(buttonColors[1]);
            }
            else if (sname[136].compareTo(cblue) == 0)
            {
                sname[136] = "red";
                segmentbuttonArr[136].setBackground(buttonColors[2]);
            }
            else
            {
                sname[136] = "gray";
                segmentbuttonArr[136].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[136]);
        }
        else if (ac.equals("polySeg137"))
        {
            if (sname[137].compareTo(cgray) == 0)
            {
                sname[137] = "blue";
                segmentbuttonArr[137].setBackground(buttonColors[1]);
            }
            else if (sname[137].compareTo(cblue) == 0)
            {
                sname[137] = "red";
                segmentbuttonArr[137].setBackground(buttonColors[2]);
            }
            else
            {
                sname[137] = "gray";
                segmentbuttonArr[137].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[137]);
        }
        else if (ac.equals("polySeg138"))
        {
            if (sname[138].compareTo(cgray) == 0)
            {
                sname[138] = "blue";
                segmentbuttonArr[138].setBackground(buttonColors[1]);
            }
            else if (sname[138].compareTo(cblue) == 0)
            {
                sname[138] = "red";
                segmentbuttonArr[138].setBackground(buttonColors[2]);
            }
            else
            {
                sname[138] = "gray";
                segmentbuttonArr[138].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[138]);
        }
        else if (ac.equals("polySeg139"))
        {
            if (sname[139].compareTo(cgray) == 0)
            {
                sname[139] = "blue";
                segmentbuttonArr[139].setBackground(buttonColors[1]);
            }
            else if (sname[139].compareTo(cblue) == 0)
            {
                sname[139] = "red";
                segmentbuttonArr[139].setBackground(buttonColors[2]);
            }
            else
            {
                sname[139] = "gray";
                segmentbuttonArr[139].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[139]);
        }
        else if (ac.equals("polySeg140"))
        {
            if (sname[140].compareTo(cgray) == 0)
            {
                sname[140] = "blue";
                segmentbuttonArr[140].setBackground(buttonColors[1]);
            }
            else if (sname[140].compareTo(cblue) == 0)
            {
                sname[140] = "red";
                segmentbuttonArr[140].setBackground(buttonColors[2]);
            }
            else
            {
                sname[140] = "gray";
                segmentbuttonArr[140].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[140]);
        }
        else if (ac.equals("polySeg141"))
        {
            if (sname[141].compareTo(cgray) == 0)
            {
                sname[141] = "blue";
                segmentbuttonArr[141].setBackground(buttonColors[1]);
            }
            else if (sname[141].compareTo(cblue) == 0)
            {
                sname[141] = "red";
                segmentbuttonArr[141].setBackground(buttonColors[2]);
            }
            else
            {
                sname[141] = "gray";
                segmentbuttonArr[141].setBackground(buttonColors[0]);
            }
            System.out.println("sname: " + sname[141]);
        }
        else if (ac.equals("polySeg64"))
        {
            if (sname[64].compareTo(cred) == 0)
            {
                sname[64] = "blue";
                segmentbuttonArr[64].setBackground(buttonColors[1]);
            }
            else
            {
                sname[64] = "red";
                segmentbuttonArr[64].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg65"))
        {
            if (sname[65].compareTo(cred) == 0)
            {
                sname[65] = "blue";
                segmentbuttonArr[65].setBackground(buttonColors[1]);
            }
            else
            {
                sname[65] = "red";
                segmentbuttonArr[65].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg66"))
        {
            if (sname[66].compareTo(cred) == 0)
            {
                sname[66] = "blue";
                segmentbuttonArr[66].setBackground(buttonColors[1]);
            }
            else
            {
                sname[66] = "red";
                segmentbuttonArr[66].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg67"))
        {
            if (sname[67].compareTo(cred) == 0)
            {
                sname[67] = "blue";
                segmentbuttonArr[67].setBackground(buttonColors[1]);
            }
            else
            {
                sname[67] = "red";
                segmentbuttonArr[67].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg68"))
        {
            if (sname[68].compareTo(cred) == 0)
            {
                sname[68] = "blue";
                segmentbuttonArr[68].setBackground(buttonColors[1]);
            }
            else
            {
                sname[68] = "red";
                segmentbuttonArr[68].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg69"))
        {
            if (sname[69].compareTo(cred) == 0)
            {
                sname[69] = "blue";
                segmentbuttonArr[69].setBackground(buttonColors[1]);
            }
            else
            {
                sname[69] = "red";
                segmentbuttonArr[69].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg70"))
        {
            if (sname[70].compareTo(cred) == 0)
            {
                sname[70] = "blue";
                segmentbuttonArr[70].setBackground(buttonColors[1]);
            }
            else
            {
                sname[70] = "red";
                segmentbuttonArr[70].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg71"))
        {
            if (sname[71].compareTo(cred) == 0)
            {
                sname[71] = "blue";
                segmentbuttonArr[71].setBackground(buttonColors[1]);
            }
            else
            {
                sname[71] = "red";
                segmentbuttonArr[71].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg72"))
        {
            if (sname[72].compareTo(cred) == 0)
            {
                sname[72] = "blue";
                segmentbuttonArr[72].setBackground(buttonColors[1]);
            }
            else
            {
                sname[72] = "red";
                segmentbuttonArr[72].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg73"))
        {
            if (sname[73].compareTo(cred) == 0)
            {
                sname[73] = "blue";
                segmentbuttonArr[73].setBackground(buttonColors[1]);
            }
            else
            {
                sname[73] = "red";
                segmentbuttonArr[73].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg74"))
        {
            if (sname[74].compareTo(cred) == 0)
            {
                sname[74] = "blue";
                segmentbuttonArr[74].setBackground(buttonColors[1]);
            }
            else
            {
                sname[74] = "red";
                segmentbuttonArr[74].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg75"))
        {
            if (sname[75].compareTo(cred) == 0)
            {
                sname[75] = "blue";
                segmentbuttonArr[75].setBackground(buttonColors[1]);
            }
            else
            {
                sname[75] = "red";
                segmentbuttonArr[75].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg76"))
        {
            if (sname[76].compareTo(cred) == 0)
            {
                sname[76] = "blue";
                segmentbuttonArr[76].setBackground(buttonColors[1]);
            }
            else
            {
                sname[76] = "red";
                segmentbuttonArr[76].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg77"))
        {
            if (sname[77].compareTo(cred) == 0)
            {
                sname[77] = "blue";
                segmentbuttonArr[77].setBackground(buttonColors[1]);
            }
            else
            {
                sname[77] = "red";
                segmentbuttonArr[77].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg142"))
        {
            if (sname[142].compareTo(cred) == 0)
            {
                sname[142] = "blue";
                segmentbuttonArr[142].setBackground(buttonColors[1]);
            }
            else
            {
                sname[142] = "red";
                segmentbuttonArr[142].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg143"))
        {
            if (sname[143].compareTo(cred) == 0)
            {
                sname[143] = "blue";
                segmentbuttonArr[143].setBackground(buttonColors[1]);
            }
            else
            {
                sname[143] = "red";
                segmentbuttonArr[143].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg144"))
        {
            if (sname[144].compareTo(cred) == 0)
            {
                sname[144] = "blue";
                segmentbuttonArr[144].setBackground(buttonColors[1]);
            }
            else
            {
                sname[144] = "red";
                segmentbuttonArr[144].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg145"))
        {
            if (sname[145].compareTo(cred) == 0)
            {
                sname[145] = "blue";
                segmentbuttonArr[145].setBackground(buttonColors[1]);
            }
            else
            {
                sname[145] = "red";
                segmentbuttonArr[145].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg146"))
        {
            if (sname[146].compareTo(cred) == 0)
            {
                sname[146] = "blue";
                segmentbuttonArr[146].setBackground(buttonColors[1]);
            }
            else
            {
                sname[146] = "red";
                segmentbuttonArr[146].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg147"))
        {
            if (sname[147].compareTo(cred) == 0)
            {
                sname[147] = "blue";
                segmentbuttonArr[147].setBackground(buttonColors[1]);
            }
            else
            {
                sname[147] = "red";
                segmentbuttonArr[147].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg148"))
        {
            if (sname[148].compareTo(cred) == 0)
            {
                sname[148] = "blue";
                segmentbuttonArr[148].setBackground(buttonColors[1]);
            }
            else
            {
                sname[148] = "red";
                segmentbuttonArr[148].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg149"))
        {
            if (sname[149].compareTo(cred) == 0)
            {
                sname[149] = "blue";
                segmentbuttonArr[149].setBackground(buttonColors[1]);
            }
            else
            {
                sname[149] = "red";
                segmentbuttonArr[149].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg150"))
        {
            if (sname[150].compareTo(cred) == 0)
            {
                sname[150] = "blue";
                segmentbuttonArr[150].setBackground(buttonColors[1]);
            }
            else
            {
                sname[150] = "red";
                segmentbuttonArr[150].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg151"))
        {
            if (sname[151].compareTo(cred) == 0)
            {
                sname[151] = "blue";
                segmentbuttonArr[151].setBackground(buttonColors[1]);
            }
            else
            {
                sname[151] = "red";
                segmentbuttonArr[151].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg152"))
        {
            if (sname[152].compareTo(cred) == 0)
            {
                sname[152] = "blue";
                segmentbuttonArr[152].setBackground(buttonColors[1]);
            }
            else
            {
                sname[152] = "red";
                segmentbuttonArr[152].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg153"))
        {
            if (sname[153].compareTo(cred) == 0)
            {
                sname[153] = "blue";
                segmentbuttonArr[153].setBackground(buttonColors[1]);
            }
            else
            {
                sname[153] = "red";
                segmentbuttonArr[153].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg154"))
        {
            if (sname[154].compareTo(cred) == 0)
            {
                sname[154] = "blue";
                segmentbuttonArr[154].setBackground(buttonColors[1]);
            }
            else
            {
                sname[154] = "red";
                segmentbuttonArr[154].setBackground(buttonColors[2]);
            }
        }
        else if (ac.equals("polySeg155"))
        {
            if (sname[155].compareTo(cred) == 0)
            {
                sname[155] = "blue";
                segmentbuttonArr[155].setBackground(buttonColors[1]);
            }
            else
            {
                sname[155] = "red";
                segmentbuttonArr[155].setBackground(buttonColors[2]);
            }
        }

    }
}
