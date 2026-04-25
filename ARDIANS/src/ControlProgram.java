package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;



public class ControlProgram extends JPanel
implements ActionListener, WindowListener
{

    //Data Members
    private JButton cmdpcu2;
    private JTextField pcu1;
    private JButton cmdpcu1;
    private JButton cmdorganizer;

    private String buttonCmd [] = new String [5];
    Color buttonColors[] = { Color.GRAY, Color.CYAN, Color.GREEN, Color.MAGENTA, Color.ORANGE, Color.PINK, Color.RED, Color.YELLOW };
    private Container cp; // our contentpane
    int buttonLabelIndex = 0;
    public static int counter;

    //Function: ControlProgram
    //Purpose: Default Constructor
    //Parameters: NONE
    public ControlProgram()
    {
        //setLayout(new GridLayout(3, 5));
        setLayout(new GridLayout(1, 4, 5, 20));

        //row 1
        pcu1 = new JTextField("");
        pcu1.setEditable(true);
        add(pcu1);

        cmdpcu2 = new JButton("Enter Name");//make dynamic
                                            //cmdpcu1.setBackground(buttonColors[buttonLabelIndex]);
        cmdpcu2.setActionCommand("PCU1CMD");
        cmdpcu2.addActionListener(this);
        add(cmdpcu2);

        cmdorganizer = new JButton("Appointments");//make dynamic
                                                   //cmdpcu1.setBackground(buttonColors[buttonLabelIndex]);
        cmdorganizer.setActionCommand("APP2CMD");
        cmdorganizer.addActionListener(this);
        add(cmdorganizer);

        cmdpcu1 = new JButton("About");//make dynamic
                                       //cmdpcu1.setBackground(buttonColors[buttonLabelIndex]);
        cmdpcu1.setActionCommand("PCU2CMD");
        cmdpcu1.addActionListener(this);
        add(cmdpcu1);


    }
    //Function: actionPerformed()
    //Purpose: handle button clicks action events from user
    //Parameters ActionEvent by value
    public void actionPerformed(ActionEvent ae)
    {
        String execute = "";

        String ac = ae.getActionCommand();

        if (ac.equals("PCU1CMD"))
        {
            String line;
            line = pcu1.getText();
            execute = "java -cp build/jar/ARDIANS.jar ARDIANS.ARDIANSApp ";
            execute = execute + line;
            Thread T = new Thread(new ExecutionTask(execute));
            System.out.println("Thread Created");
            T.start();
            System.out.println("Thread Start");
            pcu1.setText("");
        }
        else if(ac.equals("PCU2CMD"))
        {
            AboutDialog ad = new AboutDialog();
            ad.setVisible(true);
            //JOptionPane.showMessageDialog(null, "ARDIANS - Advanced Rendering Dental InterActive New Software Version 1.0");
        }
        else if(ac.equals("APP2CMD"))
        {
            execute = "korganizer";
            Thread T = new Thread(new ExecutionTask(execute));
            System.out.println("Thread Created");
            T.start();
            System.out.println("Thread Start");
        }

    }

    public void enableButton(int bnumber)
    {
        if (bnumber == 0)
        {
            if (cmdpcu1.isEnabled())
                cmdpcu1.setEnabled(false);//disables buttons
            else
                cmdpcu1.setEnabled(true);//enables buttons
        }
        else
        {
            System.out.printf("ERROR: Invalid Button\n");
        }
    }

    public static void main (String argv[])
    {

        try
        {
            //UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try
        {
            JFrame frame = new JFrame();
            ControlProgram testPanel = new ControlProgram();

            Container pane = frame.getContentPane();
            pane.setLayout(new BorderLayout());
            pane.add(testPanel, BorderLayout.CENTER);

            frame.setTitle("ARDIANS"); //this will be dynamic in the future
            frame.setIconImage(Toolkit.getDefaultToolkit().getImage("favicon.png"));
            frame.pack();
            frame.setSize(frame.getPreferredSize());
            frame.addWindowListener(testPanel);
            frame.setVisible(true);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    //escape routines...
    public void windowActivated(WindowEvent e) { }
    public void windowClosed(WindowEvent e) { }
    public void windowClosing(WindowEvent e)
    {
        System.out.printf("exiting ARDIANS...\n");
        System.exit(0);
    }
    public void windowDeactivated(WindowEvent e) { }
    public void windowDeiconified(WindowEvent e) { }
    public void windowIconified(WindowEvent e) { }
    public void windowOpened(WindowEvent e) { }
}
