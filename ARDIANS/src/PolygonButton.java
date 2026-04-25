//File: PolygonButton.java
//Purpose: Simple Swing button that is the shape of a polygon.
//*********************************************************
package ARDIANS;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

/**
 * Class implementing a Simple Swing button that is the shape of a polygon.  
 */

public class PolygonButton extends AbstractButton 
{
    //Function: PolygonButton(Polygon p)
    //Purpose: Plygon Button Construction to create a non-rectengular button
    //          Creates a polygon shaped button that to reflect the
    //          given Polygon data.
    //Parametrs: Polygon p by value The data to use (ie polygon and name).
    public PolygonButton(Polygon p) 
    {
        super(); //call superclass constructor (AbstractButton)
        setModel(new DefaultButtonModel());
        setContentAreaFilled(false);
        setRolloverEnabled(true);
        setOpaque(false);
        this.p = p;
        setUI(defaultUI);
    }
    //Function: updateUI()
    //Purpose: Set the UI to be the polygon button UI.
    public void updateUI() 
    {
        setUI(defaultUI);
    }
    //Function: getPolygon()
    //Purpose: Fetch the polygon being used.
    //Return Type: Returns a polygon
    public Polygon getPolygon() 
    {
        return p;
    }
    //Function: setPolygon()
    //Purpose: Change the polygon to use.
    //Parameters: a Polygon p to change the polygon in use
    public void setPolygon(Polygon p) 
    {
        this.p = p;
    }
    // Private Data Members 
    private Polygon p;

    private static PolygonButtonUI defaultUI = new PolygonButtonUI();


    //nested class PolygonButonUI Provides the polygon button behavior as a UI implementation.  

    public static class PolygonButtonUI extends BasicButtonUI 
    {  
        //Function: contains
        //Purpose: Checks whether this component "contains" the specified (x, y)
        //location, where x and y are defined to be relative to the 
        //coordinate system of this component.  This is implemented to
        //return true if the point is contained within the polygon that
        //represents this component.  Defining this method properly in
        //conjunction with being a lightweight component is
        //what makes the component a non-rectangular shape.
        //Parametrs:
        //param x the x coordinate 
        //param y the y coordinate
        //see Container#getComponentAt
        //see Component#contains
        public boolean contains(JComponent c, int x, int y) 
        {
            PolygonButton b = (PolygonButton) c;
            Polygon p = b.getPolygon();
            return p.contains(x, y);
        }
        //Function: paint
        //Purpose: The button is rendered as a filled white
        //          polygon with a black border.
        //Parametrs: Graphics by value and a JComponent by value
        public void paint(Graphics g, JComponent c) 
        {
            PolygonButton b = (PolygonButton) c;
            Polygon vertices = b.getPolygon();
            ButtonModel state = b.getModel();

            if (state.isArmed()) 
            {
                g.setColor(c.getBackground());
            } 
            else 
            {
                g.setColor(c.getBackground());
            }
            g.fillPolygon(vertices);
            g.setColor(Color.black);
            g.drawPolygon(vertices);
        }
        //Function: getPreferredSize
        //Purpose: Return the Preferred size where the preferred size is the bounding
        //          box around the polygon that forms the shape.
        //Parameters: JComponent component
        //Return: Dimension of the prefered size
        public Dimension getPreferredSize(JComponent c) 
        {
            PolygonButton b = (PolygonButton) c;
            Polygon p = b.getPolygon();
            Rectangle r = p.getBounds();
            return new Dimension(r.width, r.height);
        }
        //Function: getMaximumSize()
        //Purpose: get the maximum size Current implementation 
        //          does not support scaling.
        //Parameters: JComponent component
        public Dimension getMaximumSize(JComponent c) 
        {
            return getPreferredSize(c);
        }
        //Function: getMinimumSize()
        //Purpose: get the minimum size Current implementation 
        //          does not support scaling.
        //Parameters: JComponent component
        public Dimension getMinimumSize(JComponent c) 
        {
            return getPreferredSize(c);
        }
        //Function: installDefaults
        //Purpose: Disable the behavior of this from the superclass.
        //Parametrs: AbstractButton to use
        protected void installDefaults(AbstractButton b) 
        {
            b.setOpaque(false);
        }
    }// end of class PolygonButtonUI
}
