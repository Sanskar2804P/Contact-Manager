import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import net.proteanit.sql.*;

class MP extends JFrame {
    JButton jbl = new JButton();
    JPanel pln = new JPanel();
    JTable table = new JTable();
    JTextField tf1 = new JTextField(35);
    JTextField tf2 = new JTextField(35);
    JTextField tf3 = new JTextField(35);
    JTextField tf4 = new JTextField(35);
    JLabel label = new JLabel(new ImageIcon("logo.png"));
    JLabel lb1 = new JLabel("Enter Name : ");
    JLabel lb2 = new JLabel("Enter Mobile_No:");
    JLabel lb3 = new JLabel("Enter Address : ");
    JLabel lb4 = new JLabel("Enter Email_ID : ");
    JButton ins = new JButton("Add Record");
    JButton del = new JButton("Delete Record");
    JButton res = new JButton("Reset");
    JButton search = new JButton("Search Record");
    JButton fav = new JButton("Add to Favourite");
    JTextArea ta = new JTextArea(); // use to display records
    JScrollPane forfav = new JScrollPane(ta);
    Connection conn = null;
    PreparedStatement ps = null;
    Statement stmt = null;
    public static final Color BGCOLOR = new Color(38,41,43);
    public static final Color BTN_COLOR = new Color(95,122,219);

 MP() {
	 lb1.setForeground(Color.WHITE);
	 lb2.setForeground(Color.WHITE);
	 lb3.setForeground(Color.WHITE);
	 lb4.setForeground(Color.WHITE);

	 ins.setBackground(BTN_COLOR);
	 del.setBackground(BTN_COLOR);
	 res.setBackground(BTN_COLOR);
	 search.setBackground(BTN_COLOR);

	 ins.setForeground(Color.WHITE);
	 del.setForeground(Color.WHITE);
	 res.setForeground(Color.WHITE);
	 search.setForeground(Color.WHITE);

	 pln.setBackground(BGCOLOR);
     table.setBackground(BGCOLOR);
     ta.setBackground(BGCOLOR);
     ta.setForeground(Color.WHITE);

setSize(1366,768);
 setTitle("My Contacts...!");
 getContentPane().setBackground(BGCOLOR);
 // design GUI for database
 JTabbedPane tp = new JTabbedPane();
 tp.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 add(tp);
 JPanel favp = new JPanel();
 favp.setBackground(BGCOLOR);
 favp.setLayout(new BorderLayout());
 JPanel p1 = new JPanel();
 p1.setBackground(BGCOLOR);
 p1.setLayout(new BorderLayout());
 JPanel center = new JPanel();
 center.setBackground(BGCOLOR);
 center.setLayout(null);
 lb1.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 lb2.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 lb3.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 lb4.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 tf1.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
tf2.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
tf3.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 tf4.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
 label.setBounds(550,30, 255, 255);
 lb1.setBounds(400, 250, 350, 40);
 tf1.setBounds(650, 250, 350, 40);
 lb2.setBounds(400, 300, 350, 40);
 tf2.setBounds(650, 300, 350, 40);
 lb3.setBounds(400, 350, 350, 40);
 tf3.setBounds(650, 350, 350, 40);
 lb4.setBounds(400, 400, 350, 40);
 tf4.setBounds(650, 400, 350, 40);
 center.add(label);
 center.add(lb1);
 center.add(tf1);
 center.add(lb2);
 center.add(tf2);
 center.add(lb3);
 center.add(tf3);
 center.add(lb4);
 center.add(tf4);
 p1.add(center, "Center");
 JPanel south = new JPanel();
south.setBackground(BGCOLOR);
 south.add(ins);
 south.add(del);
 south.add(search);
 south.add(res);
ins.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
del.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
search.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
res.setFont(new Font("Arial", Font.PLAIN+Font.BOLD, 25));
table.setFont(new Font("Arial", Font.PLAIN+Font.BOLD,18));
table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 18));
p1.add(south, "South");
 tp.addTab("Contacts", p1);
 tp.addTab("Favourites",favp);
favp.add(forfav);
forfav.setBackground(BGCOLOR);

