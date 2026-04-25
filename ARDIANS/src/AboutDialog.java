package ARDIANS;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

class AboutDialog extends JDialog
{

    public AboutDialog()
    {
        setTitle("About ARDIANS");

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        add(Box.createRigidArea(new Dimension(0, 10)));

        ImageIcon icon = new ImageIcon("favicon.png");
        JLabel label = new JLabel(icon);
        label.setAlignmentX(0.5f);
        add(label);

        //JLabel labeltest = new JLabel("red");
        //JLabel labeltest = new JLabel("<html><font color='red'>red</font></html>");
        //labeltest.setForeground(Color.red);
        //add(labeltest);
        add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel name = new JLabel("Advanced Rendering Dental InterActive New Software - ARDIANS, 1.0");
        name.setFont(new Font("Serif", Font.BOLD, 13));
        name.setAlignmentX(0.5f);
        add(name);

        add(Box.createRigidArea(new Dimension(0, 10)));

        ImageIcon icone = new ImageIcon("faviconTexEl.png");
        JLabel labele = new JLabel(icone);
        labele.setAlignmentX(0.5f);
        add(labele);

        add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel nameCompany = new JLabel("Developed by Ben Prishtina");
        nameCompany.setFont(new Font("Serif", Font.BOLD, 13));
        nameCompany.setAlignmentX(0.5f);
        add(nameCompany);

        add(Box.createRigidArea(new Dimension(0, 10)));

        JButton close = new JButton("Close");
        close.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent event)
            {
                dispose();
            }
        });

        close.setAlignmentX(0.5f);
        add(close);

        //setModalityType(ModalityType.APPLICATION_MODAL);
        setModalityType(ModalityType.MODELESS);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(550, 350);

        setIconImage(Toolkit.getDefaultToolkit().getImage("favicon.png"));

    }

}
