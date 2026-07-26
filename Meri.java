import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class FDemo extends JFrame implements ActionListener
{
	Container cn=getContentPane();
	CardLayout card;
		L login;
		M menu;
		Home home;
		
    FDemo()
	{
	    card=new CardLayout();
		setLayout(card);
		 home=new Home();
		login=new L();
		menu=new M(); 
		
		add("home",home);
		add("login",login);
		add("menu",menu);
		
		home.b1.addActionListener(this);
		login.b1.addActionListener(this);
		login.b2.addActionListener(this);
		}
		public void actionPerformed(ActionEvent e)
		{
			if(e.getSource()==home.b1)
			 {
				 card.show(cn,"login");
			 }
			 if(e.getSource()==login.b1)
			 {
				 card.show(cn,"menu");
			 }
			 if(e.getSource()==login.b2)
			 {
				 card.show(cn,"home");
			 }
		}}
		class Meri
		{
			public static void main(String args[])
			{
				 FDemo f1=new FDemo();
				 f1.setVisible(true);
				 f1.setBounds(100,100,500,500);
				 f1.setDefaultCloseOperation(f1.EXIT_ON_CLOSE);
			}
		}