package drawingClasses;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;




public class drawing{
    public static void main(String[] args) {
        drawingFrame frame = new drawingFrame();
        frame.setTitle("Canvas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true); //prevent frame from being resized
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
        // frame.setLocationRelativeTo(null);
    
        // ImageIcon image = new ImageIcon(""); // this allows for the icon in the top left to change
        // frame.setIconImage(image.getImage());
        
    }
    
}

class colorChooser extends JPanel implements ChangeListener{
    protected JColorChooser bcc;
    private Color rcolor;
    drawingFrame frame;
    public colorChooser(drawingFrame dFrame){
        super(new BorderLayout());
        bcc = new JColorChooser();
        bcc.getSelectionModel().addChangeListener(this);
        bcc.setPreviewPanel(new JPanel());
        frame = dFrame;
        add(bcc, BorderLayout.PAGE_START);
    }
    @Override
    public void stateChanged(ChangeEvent e){
        rcolor = bcc.getColor();
        frame.setCol(rcolor);
    }
    public Color returnColor(){
        return rcolor;
    }
}



class DrawingPanel extends JPanel implements MouseMotionListener{
    private int diameter;
    private Color dotColor;
    private dot drawnDot;
    private ArrayList<dot> dottedDots = new ArrayList<dot>();




    public DrawingPanel(Color col, int size) {

        setColor(col);
        setDiameter(size);
        addMouseMotionListener(this);
    }


    void setDiameter(int dia){
        diameter = dia;
    }

    void setColor(Color col){
        dotColor = col;
    }

    int getDiameter(){
        return diameter;
    }

    Color getColor(){
        return dotColor;
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Iterator<dot> dotIterator = dottedDots.iterator();
        dot drawDot;

        while(dotIterator.hasNext()){
            drawDot = (dot) dotIterator.next();
            drawDot.drawDot(g);

        }
    }

    @Override
    public void mouseDragged(MouseEvent e){
        if (e.isMetaDown()){
            dot newDot = new dot(getDiameter(), e.getPoint(), this.getBackground());
            dottedDots.add(newDot);
        }
        else{
            dot newDot = new dot(getDiameter(), e.getPoint(), this.getColor());
            dottedDots.add(newDot);
        }
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e){

    }
}


class drawingFrame extends JFrame implements ActionListener{
    int small = 4;

    // JMenuBar menuBar = new JMenuBar();
    // JMenu menu1 = new JMenu("Color");
    private DrawingPanel drawingArea = new DrawingPanel(Color.black, small);
    Container con = getContentPane();
    BorderLayout layout = new BorderLayout();
    

    
    
    colorChooser colChoose = new colorChooser(this);
    drawingFrame(){
        // setJMenuBar(menuBar);   
        // menuBar.add(menu1);
        con.setLayout(layout);
        colChoose.setOpaque(true);
        colChoose.setSize(420, 420);
        drawingArea.setSize(420, 600);
        this.setLayout(new GridLayout(2,1));
        this.add(colChoose);
        this.add(drawingArea);
        this.validate();
        drawingArea.setColor(colChoose.returnColor());
    }
    
    @Override
    public void actionPerformed(ActionEvent e){

    }

    public void setCol(Color col){
        drawingArea.setColor(col);
    }
}