jbl= new JButton("Add to Favourite");
jbl.setFont(new Font("Arial", Font.PLAIN+Font.BOLD,15));
jbl.setBackground(BTN_COLOR);
jbl.setForeground(Color.WHITE);
 pln.add(jbl);
 JPanel p3 = new JPanel();

 pln.setLayout(new FlowLayout());
 p3.setLayout(new BorderLayout());
 JScrollPane sp = new JScrollPane(table);

 p3.add(sp,"Center");
 p3.setBackground(BGCOLOR);
 table.setBackground(BGCOLOR);
 table.setForeground(Color.WHITE);
 sp.getViewport().setBackground(BGCOLOR);

 JLabel ac = new JLabel("All Contacts",JLabel.CENTER);
 ac.setForeground(Color.WHITE);
 ac.setFont(new Font("Arial",Font.PLAIN+Font.BOLD+Font.ITALIC, 45));
 p3.add(ac,"North");
 p3.add(pln,"South");
 ta.setEditable(false);
 ta.setFont(new Font("Segoe UI", Font.PLAIN, 20));
 tp.addTab("Show Contacts", p3);
 // establish connection with database
 String url = "jdbc:mysql://localhost:3306/Contacts";
 String user = "root";
 String password = "";
 try {
  Driver d= new com.mysql.cj.jdbc.Driver();
  DriverManager.registerDriver(d);
  System.out.println("Driver is registered");
  conn = DriverManager.getConnection(url, user, password);
  }
  catch (Exception e) {
  System.out.println(e);
 }
 display_records();
 display_update();
 ins.addActionListener(new ActionListener() {
 public void actionPerformed(ActionEvent e){
 try {
if (tf1.getText().trim().isEmpty()|| tf2.getText().trim().isEmpty()
||tf3.getText().trim().isEmpty()||
tf4.getText().trim().isEmpty()) {
JOptionPane.showMessageDialog(null, "Feilds are empty !");
 }
 String pno = tf2.getText().trim();
 long no = Long.parseLong(pno);
 System.out.println(no);
 int len = pno.length();
 System.out.println(len);
 String vemail = tf4.getText();
 if (len < 10 || len > 10) {
 JOptionPane.showMessageDialog(null, "Number must be 10 digits ! ");
 }
 else if (!vemail.contains("@gmail.com")) {
JOptionPane.showMessageDialog(null, "Enter valid Email ! ");
 }
 else{
 ps = conn.prepareStatement("Insert into details values(?,?,?,?,?)");
 ps.setString(1, tf1.getText().trim());
 ps.setLong(2, no);
 ps.setString(3,tf3.getText());
 ps.setString(4, tf4.getText());
 ps.setBoolean(5, false);
 int x = ps.executeUpdate();

 if (x >= 1)
JOptionPane.showMessageDialog(null, "Contact is Added Successfully ! ");
 display_records();
 tf1.setText("");
 tf2.setText("");
 tf3.setText("");
 tf4.setText("");
}
 }
catch (Exception ex) {
 System.out.println(ex);
 }
 }
 });
 // to reset data
 res.addActionListener(new ActionListener() {
 public void actionPerformed(ActionEvent e) {
 tf1.setText("");
 tf2.setText("");
 tf3.setText("");
 tf4.setText("");
 }
 });
 // delete record from the table whenever button is clicked
 del.addActionListener(new ActionListener() {
 public void actionPerformed(ActionEvent e) {
 String str = JOptionPane.showInputDialog("Enter the name wish to delete : ");
 try {
 ps = conn.prepareStatement("delete from details where Name=?");
 ps.setString(1, str);
 int x = ps.executeUpdate();
 if (x >= 1){
JOptionPane.showMessageDialog(null, "Contact is Deleted Successfully !");}
else {
JOptionPane.showMessageDialog(null, "No record found with the name: "+str,"No Record Found", JOptionPane.WARNING_MESSAGE);
}
 display_records();
 } catch (Exception ex) {
 System.out.println(ex);
 }
 }
 });
 jbl.addActionListener(new ActionListener() {
 public void actionPerformed(ActionEvent e) {
try {
String s = JOptionPane.showInputDialog("Enter the name wish to search : ");
ps = conn.prepareStatement("Update details set Favourites=true where Name=?");
 ps.setString(1, s.trim());
 int x = ps.executeUpdate();
 if (x >= 1)
JOptionPane.showMessageDialog(null, "Added to Favourite Successfully");
 tf1.setText("");
 display_update();
}
catch (Exception ex) {
 System.out.println(ex);
 }
 }
 });

 search.addActionListener(new ActionListener() {

	 		public void actionPerformed(ActionEvent e){

					search_method();
			}
	 });
}

    void display_records() {
        ta.setText("");
        try {
            stmt = conn.createStatement();
            ResultSet rss = stmt.executeQuery("select Name,Mobile_No,Email_Id,Address from details");
            table.setModel(DbUtils.resultSetToTableModel(rss));
            table.setRowHeight(25);
            ta.append("NAME\tMobile_No.\tAddress\tEmail_ID\n\r");
            ta.append(
                    "---------------------------------------------------------------------------------------------------------------\n\r");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void display_update() {
        ta.setText("");
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from details where Favourites=1");
            ta.append("NAME\tMobile_No.\tAddress\tEmail_ID\n\r");
            ta.append(
                    "---------------------------------------------------------------------------------------------------------------\n\r");
            while (rs.next())
                ta.append(rs.getString(1) + "\t" + rs.getLong(2) + "\t" + rs.getString(3) + "\t" + rs.getString(4)
                        + "\n\r");
            ta.append(
                    "--------------------------------------------------------------------------------------------------------------\n\r");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void search_method() {

		String inputName = JOptionPane.showInputDialog(this, "Enter the name to search:");
		        if (inputName != null && !inputName.trim().isEmpty()) {
		            try {
		                // Prepare SQL query to search for the given name
		                String query = "SELECT Name, Mobile_No, Email_Id, Address FROM details WHERE Name = ?";
		                ps = conn.prepareStatement(query);
		                ps.setString(1, inputName.trim());

		                ResultSet rs = ps.executeQuery();

		                // Check if the record exists
		                if (rs.next()) {
		                    // Retrieve the details
		                    String name = rs.getString("Name");
		                    long mobileNo = rs.getLong("Mobile_No");
		                    String email = rs.getString("Email_Id");
		                    String address = rs.getString("Address");

		                    // Display the details in a dialog box
		                    String message = "Name: " + name + "\nMobile No: " + mobileNo + "\nEmail: " + email + "\nAddress: " + address;
		                    JOptionPane.showMessageDialog(this, message, "Record Found", JOptionPane.INFORMATION_MESSAGE);
		                } else {
		                    JOptionPane.showMessageDialog(this, "No record found with the name: " + inputName, "No Record Found", JOptionPane.WARNING_MESSAGE);
		                }
		            } catch (SQLException ex) {
		                ex.printStackTrace();
		                JOptionPane.showMessageDialog(this, "Error occurred while searching the database.", "Error", JOptionPane.ERROR_MESSAGE);
		            }
		        } else {
		            JOptionPane.showMessageDialog(this, "Name input cannot be empty!", "Input Error", JOptionPane.WARNING_MESSAGE);
		        }
	}

    public static void main(String[] args) {
        MP f = new MP();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
