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
import java.time.*;
import java.time.format.*;
import Admin.*;

public class Signup_Admin implements ActionListener {
    private Container c;
    private JFrame frame;
    private JLabel username;
    private JLabel password;
    private JLabel confpassword;
    private JLabel email;
    private JTextField userField;
    private JTextField emailField;
    private JPasswordField passField;
    private JPasswordField confpassField;
    private JLabel fullName;
    private JTextField fullField;

    private ImageIcon on;
    private ImageIcon off;
    private JToggleButton toggleButton;
    private JToggleButton toggleButton2;
    private JButton exitButton;
	private JButton backButton;
    private JButton signup_logo;
    private JButton loginimg;

    private Cursor cursor;

    public Signup_Admin() {

        frame = new JFrame();
        frame.setBounds(50, 50, 1000, 650);
        frame.setTitle("Sign Up");
        frame.setLayout(null);
        frame.setVisible(true);
        c = frame.getContentPane();
       
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon icon = new ImageIcon("images/In apartment.png");
        frame.setIconImage(icon.getImage());
        frame.setLocationRelativeTo(null);

        cursor = new Cursor(Cursor.HAND_CURSOR);

        JLabel lo = new JLabel("SIGN UP");
        lo.setBounds(703, 10, 200, 30);
        Font loFont = new Font("Verdana", Font.BOLD, 22);
        lo.setFont(loFont);
        lo.setForeground(Color.RED);
        frame.add(lo);

        fullName = new JLabel("Full Name :");
        fullName.setBounds(635, 60, 150, 50);
        Font fullNameFont = new Font("Verdana", Font.PLAIN, 17);
        fullName.setFont(fullNameFont);
        fullName.setForeground(Color.BLUE);
        frame.add(fullName);

        fullField = new JTextField();
        fullField.setBounds(635, 100, 248, 30);
        Font fullFieldFont = new Font("Times New Roman", Font.PLAIN, 17);
        fullField.setFont(fullFieldFont);
        fullField.setOpaque(false);
        fullField.setForeground(Color.RED);
        fullField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        fullField.setBorder(redBorder);
        frame.add(fullField);

        username = new JLabel("User Name :");
        username.setBounds(635, 130, 150, 50);
        Font usernameFont = new Font("Verdana", Font.PLAIN, 17);
        username.setFont(usernameFont);
        username.setForeground(Color.BLUE);
        frame.add(username);

        userField = new JTextField();
        userField.setBounds(635, 170, 248, 30);
        Font userfieldFont = new Font("Times New Roman", Font.PLAIN, 17);
        userField.setFont(userfieldFont);
        userField.setOpaque(false);
        userField.setForeground(Color.RED);
        userField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder1 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        userField.setBorder(redBorder1);
        frame.add(userField);

        email = new JLabel("Phone Number :");
        email.setBounds(635, 200, 150, 50);
        Font emailFont = new Font("Verdana", Font.PLAIN, 17);
        email.setFont(emailFont);
        email.setForeground(Color.BLUE);
        frame.add(email);

        emailField = new JTextField();
        emailField.setBounds(635, 240, 248, 30);
        Font emailFieldFont = new Font("Times New Roman", Font.PLAIN, 17);
        emailField.setFont(emailFieldFont);
        emailField.setOpaque(false);
        emailField.setForeground(Color.RED);
        emailField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder2 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        emailField.setBorder(redBorder2);
        frame.add(emailField);

        password = new JLabel("Password :");
        password.setBounds(635, 270, 150, 50);
        Font passwordFont = new Font("Verdana", Font.PLAIN, 17);
        password.setFont(passwordFont);
        password.setForeground(Color.BLUE);
        frame.add(password);

        passField = new JPasswordField();
        passField.setBounds(635, 310, 212, 30);
        Font passfieldFont = new Font("Verdana", Font.PLAIN, 18);
        passField.setFont(passfieldFont);
        passField.setEchoChar('*');
        passField.setOpaque(false);
        passField.setForeground(Color.RED);
        passField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder3 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        passField.setBorder(redBorder3);
        frame.add(passField);

        confpassword = new JLabel("Confirm Password :");
        confpassword.setBounds(635, 340, 200, 50);
        Font cconfpasswordFont = new Font("Verdana", Font.PLAIN, 17);
        confpassword.setFont(cconfpasswordFont);
        confpassword.setForeground(Color.BLUE);
        frame.add(confpassword);

        confpassField = new JPasswordField();
        confpassField.setBounds(635, 380, 212, 30);
        Font confpassFieldFont = new Font("Verdana", Font.PLAIN, 18);
        confpassField.setFont(confpassFieldFont);
        confpassField.setEchoChar('*');
        confpassField.setOpaque(false);
        confpassField.setForeground(Color.RED);
        confpassField.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder4 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        confpassField.setBorder(redBorder4);
        frame.add(confpassField);

        ImageIcon singupImage = new ImageIcon("images/in signup.png");
        signup_logo = new JButton(singupImage);
        signup_logo.setBounds(712, 420, singupImage.getIconWidth(), singupImage.getIconHeight());
        signup_logo.setBackground(Color.black);
        signup_logo.setToolTipText("");
        signup_logo.setOpaque(false);
        signup_logo.setBorder(BorderFactory.createEmptyBorder());
        signup_logo.setCursor(cursor);
        frame.add(signup_logo);

        on = new ImageIcon("images/tg1.png");
        off = new ImageIcon("images/tg2.png");
        toggleButton = new JToggleButton(off);
        toggleButton.setBounds(845, 300, 40, 40);
        toggleButton.setBackground(Color.BLACK);
        toggleButton.setForeground(Color.BLACK);
        toggleButton.setOpaque(false);
        toggleButton.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder5 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        toggleButton.setBorder(redBorder5);
        frame.add(toggleButton);

        toggleButton2 = new JToggleButton(off);
        toggleButton2.setBounds(845, 370, 40, 40);
        toggleButton2.setBackground(Color.BLACK);
        toggleButton2.setForeground(Color.BLACK);
        toggleButton2.setOpaque(false);
        toggleButton2.setBorder(BorderFactory.createEmptyBorder());
        Border redBorder6 = BorderFactory.createMatteBorder(0, 0, 2, 0,Color.RED);
        toggleButton2.setBorder(redBorder6);
        frame.add(toggleButton2);

        JLabel login = new JLabel("Already have an account?");
        login.setBounds(642, 471, 200, 50);
        Font loginFont = new Font("Verdana", Font.PLAIN, 13);
        login.setFont(loginFont);
        login.setForeground(Color.RED);
        frame.add(login);

        ImageIcon loginb = new ImageIcon("images/in log-in2.png");
        loginimg = new JButton(loginb);
        loginimg.setBounds(820, 484, loginb.getIconWidth(), loginb.getIconHeight());
        loginimg.setBackground(Color.BLACK);
        loginimg.setOpaque(false);
        loginimg.setBorder(BorderFactory.createEmptyBorder());
        frame.add(loginimg);

        ImageIcon exit = new ImageIcon("images/in Exit.png");
        exitButton = new JButton(exit);
		exitButton.setToolTipText("Exit");
        exitButton.setBounds(900, 510, exit.getIconWidth(), exit.getIconHeight());
        exitButton.setBackground(Color.black);
        exitButton.setOpaque(false);
        exitButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(exitButton);
		
		ImageIcon backimg = new ImageIcon("images/in previous.png");
        backButton = new JButton(backimg);
		backButton.setToolTipText("Back");
        backButton.setBounds(590,535, backimg.getIconWidth(), backimg.getIconHeight());
        backButton.setBackground(Color.black);
        backButton.setOpaque(false);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        frame.add(backButton);
		
		ImageIcon background=new ImageIcon("images/in Signup Back.jpg");
        Image img=background.getImage();
        Image temp=img.getScaledInstance(570,780,Image.SCALE_SMOOTH);
        background=new ImageIcon(temp);
        JLabel back=new JLabel(background);
        back.setLayout(null);
        back.setBounds(0,0,570,780);
		frame.add(back);

        exitButton.addActionListener(this);
        loginimg.addActionListener(this);
		backButton.addActionListener(this);
        toggleButton.addActionListener(this);
        toggleButton2.addActionListener(this);
        signup_logo.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = passField.getText();
        String confpass = confpassField.getText();
        String name = fullField.getText();
        String em = emailField.getText();
        boolean userEmpty = user.isEmpty();
        boolean passEmpty = pass.isEmpty();
        boolean confEmpty = confpass.isEmpty();
        boolean nameEmpty = name.isEmpty();
        boolean emailEmpty = em.isEmpty();
        boolean check = pass.equals(confpass);
        long number = 0;
        int numcount = 0;

        try {

            number = Integer.parseInt(em);
            if (em.length() != 11)
                numcount++;
        } catch (Exception ex) {
            numcount = 1;
        }

        if (e.getSource() == signup_logo) {

            if (userEmpty == true || passEmpty == true || confEmpty == true || nameEmpty == true
                    || emailEmpty == true) {
                showMessageDialog(null, "Please fill all of the fields.", "Error!", JOptionPane.WARNING_MESSAGE);
            } else if (numcount > 0) {
                showMessageDialog(null, "Invalid Phone Number", " Error!", JOptionPane.WARNING_MESSAGE);
            } else if (check == false) {
                showMessageDialog(null, "Password is not matching", " Error!", JOptionPane.WARNING_MESSAGE);
            }

            else {
                try {
                    File file = new File(".\\files\\user_login.txt");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file, true);
                    BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                    PrintWriter printWriter = new PrintWriter(bufferedWriter);

                    LocalDateTime myDateObj = LocalDateTime.now();
                    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");

                    String timeAndDate = myDateObj.format(myFormatObj);

                    // User Login file checked
                    int totalLines = 0;
                    BufferedReader readFile = new BufferedReader(new FileReader(".\\files\\user_login.txt"));
                    while (readFile.readLine() != null) {
                        totalLines++;
                    }
                    readFile.close();

                    boolean userflag = false;

                    // for user
                    for (int i = 0; i < totalLines; i++) {
                        String line = Files.readAllLines(Paths.get(".\\files\\user_login.txt")).get(i);
                        if (line.equals("User Name : " + user)) {
                            userflag = true;
                            break;
                        }
                    }

                    
                    if (userflag == false) {
                        printWriter.println("===============================================");
                        printWriter.println("Full Name : " + name);
                        printWriter.println("User Name : " + user);
                        printWriter.println("Password : " + pass);
                        printWriter.println("Phone : " + em);
                        printWriter.println("Time & Date : " + timeAndDate);
                        printWriter.println("===============================================");
                        frame.setVisible(false);
                        new Login_Admin();

                    } else {
                        showMessageDialog(null, "User name already taken", "Warning", JOptionPane.WARNING_MESSAGE);
                    }

                    printWriter.close();

                } catch (Exception ex) {
                    System.out.print(ex);
                }

            }

        }

        else if (e.getSource() == toggleButton) {
            if (toggleButton.isSelected()) {
                toggleButton.setIcon(on);
                passField.setEchoChar((char) 0);
            } else {
                toggleButton.setIcon(off);
                passField.setEchoChar('*');
            }
        }

        else if (e.getSource() == toggleButton2) {
            if (toggleButton2.isSelected()) {
                toggleButton2.setIcon(on);
                confpassField.setEchoChar((char) 0);
            } else {
                toggleButton2.setIcon(off);
                confpassField.setEchoChar('*');
            }
        }

        else if (e.getSource() == loginimg) {
            frame.setVisible(false);
            new Login_Admin();
        }

        else if (e.getSource() == exitButton) {
            int yesORno = JOptionPane.showConfirmDialog(null, "Are you sure ?", "Alart!",
                    JOptionPane.YES_NO_OPTION);

            if (yesORno == 0) {
                System.exit(1);
            }
        }
		else if (e.getSource() == backButton) {
            frame.setVisible(false);
            new Login_Admin();
    }

 }
}