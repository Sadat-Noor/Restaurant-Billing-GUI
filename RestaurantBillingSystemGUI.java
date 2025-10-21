package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class RestaurantBillingSystemGUI extends JFrame implements MouseListener, ActionListener {
    JPanel jp1;
    JLabel jl1, jl2, jl3, jl4, jl5, jl6, jl7, jl8;
    JLabel picBurger, picPizza, picPasta, picCoffee;
    JTextField jtf1, jtf2, jtf3, jtf4;
    JTextArea jta1;
    JButton jb1, jb2;
    Color pC, fC, bC, g, r;
    Font lF, tF;

    public RestaurantBillingSystemGUI() {
        super("RESTAURANT BILLING SYSTEM");
        setBounds(200, 50, 1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pC = new Color(220, 240, 255);
		fC = new Color(50, 50, 50);
        bC = new Color(70, 130, 180);
        g = new Color(46, 204, 113);
        r = new Color(231, 76, 60);

        jp1 = new JPanel();
        jp1.setLayout(null);
        jp1.setBackground(pC);
        add(jp1);

        jl1 = new JLabel("Gen Z Fast Food Restaurant", SwingConstants.CENTER);
        tF = new Font("Cambria", Font.BOLD, 26);
        jl1.setFont(tF);
        jl1.setBounds(0, 10, 980, 40);
        jl1.setForeground(fC);
        jp1.add(jl1);

        ImageIcon burgerIcon = new ImageIcon(getClass().getResource("/Images/burger.png"));
        picBurger = new JLabel(burgerIcon);
        picBurger.setBounds(30, 75, 60, 60);
        jp1.add(picBurger);

        jl2 = new JLabel("Burger ($5):");
        lF = new Font("Cambria", Font.BOLD, 14);
        jl2.setFont(lF);
        jl2.setBounds(100, 90, 120, 25);
        jp1.add(jl2);
        jtf1 = new JTextField();
        jtf1.setBounds(220, 90, 80, 25);
        jp1.add(jtf1);

        ImageIcon pizzaIcon = new ImageIcon(getClass().getResource("/Images/pizza.png"));
        picPizza = new JLabel(pizzaIcon);
        picPizza.setBounds(30, 155, 60, 60);
        jp1.add(picPizza);

        jl3 = new JLabel("Pizza ($8):");
        jl3.setFont(lF);
        jl3.setBounds(100, 170, 120, 25);
        jp1.add(jl3);
        jtf2 = new JTextField();
        jtf2.setBounds(220, 170, 80, 25);
        jp1.add(jtf2);

        ImageIcon pastaIcon = new ImageIcon(getClass().getResource("/Images/pasta.png"));
        picPasta = new JLabel(pastaIcon);
        picPasta.setBounds(30, 240, 60, 60);
        jp1.add(picPasta);

        jl4 = new JLabel("Pasta ($6):");
        jl4.setFont(lF);
        jl4.setBounds(100, 245, 120, 25);
        jp1.add(jl4);
        jtf3 = new JTextField();
        jtf3.setBounds(220, 250, 80, 25);
        jp1.add(jtf3);

        ImageIcon coffeeIcon = new ImageIcon(getClass().getResource("/Images/coffee.png"));
        picCoffee = new JLabel(coffeeIcon);
        picCoffee.setBounds(30, 315, 60, 60);
        jp1.add(picCoffee);

        jl5 = new JLabel("Coffee ($3):");
        jl5.setFont(lF);
        jl5.setBounds(100, 330, 120, 25);
        jp1.add(jl5);
        jtf4 = new JTextField();
        jtf4.setBounds(220, 330, 80, 25);
        jp1.add(jtf4);

        jb1 = new JButton("Generate Bill");
        jb1.setBounds(80, 410, 150, 35);
        jb1.setBackground(bC);
        jb1.setForeground(Color.WHITE);
        jb1.setFocusPainted(false);
        jb1.addActionListener(this);
        jb1.addMouseListener(this);
        jp1.add(jb1);

        jb2 = new JButton("Clear");
        jb2.setBounds(250, 410, 100, 35);
        jb2.setBackground(bC);
        jb2.setForeground(Color.WHITE);
        jb2.setFocusPainted(false);
        jb2.addActionListener(this);
        jb2.addMouseListener(this);
        jp1.add(jb2);

        jl6 = new JLabel("Bill Summary:");
        jl6.setFont(lF);
        jl6.setBounds(30, 470, 120, 25);
        jp1.add(jl6);

        jta1 = new JTextArea();
        jta1.setFont(new Font("Monospaced", Font.PLAIN, 14));
        jta1.setEditable(false);
        JScrollPane jsp1 = new JScrollPane(jta1);
        jsp1.setBounds(400, 80, 550, 520);
        jp1.add(jsp1);

        jl7 = new JLabel("Tax: 10%");
        jl7.setFont(lF);
        jl7.setBounds(30, 510, 120, 25);
        jp1.add(jl7);

        jl8 = new JLabel("Data saved in /Data/bills.txt");
        jl8.setFont(new Font("Cambria", Font.ITALIC, 13));
        jl8.setBounds(30, 620, 300, 25);
        jp1.add(jl8);
    }

    public void mouseClicked(MouseEvent me) {}
    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == jb1)
            jb1.setBackground(g);
        else if (me.getSource() == jb2)
            jb2.setBackground(r);
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == jb1)
            jb1.setBackground(bC);
        else if (me.getSource() == jb2)
            jb2.setBackground(bC);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == jb1) {
            try {
                int burger = parse(jtf1.getText());
                int pizza = parse(jtf2.getText());
                int pasta = parse(jtf3.getText());
                int coffee = parse(jtf4.getText());

                if (burger < 0 || pizza < 0 || pasta < 0 || coffee < 0) {
                    JOptionPane.showMessageDialog(this, "Negative numbers are not allowed!");
                    return;
                }

                double total = (burger * 5) + (pizza * 8) + (pasta * 6) + (coffee * 3);
                double tax = total * 0.10;
                double grand = total + tax;

                jta1.setText(
                    " ===================== RESTAURANT BILL ===================== \n" +
                    "	Food Item: Burger ($5) x Quantity: (" + burger + ") = $" + (burger * 5) + "\n" +
                    "	Food Item: Pizza  ($8) x Quantity: (" + pizza + ") = $" + (pizza * 8) + "\n" +
                    "	Food Item: Pasta  ($6) x Quantity: (" + pasta + ") = $" + (pasta * 6) + "\n" +
                    "	Food Item: Coffee ($3) x Quantity: (" + coffee + ") = $" + (coffee * 3) + "\n" +
                    " ----------------------------------------------------------- \n" +
                    "	Total: $" + total + "\n" +
                    "	Tax (10%): $" + tax + "\n" +
                    "	Grand Total: $" + grand + "\n" +
                    " ----------------------------------------------------------- \n" +
                    "		Thank you for dining with us!\n"
                );

                try {
                    File file = new File("./Data/bills.txt");
                    if (!file.exists()) {
                        file.getParentFile().mkdirs();
                        file.createNewFile();
                    }

                    try (FileWriter fw = new FileWriter(file, true);
                         BufferedWriter bw = new BufferedWriter(fw);
                         PrintWriter pw = new PrintWriter(bw)) {

                        pw.println("========== RESTAURANT BILL ==========");
                        pw.println("Burger: " + burger);
                        pw.println("Pizza: " + pizza);
                        pw.println("Pasta: " + pasta);
                        pw.println("Coffee: " + coffee);
                        pw.println("Total: $" + total + " | Tax: $" + tax + " | Grand Total: $" + grand);
                        pw.println("--------------------------------------");
                    }

                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Error writing to file!");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
            }
        } else if (ae.getSource() == jb2) {
            jtf1.setText("");
            jtf2.setText("");
            jtf3.setText("");
            jtf4.setText("");
            jta1.setText("");
        }
    }

    private int parse(String text) {
        if (text.trim().isEmpty()) return 0;
        return Integer.parseInt(text.trim());
    }  
}
