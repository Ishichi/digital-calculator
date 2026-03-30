import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

public class Calculator extends JFrame implements ActionListener {

    JPanel output = new JPanel();

    ImageIcon del = new ImageIcon("delete.png");

    JButton one = new JButton();
    JButton two = new JButton();
    JButton three = new JButton();
    JButton four = new JButton();
    JButton five = new JButton();
    JButton six = new JButton();
    JButton seven = new JButton();
    JButton eight = new JButton();
    JButton nine = new JButton();
    JButton zero = new JButton();

    JButton acBtn = new JButton();
    JButton delBtn = new JButton();
    JButton percent = new JButton();
    JButton divideBtn = new JButton();
    JButton timesBtn = new JButton();
    JButton minusBtn = new JButton();
    JButton plusBtn = new JButton();
    JButton equalsBtn = new JButton();
    JButton pointBtn = new JButton();

    JLabel numberhldr = new JLabel();

    // === OPERATION VARIABLES ===
    double num1 = 0;
    double num2 = 0;
    String operator = "";
    boolean startNew = true;

    Calculator() {

        one.setBounds(0, 300, 125, 100);
        one.setText("1");
        one.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        one.setBackground(new ColorUIResource(0xD3D3D3));
        one.setCursor(new Cursor(Cursor.HAND_CURSOR));
        one.setFocusable(false);
        one.addActionListener(this);
        this.add(one);

        two.setBounds(125, 300, 125, 100);
        two.setText("2");
        two.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        two.setBackground(new ColorUIResource(0xD3D3D3));
        two.setCursor(new Cursor(Cursor.HAND_CURSOR));
        two.setFocusable(false);
        two.addActionListener(this);
        this.add(two);

        three.setBounds(250, 300, 125, 100);
        three.setText("3");
        three.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        three.setBackground(new ColorUIResource(0xD3D3D3));
        three.setCursor(new Cursor(Cursor.HAND_CURSOR));
        three.setFocusable(false);
        three.addActionListener(this);
        this.add(three);

        four.setBounds(0, 400, 125, 100);
        four.setText("4");
        four.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        four.setBackground(new ColorUIResource(0xD3D3D3));
        four.setCursor(new Cursor(Cursor.HAND_CURSOR));
        four.setFocusable(false);
        four.addActionListener(this);
        this.add(four);

        five.setBounds(125, 400, 125, 100);
        five.setText("5");
        five.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        five.setBackground(new ColorUIResource(0xD3D3D3));
        five.setCursor(new Cursor(Cursor.HAND_CURSOR));
        five.setFocusable(false);
        five.addActionListener(this);
        this.add(five);

        six.setBounds(250, 400, 125, 100);
        six.setText("6");
        six.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        six.setBackground(new ColorUIResource(0xD3D3D3));
        six.setCursor(new Cursor(Cursor.HAND_CURSOR));
        six.setFocusable(false);
        six.addActionListener(this);
        this.add(six);

        seven.setBounds(0, 500, 125, 100);
        seven.setText("7");
        seven.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        seven.setBackground(new ColorUIResource(0xD3D3D3));
        seven.setCursor(new Cursor(Cursor.HAND_CURSOR));
        seven.setFocusable(false);
        seven.addActionListener(this);
        this.add(seven);

        eight.setBounds(125, 500, 125, 100);
        eight.setText("8");
        eight.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        eight.setBackground(new ColorUIResource(0xD3D3D3));
        eight.setCursor(new Cursor(Cursor.HAND_CURSOR));
        eight.setFocusable(false);
        eight.addActionListener(this);
        this.add(eight);

        nine.setBounds(250, 500, 125, 100);
        nine.setText("9");
        nine.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        nine.setBackground(new ColorUIResource(0xD3D3D3));
        nine.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nine.setFocusable(false);
        nine.addActionListener(this);
        this.add(nine);

        zero.setBounds(0, 600, 250, 100);
        zero.setText("0");
        zero.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        zero.setBackground(new ColorUIResource(0xD3D3D3));
        zero.setCursor(new Cursor(Cursor.HAND_CURSOR));
        zero.setFocusable(false);
        zero.addActionListener(this);
        this.add(zero);

        acBtn.setBounds(0, 200, 125, 100);
        acBtn.setText("C");
        acBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        acBtn.setBackground(new ColorUIResource(0xD3D3D3));
        acBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        acBtn.setFocusable(false);
        acBtn.addActionListener(this);
        this.add(acBtn);

        delBtn.setBounds(125, 200, 125, 100);
        delBtn.setIcon(del);
        delBtn.setBackground(new ColorUIResource(0xD3D3D3));
        delBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        delBtn.setFocusable(false);
        delBtn.addActionListener(this);
        this.add(delBtn);

        percent.setBounds(250, 200, 125, 100);
        percent.setText("%");
        percent.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        percent.setBackground(new ColorUIResource(0xD3D3D3));
        percent.setCursor(new Cursor(Cursor.HAND_CURSOR));
        percent.setFocusable(false);
        percent.addActionListener(this);
        this.add(percent);

        divideBtn.setBounds(375, 200, 115, 100);
        divideBtn.setText("÷");
        divideBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        divideBtn.setBackground(new ColorUIResource(0xD3D3D3));
        divideBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        divideBtn.setFocusable(false);
        divideBtn.addActionListener(this);
        this.add(divideBtn);

        timesBtn.setBounds(375, 300, 115, 100);
        timesBtn.setText("x");
        timesBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        timesBtn.setBackground(new ColorUIResource(0xD3D3D3));
        timesBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        timesBtn.setFocusable(false);
        timesBtn.addActionListener(this);
        this.add(timesBtn);

        minusBtn.setBounds(375, 400, 115, 100);
        minusBtn.setText("-");
        minusBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        minusBtn.setBackground(new ColorUIResource(0xD3D3D3));
        minusBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        minusBtn.setFocusable(false);
        minusBtn.addActionListener(this);
        this.add(minusBtn);

        plusBtn.setBounds(375, 500, 115, 100);
        plusBtn.setText("+");
        plusBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        plusBtn.setBackground(new ColorUIResource(0xD3D3D3));
        plusBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        plusBtn.setFocusable(false);
        plusBtn.addActionListener(this);
        this.add(plusBtn);

        equalsBtn.setBounds(375, 600, 115, 100);
        equalsBtn.setText("=");
        equalsBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        equalsBtn.setBackground(new ColorUIResource(0xD3D3D3));
        equalsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        equalsBtn.setFocusable(false);
        equalsBtn.addActionListener(this);
        this.add(equalsBtn);

        pointBtn.setBounds(250, 600, 125, 100);
        pointBtn.setText(".");
        pointBtn.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 50));
        pointBtn.setBackground(new ColorUIResource(0xD3D3D3));
        pointBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        pointBtn.setFocusable(false);
        pointBtn.addActionListener(this);
        this.add(pointBtn);

        numberhldr.setBounds(20, 20, 450, 100);
        numberhldr.setFont(new FontUIResource("Segoe UI Light", Font.PLAIN, 60));
        numberhldr.setText("0");
        this.add(numberhldr);

        this.setLayout(null);
        this.setTitle("Calculator");
        this.setSize(500, 735);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton src = (JButton) e.getSource();
        String text = src.getText();

        // AC
        if (src == acBtn) {
            numberhldr.setText("0");
            num1 = num2 = 0;
            operator = "";
            startNew = true;
            return;
        }

        // DELETE
        if (src == delBtn) {
            String s = numberhldr.getText();
            if (s.length() > 1)
                numberhldr.setText(s.substring(0, s.length() - 1));
            else
                numberhldr.setText("0");
            return;
        }

        // NUMBERS
        if ("0123456789".contains(text)) {
            if (numberhldr.getText().equals("0") || startNew) {
                numberhldr.setText(text);
                startNew = false;
            } else {
                numberhldr.setText(numberhldr.getText() + text);
            }
            return;
        }

        // DECIMAL
        if (src == pointBtn) {
            if (startNew) {
                numberhldr.setText("0.");
                startNew = false;
            } else if (!numberhldr.getText().contains(".")) {
                numberhldr.setText(numberhldr.getText() + ".");
            }
            return;
        }

        // PERCENT
        if (src == percent) {
            double val = Double.parseDouble(numberhldr.getText()) / 100;
            numberhldr.setText(trim(val));
            return;
        }

        // OPERATOR PRESSED
        if (src == plusBtn || src == minusBtn || src == timesBtn || src == divideBtn) {
            num1 = Double.parseDouble(numberhldr.getText());
            operator = text;
            startNew = true;
            return;
        }

        // EQUALS
        if (src == equalsBtn) {

            num2 = Double.parseDouble(numberhldr.getText());
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "x": result = num1 * num2; break;
                case "÷":
                    if (num2 == 0) {
                        numberhldr.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            numberhldr.setText(trim(result));
            startNew = true;
        }
    }

    // Remove .0 for whole numbers
    String trim(double val) {
        if (val == (long) val)
            return String.format("%d", (long) val);
        else
            return String.valueOf(val);
    }

    public static void main(String[] args) throws Exception {
        new Calculator();
    }
}
