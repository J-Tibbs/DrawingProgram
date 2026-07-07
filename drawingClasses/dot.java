package drawingClasses;
import java.awt.*;



public class dot{
    private int size;
    private Point center;
    private Color color;

    dot(int dSize, Point location, Color col){
        setSize(dSize);
        setLocation(location);
        setColor(col);
    }

    void setSize(int isize){
        size = isize;
    }

    void setLocation(Point location){
        center = location;
    }

    public void setColor(Color col){
        color = col;
    }

    int getSize(){
        return size;
    }

    Point getLocation(){
        return center;
    }

    Color getColor(){
        return color;
    }

    public void drawDot(Graphics g){
        g.setColor(getColor());
        g.fillOval(getLocation().x, getLocation().y, getSize(), getSize());
    }
}