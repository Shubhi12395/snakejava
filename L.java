import javax.swing.*;
import java.awt.*;
class L extends JPanel
{
    JButton b1,b2;
	
     L()
	 {
	    setLayout(null);
	   b1=new JButton("login");
	   b1.setBounds(250,250,100,40);
	   add(b1);
	   
	   b2=new JButton("back");
	   b2.setBounds(400,250,100,40);
	   add(b2);
	   
	 }}