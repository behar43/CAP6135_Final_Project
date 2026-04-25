package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class ARDIANSApp extends JTabbedPane
implements WindowListener, ActionListener
{
    //private Data Members
    private FullCustomDataDisplay eghl;
    private MedicalHistory mhdl;
    private PersonalInfo pio;
    //public Data Members
    static String LfileName = "";
    static String title = "Patient - ";

    static JMenuBar menubar = new JMenuBar();

    public ARDIANSApp(String argv[]) throws Exception
    {   
        JScrollPane jsp;
        Box boxPanel = Box.createHorizontalBox(); //create box
                                                  // make it look like a windows application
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
            //String FileName = "dentalTeeth.nim";
            //String FileName = "Robert_Jones.nim";
            // Initialize the Data Display Test Panel
            eghl = new FullCustomDataDisplay(argv[0]);
            mhdl = new MedicalHistory(argv[0]);
            pio = new PersonalInfo(argv[0]);

            jsp = new JScrollPane(mhdl, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, 
                    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            boxPanel.add(jsp);

            //JMenuBar menubar = new JMenuBar();

            JMenu file = new JMenu("File");
            file.setMnemonic(KeyEvent.VK_F);

            //JMenu help = new JMenu("Help");
            //help.setMnemonic(KeyEvent.VK_H);
            menubar.add(file);
            //menubar.add(help);

            JMenuItem Save = new JMenuItem("Save");
            Save.setMnemonic(KeyEvent.VK_S);
            file.add(Save);
            Save.addActionListener(this);
            Save.setActionCommand("SAVE_CMD");

            JPanel firstTab = new JPanel();
            firstTab.setLayout(new BorderLayout());
            firstTab.add(eghl, BorderLayout.CENTER);
            addTab("Dental Chart", firstTab);  

            JPanel secondTab = new JPanel();
            secondTab.setLayout(new BorderLayout());
            secondTab.add(boxPanel, BorderLayout.CENTER);
            addTab("Medical History", secondTab);

            JPanel thirdTab = new JPanel();
            thirdTab.setLayout(new BorderLayout());
            thirdTab.add(pio, BorderLayout.CENTER);
            addTab("Personal Information", thirdTab);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main (String argv[])
    {

        if (argv.length != 1)
        {
            System.out.println("Error in command arguments");
            System.out.println("Usage java ARDIANSApp [NameOfPatient]");
            System.exit(1);
        }
        try
        {
            LfileName = argv[0];
            ARDIANSApp egseApp = new ARDIANSApp(argv);
            JFrame frame = new JFrame();

            Container pane = frame.getContentPane();
            pane.add(egseApp);

            frame.setJMenuBar(menubar);
            frame.setIconImage(Toolkit.getDefaultToolkit().getImage("favicon.png"));
            //frame.setTitle("ARDIANS - Advanced Rendering Dental InterActive New Software");
            title = title + argv[0];
            frame.setTitle(title);
            frame.pack();

            Insets insets = frame.getInsets();
            frame.setSize(1200 + insets.left + insets.right,
                    550 + insets.top + insets.bottom);
            //frame.setSize(frame.getPreferredSize());
            frame.addWindowListener(egseApp);
            frame.setVisible(true);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    public void actionPerformed(ActionEvent ae)
    {
        String ac = ae.getActionCommand();

        if (ac.equals("SAVE_CMD"))
        {
            String tempFileNm = "_MedHistQuestion";
            String personalnm = "_Personal";
            String LocalFileName = LfileName + tempFileNm;
            String LocalPersonalFileName = LfileName + personalnm;

            eghl.openFileWr(LfileName);
            eghl.WriteConfigFile();
            eghl.closeFile();
            eghl.WriteNotesFile(LfileName);

            mhdl.openFileWr(LocalFileName);
            mhdl.WriteMedHistFile();
            mhdl.closeFile();

            mhdl.WriteCommentFile();

            pio.openFileWr(LocalPersonalFileName);
            pio.WritePersonal();
            pio.closeFile();
        }
    }

    //escape routines...
    public void windowActivated(WindowEvent e)  {}
    public void windowClosed(WindowEvent e) {}
    public void windowClosing(WindowEvent e)
    {
        System.out.printf("exiting %s ...\n", title);
        System.exit(0);
    }
    public void windowDeactivated(WindowEvent e)  {}
    public void windowDeiconified(WindowEvent e)  {}
    public void windowIconified(WindowEvent e)  {}
    public void windowOpened(WindowEvent e)  {}

}
