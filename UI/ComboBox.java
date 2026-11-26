import javax.swing.*;
public class ComboBox {
    JFrame f;
    ComboBox(){
        f=new JFrame("CombBox Example");
        String country[] = {"India","Aus","USA","England","south sudan"};
        JComboBox cb = new JComboBox(country);
        cb.setBounds(200, 90, 200, 20);
        f.add(cb);
        f.setLayout(null);
        f.setSize(1000,800);
        f.setVisible(true);

    }

    public static void main(String [] args){
        new ComboBox();
    }
}
