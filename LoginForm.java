import java.awt.*;
import java.awt.event.*;

class LoginForm extends Frame implements ActionListener {

    Label l1, l2, msg;
    TextField t1,t2;
    Button b;

    LoginForm() {
        l1 = new Label("Username:");
        l1.setBounds(50, 50, 80, 30);

        l2 = new Label("Password:");
        l2.setBounds(50, 100, 80, 30);
       
        msg = new Label("");
        msg.setBounds(50, 200, 200, 30);

        t1 = new TextField();
        t1.setBounds(150, 50, 100, 30);


        t2 = new TextField();
        t2.setBounds(150, 100, 100, 30);
        t2.setEchoChar('*');
        
        b = new Button("Login");
        b.setBounds(100, 150, 80, 30);
       

        add(l1); add(t1);
        add(l2); add(t2);
        add(b); add(msg);

        b.addActionListener(this);

        // Close window properly
       
        setSize(300, 300);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = t1.getText();
        String pass = t2.getText();

        if (user.equals("Vivek") && pass.equals("4545")) {
            msg.setText("Login Successful");
        } else {
            msg.setText("Login Unsuccessful");
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}