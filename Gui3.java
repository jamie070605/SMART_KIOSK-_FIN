import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.sound.sampled.*;

public class Gui3 extends JFrame implements ActionListener{
//-- theme colors/theme fonts--
   Color background = new Color(250, 240, 243);// gives an almost cream color, eliminates the greyish tone
   Color black = new Color(33, 33, 33); 
   Color Green = new Color(46, 126, 50);// not that harsh default green
   Color White = Color.WHITE;
   Font TFont = new Font("SansSerif", Font.BOLD, 22); //my favorite font, can be any readable font
   Font BFont = new Font("SansSerif", Font.BOLD, 14);
 // --for the order tracking--
        String yourname = "entering_guest";
        String monz = "";
         double totalCost = 0.0; // place holder for the added cost
 // for drop down
 JTextField nameField = new JTextField(15);// enough to display 15 characters
 JComboBox shakeDropdown; // displays the dropdown menu
 public void playHooray() {  // HOORAY you are clicking a button. will still run without sound (hopefully it works). 
         try {
          File hooraySound = new File("hooray.wav");
          AudioInputStream audioStream = AudioSystem.getAudioInputStream(hooraySound);
          Clip clip = AudioSystem.getClip();
          clip.open(audioStream);
          clip.start();
               }
   catch (Exception ex) {
      System.out.println("Could not play sound: " + ex.getMessage()); // if the audio does not exist
   }
   }
public Gui3() { // parent class
   setTitle("Burgers, Burgers, & Burgers"); // title for the window
   setSize(520, 580);
   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setLocationRelativeTo(null); // null means no parental component. this centers the window.
   StartScreen(); // starts the first window
   }
   //static String[] BurgerImages ={"burger.png", "triplecheeseburger.png", "baconcheeseburger.jpg"};
//static int choice;  
      public void menu() { //first window
         String yourname = JOptionPane.showInputDialog("Hello, please enter your name: ");   
         String hello = buildGreeting(yourname); //creates the greeting
         JOptionPane.showMessageDialog(null, hello); // the greeting will pop up on the center of the screen
         String SelectedBurger = DisplayMenu(); // the selected component will appear on the menu
         String Final = buildReceipt(yourname, SelectedBurger); // it's actively building your receipt based on your order
         JOptionPane.showMessageDialog(null, Final); 
            }
               public static String buildGreeting(String yourname) { // adds the name into the greeting, basically builds the greet
                  return "Welcome to Burgers, Burgers, & Burgers, " + yourname + "!";
                      }
   public static String DisplayMenu(){ //
   String[] youdecide = {"1 - The Burgers, Burgers, & Burger ($5.99)", "2 - Triple Cheeseburger ($6.99)", "3 - Bacon Burgers, Burgers, & burgers ($7.99)"};
   Object chosen = JOptionPane.showInputDialog(null, "Choose a burger: ", "Menu", JOptionPane.PLAIN_MESSAGE, null, youdecide, youdecide[0]);
   return (String) chosen;
   }
   public static String buildReceipt(String yourname, String selectedBurger){ // the burger you select gets added into the end of the order (window five)
      return "Customer " + yourname + "Selected Item : " + selectedBurger; // example : Customer Jamie , selected items: triple cheeseburger.
      }
public void StartScreen() { //second window
JPanel panel = new JPanel();
   panel.setBackground(background);
   panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
   panel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));
   
   JLabel title = new JLabel("Burgers, Burgers, & Burgers"); // will be centered in bold lettering!
   title.setFont(TFont);
   title.setForeground(black);
   title.setAlignmentX(Component.CENTER_ALIGNMENT); // pushed title to the center
   
   JButton StartBt = new JButton("Click here for menu."); // small button, a nice green. click on it for menu
   StartBt.setFont(BFont);
   StartBt.setBackground(Green);
   StartBt.setForeground(White);
   StartBt.setAlignmentX(Component.CENTER_ALIGNMENT); // centered with title
   StartBt.setActionCommand("START"); // first command for the nested switch statements 
   StartBt.addActionListener(this); //makes sure it actually follows it 
   
   panel.add(title);
   panel.add(Box.createVerticalStrut(40)); // pushes the start button in a nice spot, less cramped
   panel.add(StartBt); // nice start button
   
   setContentPane(panel); // this follows with a new screen
   revalidate(); // flows window smoothly, a recalculation of the window position
   repaint(); // colors flow nicely, refresh of graphics
}
public void MAINmenu() { // third screen
  JPanel panel = new JPanel();
   panel.setBackground(background);
   panel.setLayout(new BorderLayout(16, 16)); // avoids cramping
   panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // up, down, left, right. it avoids crampness and gives readability
   
   JLabel greeting = new JLabel("Welcome, " + yourname + "!!", JLabel.CENTER); //centers the greeting
   greeting.setFont(TFont);
   greeting.setForeground(black);
   panel.add(greeting, BorderLayout.NORTH); // pins greet to the top of the screen
   JPanel centerpanel = new JPanel(new GridLayout(1, 2, 15, 15)); // this leave burger and milkshake button at equal lengths, none are lop sided
   centerpanel.setBackground(background);
   // technically this whole section builds the two buttons in the menu
   JButton BURGERBUTTON = new JButton("1. Burgers"); // first button
   BURGERBUTTON.setFont(BFont);
   BURGERBUTTON.setBackground(White);
   BURGERBUTTON.setActionCommand("BURGER_MENU"); 
   BURGERBUTTON.addActionListener(this);
      JButton MILKBUTTON = new JButton("2. Milkshakes"); //second button
      MILKBUTTON.setFont(BFont);
      MILKBUTTON.setBackground(White);
      MILKBUTTON.setActionCommand("MILKSHAKE_MENU");
      MILKBUTTON.addActionListener(this);
      
      centerpanel.add(BURGERBUTTON); // centers the burger button to the left
      centerpanel.add(MILKBUTTON); // does the same, but instead of the left, it centers right
      panel.add(centerpanel, BorderLayout.CENTER); // equal length
      
  JButton CheckoutBT = new JButton("Checkout!"); // creates the huge checkout option at the bottom of window
  CheckoutBT.setFont(TFont);
  CheckoutBT.setBackground(Green);
  CheckoutBT.setForeground(White);
  CheckoutBT.setActionCommand("CHECKOUT");
  CheckoutBT.addActionListener(this);
  panel.add(CheckoutBT, BorderLayout.SOUTH); // bottom of the window
  
  setContentPane(panel); // next window
  revalidate();
   repaint();
   }
    //---MILKSHAKES--
  public void MilkshakeMenu(){ // milkshake menu shows three options. this is fourth screen
   JPanel panel = new JPanel();
   panel.setBackground(background);
   panel.setLayout(new BorderLayout(10, 10)); // there is a gap here by ten pixels
   panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // even spread of 20 pixels inside the window

   JLabel title = new JLabel("Choose a Milkshake", JLabel.CENTER); // centered, and huge
   title.setFont(TFont);
   title.setForeground(black);
   panel.add(title, BorderLayout.NORTH); // top of the window, the header
   
   JPanel listPanel = new JPanel(new GridLayout(3, 1, 10, 10));
   listPanel.setBackground(background);
   // buttons for clicking milkshake how fun
   JButton S1 = new JButton(" 1 - Strawberry milkshake ($2.99)", 
      new ImageIcon(new ImageIcon("strawberry.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH))); //smoothens images so it's not too blurry.
   S1.setBackground(background);
   S1.setActionCommand("MILKSHAKE_1"); // this is for the switch loop
   S1.addActionListener(this);
   
   JButton S2 = new JButton(" 2 - Vanilla milkshake ($2.99)", 
      new ImageIcon(new ImageIcon("Vanilla.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
   S2.setBackground(background);
   S2.setActionCommand("MILKSHAKE_2");
   S2.addActionListener(this);
   
   JButton S3 = new JButton(" 3 - Chocolate milkshake ($2.99)", 
      new ImageIcon(new ImageIcon("Chocolate milkshake.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
   S3.setBackground(background);
   S3.setActionCommand("MILKSHAKE_3");
   S3.addActionListener(this);
  //listPanel is where milkshake flavors are stacked and listed neatly hence the name "listPanel".
   listPanel.add(S1); 
   listPanel.add(S2);
   listPanel.add(S3);
   panel.add(listPanel, BorderLayout.CENTER); // centers it
   JButton BACK = new JButton("Back to menu..."); // choose this button so you can order more
   BACK.setFont(BFont);
   BACK.setActionCommand("BACK"); // switch statement reminder
   BACK.addActionListener(this);
   panel.add(BACK, BorderLayout.SOUTH); //this is in the bottom
  
   setContentPane(panel);
   revalidate();
   repaint();
   }
   public void CheckoutScreen(){ // fifth window, this shows you the final order!!!
   JPanel panel = new JPanel(new BorderLayout(10, 10));
   panel.setBackground(background);
   panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
   
   JLabel title = new JLabel("Your order", JLabel.CENTER); // so it will be at the top, centered in bold lettering.
   title.setFont(TFont);
   title.setForeground(black);
   panel.add(title, BorderLayout.NORTH);
   
      JPanel monzPanel = new JPanel();
      monzPanel.setBackground(background);
      monzPanel.setLayout(new BoxLayout(monzPanel, BoxLayout.Y_AXIS)); // lines the kiosk users name, items, and total vertically.
      
         JLabel nameLabel = new JLabel("Customer " + yourname); // this creates the first half needed for the checkout box
         nameLabel.setFont(BFont);
         JLabel itemLabel = new JLabel("Items: " + monz.replace("\n", " | ")); // example: ITEMS: strawberry milkshake | triple cheeseburger | vanilla shake
         itemLabel.setFont(BFont);
         JLabel totalLabel = new JLabel(String.format("TOTAL: $%.2f", totalCost)); // rounds it to a readable number, without it, it would be a along decimal 
         totalLabel.setFont(TFont);
         totalLabel.setForeground(black);
         monzPanel.add(nameLabel); 
         
         monzPanel.add(Box.createVerticalStrut(10)); // vertically aligns
         monzPanel.add(itemLabel); // adds items into the item section
         monzPanel.add(Box.createVerticalStrut(10)); 
         monzPanel.add(totalLabel); // adds total
         panel.add(monzPanel, BorderLayout.CENTER);
         
         JPanel BTPanel = new JPanel(new GridLayout(1, 2, 10, 10));
         BTPanel.setBackground(background);
         JButton BackBT = new JButton("Back to menu ..."); // this repeats because every window needs to have this
         BackBT.setFont(BFont);
         BackBT.setBackground(White);
         BackBT.setActionCommand("BACK");
         BackBT.addActionListener(this);
         
         JButton PayBT = new JButton("Pay Order"); // button on the bottom that takes you to checkout
         PayBT.setFont(BFont);
         PayBT.setBackground(White);
         PayBT.setActionCommand("PAY");
         PayBT.addActionListener(this);
         BTPanel.add(BackBT);
         BTPanel.add(PayBT);
         panel.add(BTPanel, BorderLayout.SOUTH); // rests at the bottom of the window
         
         setContentPane(panel); // moves on
         revalidate();
         repaint();
         }
 // burger
   public void BurberMenu(){ // very much a possible fourth window depending on if you pick milkshake or burger first
   JPanel panel = new JPanel();
   panel.setBackground(background);
   panel.setLayout(new BorderLayout(10, 10));
   panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // no cramping here

   JLabel title = new JLabel("Choose a burger", JLabel.CENTER);
   title.setFont(TFont);
   title.setForeground(black);
   panel.add(title, BorderLayout.NORTH); // this is in the top of the window
   
   JPanel listPanel = new JPanel(new GridLayout(3, 1, 10, 10));
   listPanel.setBackground(background);
   JButton B1 = new JButton(" 1 - The Burgers, Burgers, & Burgers ($5.99)", 
      new ImageIcon(new ImageIcon("burger.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH))); // smoothens the small burger images
   B1.setBackground(background);
   B1.setActionCommand("BURGER_1"); // place holder for the switch case
   B1.addActionListener(this);
   
   JButton B2 = new JButton(" 2 - Triple Cheeseburger ($6.99)", 
      new ImageIcon(new ImageIcon("cheeseburger.jpg").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
   B2.setBackground(background);
   B2.setActionCommand("BURGER_2"); // second burger option
   B2.addActionListener(this);
   
   JButton B3 = new JButton(" 3 - Bacon Burgers, Burgers, & Burgers ($7.99)", 
      new ImageIcon(new ImageIcon("baconcheeseburger.jpg").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
   B3.setBackground(background);
   B3.setActionCommand("BURGER_3"); // this is the third burger option in switch case
   B3.addActionListener(this);
   // a nice stack, very even
   listPanel.add(B1);
   listPanel.add(B2);
   listPanel.add(B3);
   panel.add(listPanel, BorderLayout.CENTER);
   // --dropdown menu--
   JPanel subPanel = new JPanel(new GridLayout(2, 1, 5, 5));
   subPanel.setBackground(background);
   // the dropdown menu has four options, you can choose to pick one OR not to pick one.
   JPanel dropdown1 = new JPanel();
   dropdown1.setBackground(background);
   JLabel subOptions = new JLabel("Add a milkshake for +$2.00?"); // subOptions is only in BURGERSMENU
   subOptions.setFont(BFont);
   
   shakeDropdown = new JComboBox(); // basic name holder for shakeDropdown menu (refer to pg 773 of JAVA textbook).
   shakeDropdown.addItem("I'm good.");
   shakeDropdown.addItem("Strawberry +$2.00."); // all the same price.
   shakeDropdown.addItem("Vanilla +$2.00.");
   shakeDropdown.addItem("Chocolate +$2.00.");
   
   dropdown1.add(shakeDropdown); // adds it to the windows.
   dropdown1.add(subOptions);
   
   JButton BACK = new JButton("Back to menu...");
   BACK.setFont(BFont);
   BACK.setActionCommand("BACK");
   BACK.addActionListener(this);
   
  subPanel.add(dropdown1);
  subPanel.add(BACK);
  panel.add(subPanel, BorderLayout.SOUTH);
  
  setContentPane(panel); // next window 
  revalidate();
   repaint();
          }
      @Override // this is where we begin our switch cases-- essentially a loop that will repeat until it breaks (refer to your static code).
      public void actionPerformed(ActionEvent e) {
      playHooray(); // WILL play Hooray when buttons are clicked.
      String command = e.getActionCommand(); // this is where the buttons have been stored and will begin to work
      
      switch(command) {
         case "START": // put you name, it will move into the mainmenu
         yourname = JOptionPane.showInputDialog("Hello, please enter your name!");
         MAINmenu();
         break;
       
      case "BURGER_MENU": // click on the burger button and you will be taken to burger menu
         BurberMenu();
         break; // moves on 
         
       case "MILKSHAKE_MENU": // click on milkshake button, you will go to milkshake menu
          MilkshakeMenu();
           break; // moves on
       
       case "CHECKOUT": // when you decide to check out, you'll go to the checkout screen
         CheckoutScreen();
            break;
       
       case "BURGER_1": // indicated button for option one for burgers
         addBurger("The Burger, Burger, Burger", 5.99);
         break; 
         
       case "BURGER_2": // stored place for triple cheeseburger if user presses ite
         addBurger("Triple Cheeseburger", 6.99);
         break;
       
       case "BURGER_3": 
         addBurger("Bacon Burger, Burger, Burger", 7.99);
         break;
       
       case "MILKSHAKE_1": // adds into the receipt. EX: you press the cheeseburger and decide to add a strawberry milkshake for $2.99 from the milkshake menu.
         monz = monz + "Strawberry milkshake - $2.99 \n";
         totalCost = totalCost + 2.99;
         JOptionPane.showMessageDialog(this, "Strawberry milkshake has been added.");
         MAINmenu(); //takes you to the menu
         break;
       
       case "MILKSHAKE_2":
       monz = monz + "Vanilla milkshake - $2.99 \n";
         totalCost = totalCost + 2.99;
         JOptionPane.showMessageDialog(this, "Vanilla milkshake has been added.");
         MAINmenu();
         break;
       
       case "MILKSHAKE_3":
       monz = monz + "Chocolate milkshake - $2.99 \n";
         totalCost = totalCost + 2.99;
         JOptionPane.showMessageDialog(this, "Chocolate milkshake has been added.");
         MAINmenu();
         break;
         
       case "BACK": // simple, you press back and go to the mainmenu
         MAINmenu();
         break;
         
       case "PAY": // you finish ordering here. the window closes.
         JOptionPane.showMessageDialog(this, "Thank you for ordering, " + yourname + "!!");
         System.exit(0); // clean exit.
         break;
         }
         }
  public void addBurger(String name, double price) { // this is essentially the combo, a nice 0.99 discount
   monz += name + " - $" + price + "\n"; // adds the combo to receipt
   totalCost += price; // this shows you the TOTAL cost of your order
      if (shakeDropdown != null) { // double checks if there is dropdown menu
         switch ((String) shakeDropdown.getSelectedItem()) {
         case "I'm good.": break; // no milkshake
         default:
            monz += " + " + shakeDropdown.getSelectedItem() + "\n"; // adds the milkshake
            totalCost += 2.00; // adds the combo charge
            break;
            }
            }
            JOptionPane.showMessageDialog(this, "Added to your order."); // lets you know the order has been added. 
            MAINmenu(); // you go back to menu
            } // this is where the program is set to begin.
            public static void main(String[] args) {
            Gui3 frame = new Gui3();
            frame.setVisible(true);
            }
            }
