import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class M extends JPanel
{
    JTabbedPane tab;
	Insert ins;
	Search src;
	M()
	{
	setLayout(new BorderLayout());	
	tab=new JTabbedPane();
	ins=new Insert();
	src=new Search();
	
	
	tab.addTab("insert",ins);
	tab.addTab("search",src);
	
	add(tab);
	  }}
	  
	  class Insert extends JPanel implements ActionListener
	  {
		  JTextField t1,t2;
		  JButton b1,b2;
		  Insert()
		  {
			  setLayout(null);
			  t1=new JTextField();
			  t1.setBounds(200,200,100,20);
			  add(t1);
			  t2=new JTextField();
			  t2.setBounds(200,230,100,20);
			  add(t2);
			  
			  b1=new JButton("insert");
			  b1.setBounds(200,250,100,20);
			  add(b1);
			  
			  b1.addActionListener(this);
			  
			  
	  }
	  public void actionPerformed(ActionEvent e)
	  {
		  String s1=t1.getText();
		  String  s2=t2.getText();
		  try
		  {
			  Class.forName("com.mysql.cj.jdbc.Driver");
			  Connection con=DriverManager.getConnection("jdbc:mysql:///ajava68","root","root");
			  Statement st=con.createStatement();
			  st.executeUpdate("insert into shubhi values('"+s1+"','"+s2+"')");
			  JOptionPane.showMessageDialog(null,"data insert");
			  
			  con.close();
		  }
		  catch(Exception e1)
		  {
			  System.out.println(e1);
		  }
		  
	  }}
	  
	  class Search extends JPanel implements ActionListener
	  {
		  JTextField t1,t2;
		  JButton b1,b2;
		  Search()
		  {
			  setLayout(null);
			  t1=new JTextField();
			  t1.setBounds(200,200,100,20);
			  add(t1);
			  
			  t2=new JTextField();
			  t2.setBounds(200,230,100,20);
			  add(t2);
			  
			  
			  b1=new JButton("search");
			  b1.setBounds(350,200,100,20);
			  add(b1);
			  
		b1.addActionListener(this);
			  
			  
	  }
	  public void actionPerformed(ActionEvent e)
	  {
		  String s1=t1.getText();
		  String  s2=t2.getText();
		  try
		  {
			  Class.forName("com.mysql.cj.jdbc.Driver");
			  Connection con=DriverManager.getConnection("jdbc:mysql:///ajava68","root","root");
			  Statement st=con.createStatement();
			  ResultSet rs=st.executeQuery("Select * from shubhi where NAME='"+s1+"' ");
			  if(rs.next())
			  {
				  t2.setText(rs.getString(2));
			  }
			  
			  con.close();
		  }
		  catch(Exception e1)
		  {
			  System.out.println(e1);
		  }	  
	  }}