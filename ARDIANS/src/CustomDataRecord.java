package ARDIANS;
import java.util.*;
import java.awt.event.*;

/*
 * CustomDataRecord.java requires no other files.
 */
public class CustomDataRecord
{
    private String widget_name;
    private int x;
    private int y;
    private String label_name;
    private int width;
    private int height;
    private String orientation;
    private String visibility;

    // no argument constructor, init everyting
    public CustomDataRecord()
    {
        this("", 0, 0, "", 0, 0, "", "true");
    }
    //3 argument constructor
    public CustomDataRecord(String widget_name_arg, 
            int xpos, 
            int ypos, 
            String label_name_arg, 
            int widthArg, 
            int heightArg, 
            String orientationArg, 
            String visibilityArg)
    {
        setWidgetName(widget_name_arg);
        setXpos(xpos);
        setYpos(ypos);
        setLabelName(label_name_arg);
        setWidth(widthArg);
        setHeight(heightArg);
        setOrientation(orientationArg);
        setVisibility(visibilityArg);
    }
    //set x position
    public void setXpos(int xpos)
    {
        x = xpos;
    }
    //set y position
    public void setYpos(int ypos)
    {
        y = ypos;
    }
    //set label name
    public void setLabelName(String label_name_arg)
    {
        label_name = label_name_arg;
    }
    public void setWidgetName(String widget_name_arg)
    {
        widget_name = widget_name_arg;
    }
    public void setOrientation(String orientation_arg)
    {
        orientation = orientation_arg;
    }
    public void setVisibility(String visibility_arg)
    {
        visibility = visibility_arg;
    }
    public int getXpos()
    {
        return x;
    }
    public int getYpos()
    {
        return y;
    }
    public String getLabelName()
    {
        return label_name;
    }
    public String getWidgetName()
    {
        return widget_name;
    }
    public String getVisibility()
    {
        return visibility;
    }

    public void setWidth(int widthArg)
    {
        width = widthArg;
    }
    public void setHeight(int heightArg)
    {
        height = heightArg;
    }
    public int getWidth()
    {
        return width;
    }
    public int getHeight()
    {
        return height;
    }
    public String getOrientation()
    {
        return orientation;
    }
    public CustomDataRecord ReadFromFile(Scanner input)
    {
        CustomDataRecord retval;
        String labelWidgName = "label_widget";
        String buttonWidgName = "button_widget";
        String textWidgName = "display_widget";
        String textFieldWidgName = "textfield_widget";
        String roundSegWidgName = "roundseg_widget";
        String polygonSegWidgName = "polygon_widget";

        String lwidget_name = "";
        int lx = 0;
        int ly = 0;
        String l_label_name = "";
        int lwidth = 0;
        int lheight = 0;
        String lorientation = "";
        String lvisibility = "";

        lwidget_name = input.next();
        lx = input.nextInt();
        ly = input.nextInt();
        l_label_name = input.next();

        if (((lwidget_name.compareTo(textWidgName)) == 0) || ((lwidget_name.compareTo(buttonWidgName)) == 0) || 
                ((lwidget_name.compareTo(roundSegWidgName)) == 0))
        {
            lwidth = input.nextInt();
            lheight = input.nextInt();
        }
        if(lwidget_name.compareTo(roundSegWidgName) == 0)
        {
            lvisibility = input.next();
        }
        if(lwidget_name.compareTo(polygonSegWidgName) == 0)
        {
            lorientation = input.next();
            lvisibility = input.next();
        }
        retval = new CustomDataRecord(lwidget_name, lx, ly, l_label_name, lwidth, lheight, lorientation, lvisibility);
        return retval;
    }
}

