package ARDIANS;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class ExecutionTask implements Runnable
{
    static String exec = "";
    public ExecutionTask(String param)
    {
        exec = param;
    }
    public void run()
    {
        try
        {
            String line;

            Process p = Runtime.getRuntime().exec(exec);

            BufferedReader in = new BufferedReader(  
                    new InputStreamReader(p.getInputStream()));  
            line = null;  
            while ((line = in.readLine()) != null) 
            {  
                System.out.println(line);
            }
        }
        catch (Exception err)
        {
            err.printStackTrace();
        }
    }
}
