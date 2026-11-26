import javax.swing.*;
import  javax.swing.tree.DefaultMutableTreeNode;
public class TreeExample1 {
    JFrame f;
    TreeExample1(){
        f = new JFrame();
        DefaultMutableTreeNode style = new DefaultMutableTreeNode("style");
        DefaultMutableTreeNode color = new DefaultMutableTreeNode("color");
        DefaultMutableTreeNode font = new DefaultMutableTreeNode("font");
        style.add(color);
        style.add(font);


        DefaultMutableTreeNode red = new DefaultMutableTreeNode("red");
        DefaultMutableTreeNode blue = new DefaultMutableTreeNode("blue");
        DefaultMutableTreeNode green = new DefaultMutableTreeNode("green");
        DefaultMutableTreeNode black = new DefaultMutableTreeNode("black");

        color.add(red);
        color.add(blue);
        color.add(black);
        color.add(green);

        JTree jt = new JTree(style);
        f.add(jt);
        f.setSize(1000,800);
        f.setVisible(true);



    }

    public static void main(String [] arg){
        new TreeExample1();
    }
    
}
