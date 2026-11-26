import java.awt.*;

//  package UI;

public class button {
    public static void main(String [] args){
        Frame f = new Frame("Button example");
        Button b = new Button("click here");
        b.setBounds(100,100, 100, 100);
        f.add(b);
        f.setSize(400,200);
        f.setLayout(null);
        f.setVisible(true);
    }

    
}