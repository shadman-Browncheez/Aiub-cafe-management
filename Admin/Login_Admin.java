package Admin;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.io.*;
import java.nio.file.*;
import Admin.*;

public class Login_Admin implements ActionListener {
    private JFrame frame;
    private JLabel username;
    private JLabel password;
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    private JButton forgot;
    private JButton signup;
    private JButton exitButton;
    private JButton skipButton;
    private ImageIcon on;
    private ImageIcon off;
    private JToggleButton toggleButton;
    private Container c;
    private ImageIcon welcome;
    private Cursor cursor;
    protected static boolean loginFlag;
    public static String USERNAME;
    protected static String fullName;
    protected static String oldPassword;
    protected static String phoneNumber;
    protected static String fullUsername;

    public Login_Admin() {
        loginFlag = false;
        frame = new JFrame();

        ImageIcon icon = new ImageIcon("images/In apartment.png");
        frame.setIconImage(icon.getImage());
        frame.setLocationRelativeTo(null);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        welcome = new ImageIcon("images/in Logo.jpg");
        JLabel imgLabel = new JLabel(welcome);
        imgLabel.setBounds(637, 20, welcome.getIconWidth(), welcome.getIconHeight());
        frame.add(imgLabel);
		
	
		

        JLabel lo = new JLabel("Log in");
        lo.setBounds(700, 140, 200, 30);
        Font loFont = new Font("DIALOG", Font.BOLD, 24);
        lo.setFont(loFont);
        lo.setForeground(Color.RED);
        frame.add(lo);

        username = new JLabel("Username");
        username.setBounds(620, 200, 200, 30);
        Font usernameFont = new Font("Verdana", Font.PLAIN, 18);
        username.setFont(usernameFont);
        username.setForeground(Color.BLUE);
        frame.add(username);

        userField = new JTextField();
        userField.setBounds(620, 235, 236, 30);
        Font userfieldFont = new Font("DIALOG", Font.PLAIN, 17);
        userField.setFont(userfieldFont);
        userField.setOpaque(false);
        userField.setForeground(Color.RED);
        userField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        userField.setBorder(redBorder);
        frame.add(userField);

        password = new JLabel("Password");
        password.setBounds(620, 275, 200, 30);
        Font passwordFont = new Font("Verdana", Font.PLAIN, 18);
        password.setFont(passwordFont);
        password.setForeground(Color.BLUE);
        frame.add(password);

        passField = new JPasswordField();
        passField.setBounds(620, 310, 212, 30);
        Font passfieldFont = new Font("Verdana", Font.PLAIN, 17);
        passField.setFont(passfieldFont);
        passField.setOpaque(false);
        passField.setForeground(Color.RED);
        passField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder2 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        passField.setBorder(redBorder2);
        passField.setEchoChar('*');
        frame.add(passField);

        forgot = new JButton("Forgotten Password ?");
        forgot.setBounds(648, 343, 160, 19);
        Font forgotFont = new Font("Monospace", Font.BOLD, 11);
        forgot.setBorder(BorderFactory.createEmptyBorder());
        forgot.setFont(forgotFont);
        forgot.setOpaque(false);
        forgot.setForeground(Color.RED);
        forgot.setOpaque(false);
        forgot.setBackground(Color.BLACK);
        frame.add(forgot);
        forgot.setCursor(cursor);

      

        on = new ImageIcon("images/tg1.png");
        off = new ImageIcon("images/tg2.png");
        toggleButton = new JToggleButton(off);
        toggleButton.setBounds(825, 300, 40, 40);
        toggleButton.setBackground(Color.BLACK);
        toggleButton.setForeground(Color.BLACK);
        toggleButton.setOpaque(false);
        toggleButton.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder3 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        toggleButton.setBorder(redBorder3);
        frame.add(toggleButton);

        ImageIcon loginb = new ImageIcon("images/in log-in2.png");
        loginButton = new JButton(loginb);
        loginButton.setBounds(650, 370, loginb.getIconWidth(), loginb.getIconHeight());
        loginButton.setBackground(Color.BLACK);
        loginButton.setOpaque(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder());
        loginButton.setCursor(cursor);
        frame.add(loginButton);
		loginButton.setCursor(cursor);
		
		


        ImageIcon exit = new ImageIcon("images/in Exit.png");
        exitButton = new JButton(exit);
		exitButton.setToolTipText("Exit");
        exitButton.setBounds(735,630, exit.getIconWidth(), exit.getIconHeight());
        exitButton.setBackground(Color.black);
        exitButton.setOpaque(false);
        exitButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(exitButton);
        exitButton.setCursor(cursor);

        ImageIcon singupImage = new ImageIcon("images/in signup.png");
        signup = new JButton(singupImage);
        signup.setBounds(790, 370, singupImage.getIconWidth(), singupImage.getIconHeight());
        signup.setBackground(Color.black);
        signup.setOpaque(false);
        signup.setBorder(BorderFactory.createEmptyBorder());
        frame.add(signup);
        signup.setCursor(cursor);
		
		

		
		ImageIcon background=new ImageIcon("images/in back login.jpg");
        Image img=background.getImage();
        Image temp=img.getScaledInstance(570,780,Image.SCALE_SMOOTH);
        background=new ImageIcon(temp);
        JLabel back=new JLabel(background);
        back.setLayout(null);
        back.setBounds(0,0,570,780);
		frame.add(back);

        toggleButton.addActionListener(this);
        signup.addActionListener(this);
        exitButton.addActionListener(this);
        loginButton.addActionListener(this);
        forgot.addActionListener(this);
		
		 frame.setBounds(50, 50, 1000, 780);
        frame.setTitle("Login");
        frame.setLayout(null);
        frame.setVisible(true);
        c = frame.getContentPane();
     
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = passField.getText();
        boolean userEmpty = user.isEmpty();
        boolean passEmpty = pass.isEmpty();

        if (e.getSource() == toggleButton) {
            if (toggleButton.isSelected()) {
                toggleButton.setIcon(on);
                passField.setEchoChar((char) 0);
            } else {
                toggleButton.setIcon(off);
                passField.setEchoChar('*');
            }
        }

        else if (e.getSource() == signup) {
            frame.setVisible(false);
            new Signup_Admin();
        }

        

        else if (e.getSource() == exitButton) {
            int yesORno = JOptionPane.showConfirmDialog(null, "Are you sure ?", "Alart!",
                    JOptionPane.YES_NO_OPTION);

            if (yesORno == 0) {
                System.exit(1);
            }
        }

        else if (e.getSource() == loginButton) {
            if (userEmpty == true || passEmpty == true) {
                showMessageDialog(null, "Please fill all of the fields.", "Warning!", JOptionPane.WARNING_MESSAGE);
            }

            else {
                boolean userbool = false;
               
                try {
                    
                    String uname = "User Name : " + user;
                    String pin = "Password : " + pass;

                  

                    // for user
                    if (userbool == false) {
                        File userfile = new File(".\\files\\user_login.txt");
                        if (userfile.exists()) {
                            BufferedReader readFile = new BufferedReader(new FileReader(".\\files\\user_login.txt"));
                            int totalLines = 0;
                            while (readFile.readLine() != null) {
                                totalLines++;
                            }
                            readFile.close();

                            // for user login
                            for (int i = 0; i < totalLines; i++) {

                                String line = Files.readAllLines(Paths.get(".\\files\\user_login.txt")).get(i);
                                if (line.equals(uname)) {
                                    String line2 = Files.readAllLines(Paths.get(".\\files\\user_login.txt"))
                                            .get((i + 1));
                                    if (line2.equals(pin)) {

                                        loginFlag = true;
                                        userbool = true;
                                        USERNAME = user;

                                        fullName = Files.readAllLines(Paths.get(".\\files\\user_login.txt")).get(i - 1);
                                        phoneNumber = Files.readAllLines(Paths.get(".\\files\\user_login.txt"))
                                                .get(i + 2);
                                        oldPassword = Files.readAllLines(Paths.get(".\\files\\user_login.txt"))
                                                .get(i + 1);
                                        fullUsername = uname;

                                        File file3 = new File(".\\files\\" + USERNAME + "_Homes.txt");
                                        if (!file3.exists()) {
                                            file3.createNewFile();
                                        }

                                        frame.setVisible(false);
                                        
										new AdminOption();
										 
										 //dispose();

                                        break;
                                    } else {
                                        userbool = false;
                                    }
                                } else {
                                    userbool = false;
                                }
                            }
                        } else {
                            userbool = false;
                        }
                    }
                    if (userbool == false) {
                        showMessageDialog(null, "Invalid Name or Password!", "Warning!", JOptionPane.WARNING_MESSAGE);
                    }

                }

                catch (Exception ex) {
                    if (userbool == false) {
                        showMessageDialog(null, "Invalid Name or Password!", "Warning!", JOptionPane.WARNING_MESSAGE);
                    }
                }

            }
        } else if (e.getSource() == forgot) {
            frame.setVisible(false);
            new ForgetPass_Admin();
        }

    }

    public static boolean getloginFlag() {
        return loginFlag;
    }
	

}