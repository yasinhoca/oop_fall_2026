package hafta07_regex_gorsel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class form1 extends JFrame{
    private JTextArea textArea1;
    private JTextField textField1;
    private JButton BULButton;
    private JPanel panel;
    private JLabel lbl;

    form1(){
        add(panel);
        setTitle("Regex Form Uygulaması");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        BULButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = textArea1.getText();
                Pattern p = Pattern.compile(textField1.getText());
                Matcher m = p.matcher(s);
                int sayac = 0;
                while (m.find()) sayac++;
                lbl.setText(Integer.toString(sayac) + " adet pattern bulundu");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                form1 f = new form1();
                f.setVisible(true);
            }
        });
    }
}
