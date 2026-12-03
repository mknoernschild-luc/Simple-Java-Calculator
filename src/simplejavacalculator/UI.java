/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        UI.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 * @create      2012-03-30
 *
 * @modifiedby  Achintha Gunasekara
 * @modifiedby  Kydon Chantzaridis
 * @modweb      http://www.achinthagunasekara.com
 * @modemail    contact@achinthagunasekara.com
 * @modemail    kchantza@csd.auth.gr
 */

package simplejavacalculator;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.AbstractAction;

import java.awt.Font;
import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;

import java.awt.Image;
import java.awt.Component;
import java.awt.BorderLayout;
import javax.swing.ImageIcon; 
import java.io.*;

public class UI implements ActionListener {
   
   private final JFrame frame;
   private final JLabel title;
   private final JLabel subtitle;
   private final JLabel status;
   
   private final JPanel panel;
   private final JPanel panelSub1;
   private final JPanel keypad;
   private final JPanel scientificKeys;

   private final JTextField text;
   
   private final JButton but[], butAdd, butMinus, butMultiply, butDivide,
      butEqual, butCancel, butSquareRoot, butSquare, butCube, butOneDividedBy,
      butCos, butSin, butTan, butxpowerofy, butlog, butrate, butabs, 
      butBinary, butln, butDecimal, butSign, butFactorial;
   private final Calculator calc;
   
   private final String[] buttonValue = {"0", "1", "2", "3", "4", "5", "6",
      "7", "8", "9"};
   

   private final Font font;
   private final Font textFont;
   private ImageIcon image;
   private BufferedImageCustom imageReturn;

   private static final Color OPERATOR_KEY = new Color(0xDEE9F7);
   private static final Color ACTION_KEY   = new Color(0xFDE8D4);
   private static final Color EQUALS_KEY   = new Color(0x2468C0);
   private static final Color SCI_KEY = new Color(0xDEE9F7);
   
   public UI() throws IOException {
      frame = new JFrame("Simple Java Calculator");
      title = new JLabel("Simple Java Calculator");
      title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
      title.setAlignmentX(Component.LEFT_ALIGNMENT);
      subtitle = new JLabel("Standard and scientific calculations");
      subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
      subtitle.setForeground(Color.GRAY);
      subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
      status = new JLabel();
      status.setHorizontalAlignment(JLabel.LEFT);
      status.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
      status.setForeground(Color.GRAY);

      imageReturn = new BufferedImageCustom();
      image = new ImageIcon(imageReturn.imageReturn());      
      
      panel = new JPanel();
      panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
      panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
      panelSub1 = new JPanel(new BorderLayout());

      keypad = new JPanel(new GridLayout(5, 4, 8, 8));
      keypad.setAlignmentX(Component.LEFT_ALIGNMENT);
      scientificKeys = new JPanel(new GridLayout(2, 5, 8, 8));
      scientificKeys.setAlignmentX(Component.LEFT_ALIGNMENT);
      
      font = new Font(Font.MONOSPACED,Font.PLAIN, 18);
      
      text = new JTextField(15);
      
      textFont = new Font("Consolas",Font.BOLD, 24);
      
      but = new JButton[10];      
      for (int i = 0; i < 10; i++) {
    		 but[i] = new JButton(String.valueOf(i));
      }      
      butAdd = new JButton("+");      
      butMinus = new JButton("-");      
      butMultiply = new JButton("*");      
      butDivide = new JButton("/");      
      butEqual = new JButton("=");      
      butSquareRoot = new JButton("sqrt");      
      butSquare = new JButton("x*x"); 
      butCube = new JButton("x^3");     
      butOneDividedBy = new JButton("1/x");      
      butCos = new JButton("Cos");      
      butSin = new JButton("Sin");      
      butTan = new JButton("Tan");      
      butln = new JButton("ln");     
      butxpowerofy = new JButton("x^y");      
      butlog = new JButton("log10(x)");      
      butrate = new JButton("x%");      
      butabs = new JButton("abs(x)");      
      butCancel = new JButton("C");      
      butBinary = new JButton("Bin"); 
      butDecimal = new JButton("."); 
      butSign = new JButton("+/-");
      butFactorial = new JButton("x!");
      
      calc = new Calculator();
      
   }
   
   public void init() {      
      frame.setLocationRelativeTo(null); 
      frame.setResizable(false);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setIconImage(image.getImage());
      
      text.setFont(textFont);
      text.setEditable(false);
      text.setHorizontalAlignment(JTextField.RIGHT);
      text.setBackground(Color.WHITE);
      
      for (int i = 0; i < 10; i++) {
         but[i].setFont(font);
      }      
      butAdd.setFont(font);
      butMinus.setFont(font);
      butMultiply.setFont(font);
      butDivide.setFont(font);
      butEqual.setFont(font);
      butSquareRoot.setFont(font);
      butSquare.setFont(font);
      butCube.setFont(font);
      butOneDividedBy.setFont(font);
      butCos.setFont(font);
      butSin.setFont(font);
      butTan.setFont(font);
      butln.setFont(font); 
      butxpowerofy.setFont(font);
      butlog.setFont(font);
      butrate.setFont(font);
      butabs.setFont(font);
      butCancel.setFont(font);
      butBinary.setFont(font);
      butSign.setFont(font);
      butDecimal.setFont(font);
      butFactorial.setFont(font);

      styleKey(but[7], Color.WHITE, Color.BLACK);
      styleKey(butDecimal, Color.WHITE, Color.BLACK);
      styleKey(butAdd, OPERATOR_KEY, Color.BLACK);
      styleKey(butMinus, OPERATOR_KEY, Color.BLACK);
      styleKey(butDivide, OPERATOR_KEY, Color.BLACK);
      styleKey(butMultiply, OPERATOR_KEY, Color.BLACK);
      styleKey(butCancel, ACTION_KEY, Color.BLACK);
      styleKey(butrate, ACTION_KEY, Color.BLACK); 
      styleKey(butBinary, ACTION_KEY, Color.BLACK);
      styleKey(butSign, ACTION_KEY, Color.BLACK);
      styleKey(butEqual, EQUALS_KEY, Color.WHITE);
      styleKey(butSquare, SCI_KEY, Color.BLACK);
      styleKey(butCube, SCI_KEY, Color.BLACK);
      styleKey(butSquareRoot, SCI_KEY, Color.BLACK);
      styleKey(butOneDividedBy, SCI_KEY, Color.BLACK);
      styleKey(butxpowerofy, SCI_KEY, Color.BLACK);
      styleKey(butabs, SCI_KEY, Color.BLACK);
      styleKey(butCos, SCI_KEY, Color.BLACK);
      styleKey(butSin, SCI_KEY, Color.BLACK);
      styleKey(butTan, SCI_KEY, Color.BLACK);
      styleKey(butlog, SCI_KEY, Color.BLACK);
      styleKey(butln, OPERATOR_KEY, Color.BLACK);
      styleKey(butFactorial, SCI_KEY, Color.BLACK);

      butSquareRoot.setToolTipText("Square root (number must be 0 or more)");
      butSin.setToolTipText("Sine (angle in degrees)");
      butCos.setToolTipText("Cosine (angle in degrees)");
      butTan.setToolTipText("Tangent (angle in degrees)");
      butln.setToolTipText("Natural logarithm (number must be greater than 0)");
      butlog.setToolTipText("Base-10 logarithm (number must be greater than 0)");
      butSquare.setToolTipText("Square (number must be 0 or more)");
      butCube.setToolTipText("Cube (number must be 0 or more)");
      butxpowerofy.setToolTipText("Raise x to the power of y");
      butBinary.setToolTipText("Convert to binary");
      butrate.setToolTipText("Percentage");
      butabs.setToolTipText("Absolute value");
      butSign.setToolTipText("Change sign");
      butDecimal.setToolTipText("Decimal point");
      butFactorial.setToolTipText("Factorial");


      for (int i = 0; i < 10; i++) {
         styleKey(but[i], Color.WHITE, Color.BLACK);
      }

      panel.add(title);
      panel.add(Box.createVerticalStrut(4));
      panel.add(subtitle);
      panel.add(Box.createVerticalStrut(12));
      panelSub1.add(text, BorderLayout.CENTER);
      panelSub1.add(status, BorderLayout.SOUTH);
      panel.add(panelSub1);
      panel.add(Box.createVerticalStrut(10));
      panel.add(keypad);
      panel.add(Box.createVerticalStrut(12));
      panel.add(scientificKeys);

      keypad.add(butCancel);  keypad.add(butSign); keypad.add(butrate);   keypad.add(butDivide);
      keypad.add(but[7]);     keypad.add(but[8]);       keypad.add(but[9]);    keypad.add(butMultiply);
      keypad.add(but[4]);     keypad.add(but[5]);       keypad.add(but[6]);    keypad.add(butMinus);
      keypad.add(but[1]);     keypad.add(but[2]);       keypad.add(but[3]);    keypad.add(butAdd);
      keypad.add(but[0]);     keypad.add(butDecimal); keypad.add(butBinary); keypad.add(butEqual); 

      scientificKeys.add(butSquare); scientificKeys.add(butCube); scientificKeys.add(butSquareRoot); scientificKeys.add(butOneDividedBy);
      scientificKeys.add(butxpowerofy); scientificKeys.add(butabs);
      scientificKeys.add(butCos); scientificKeys.add(butSin); scientificKeys.add(butTan);
      scientificKeys.add(butlog); scientificKeys.add(butln); scientificKeys.add(butFactorial);

      for (int i = 0; i < 10; i++) {
         but[i].addActionListener(this);
      }      
      butAdd.addActionListener(this);
      butMinus.addActionListener(this);
      butMultiply.addActionListener(this);
      butDivide.addActionListener(this);
      butSquare.addActionListener(this);
      butCube.addActionListener(this);
      butSquareRoot.addActionListener(this);
      butOneDividedBy.addActionListener(this);
      butCos.addActionListener(this);
      butSin.addActionListener(this);
      butTan.addActionListener(this);
      butln.addActionListener(this); 
      butxpowerofy.addActionListener(this);
      butlog.addActionListener(this);
      butrate.addActionListener(this);
      butabs.addActionListener(this);
      butBinary.addActionListener(this);
      butDecimal.addActionListener(this);
      butSign.addActionListener(this);
      butFactorial.addActionListener(this);
      
      butEqual.addActionListener(this);
      butCancel.addActionListener(this);
      
      frame.add(panel);
      frame.pack();
      frame.setVisible(true);

      bindKey(KeyStroke.getKeyStroke('+'), "add", butAdd);
      bindKey(KeyStroke.getKeyStroke('-'), "minus", butMinus);
      bindKey(KeyStroke.getKeyStroke('*'), "multiply", butMultiply);
      bindKey(KeyStroke.getKeyStroke('/'), "divide", butDivide);
      bindKey(KeyStroke.getKeyStroke('='), "equal", butEqual);
      bindKey(KeyStroke.getKeyStroke("."), "decimal", butDecimal);
      bindKey(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "equal", butEqual);
      bindKey(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "clear", butCancel);
      
      JRootPane root = frame.getRootPane();
      root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
         .put(KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0), "backspace");
      root.getActionMap().put("backspace", new AbstractAction() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (text.getSelectedText() != null) {
               return;
            }
            String current = text.getText();
            if (!current.isEmpty()) {
               text.setText(current.substring(0, current.length() - 1));
            }
         }
      });
   }


   @Override
   public void actionPerformed(ActionEvent e) {
      status.setText("Ready");
      status.setForeground(Color.GRAY);
      
      final Object source = e.getSource();
      Double checkNum = null;

      for (int i = 0; i < 10; i++) {
         if (source == but[i]) {
            text.replaceSelection(buttonValue[i]);
            return;
         }
      }

      if (source == butDecimal) {
         // only add if the display doesn't already have one or if the whole display is selected
         if (text.getSelectedText() != null || !text.getText().contains(".")) {
            text.replaceSelection(".");
         }
      return;
      }

    
      try {
         checkNum = Double.parseDouble(text.getText());
      } catch(NumberFormatException k) {

      }

      String shown = text.getText();
      boolean operatorShown = shown.equals("+") || shown.equals("-")
                           || shown.equals("*") || shown.equals("/");

      if (checkNum == null && operatorShown) {
         if (source == butAdd) {
            calc.changeOperator(Calculator.BiOperatorModes.add);
            text.setText(butAdd.getText());
         }

         if (source == butMinus) {
            calc.changeOperator(Calculator.BiOperatorModes.minus);
            text.setText(butMinus.getText());
         }

         if (source == butMultiply) {
            calc.changeOperator(Calculator.BiOperatorModes.multiply);
            text.setText(butMultiply.getText());
         }

         if (source == butDivide) {
            calc.changeOperator(Calculator.BiOperatorModes.divide);
            text.setText(butDivide.getText());
         }
      }

      if (checkNum != null || source == butCancel) {
         try {
            if (source == butAdd) {
               writer(calc.calculateBi(Calculator.BiOperatorModes.add, reader()));
               text.replaceSelection(butAdd.getText());
            }
            if (source == butMinus) {
               writer(calc.calculateBi(Calculator.BiOperatorModes.minus, reader()));
               text.replaceSelection(butMinus.getText());
            }

            if (source == butMultiply) {
               writer(calc.calculateBi(Calculator.BiOperatorModes.multiply, reader()));
               text.replaceSelection(butMultiply.getText());
            }

            if (source == butDivide) {
               writer(calc.calculateBi(Calculator.BiOperatorModes.divide, reader()));
               text.replaceSelection(butDivide.getText());
            }
         
            if (source == butxpowerofy) {
               writer(calc.calculateBi(Calculator.BiOperatorModes.xpowerofy, reader()));
            }

            if (source == butSquare) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.square, reader()));
            }
            

            if (source == butCube) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.cube, reader()));
            }

            if (source == butSquareRoot) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.squareRoot, reader()));
            }

            if (source == butSign) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.negate, reader()));
            }

            if (source == butOneDividedBy) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.oneDividedBy, reader()));
            }

            if (source == butCos) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.cos, reader()));
            }

            if (source == butSin) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.sin, reader()));
            }

            if (source == butTan) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.tan, reader()));
            }
            if (source == butlog) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.log, reader()));
            }

            if (source == butln) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.ln, reader())); 
            }

            if (source == butrate) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.rate, reader()));
            }  

            if (source == butabs) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.abs, reader()));
            }

            if (source == butEqual) {
               writer(calc.calculateEqual(reader()));
            }

            if (source == butCancel) {
               writer(calc.reset());
            }

            if (source == butBinary) {
               parsetoBinary();
            }
            if (source == butFactorial) {
               writer(calc.calculateMono(Calculator.MonoOperatorModes.factorial, reader()));
            }

         } catch (ArithmeticException ex) {
            text.setText("Error");
            status.setText(ex.getMessage());
            status.setForeground(Color.RED);
            calc.reset();
         }
      }

      text.selectAll();
   }
   
   private void parsetoBinary() {
      try {
         text.setText("" + Long.toBinaryString(Long.parseLong(text.getText())));
      } catch (NumberFormatException ex) {
         System.err.println("Error while parse to binary." + ex.toString());
      }
   }

   private void styleKey(JButton key, Color background, Color foreground) {
   // set background, foreground, setOpaque, setFocusPainted, border
      key.setBackground(background);
      key.setForeground(foreground);
      key.setOpaque(true);
      key.setFocusPainted(false);
      key.setBorder(BorderFactory.createLineBorder(new Color(0xD3DBE6)));
      key.setPreferredSize(new Dimension(100, 54));

      Color hover = new Color(
      Math.max(background.getRed() - 20, 0),
      Math.max(background.getGreen() - 20, 0),
      Math.max(background.getBlue() - 20, 0));

      key.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseEntered(MouseEvent e) {
            key.setBackground(hover);
         }

         @Override
         public void mouseExited(MouseEvent e) {
            key.setBackground(background);
         }
      });
   }
   
   public Double reader() {
      Double num;
      String str;
      str = text.getText();
      num = Double.valueOf(str);
      
      return num;
   }
   
   public void writer(final Double num) {
      if (Double.isNaN(num)) {
         text.setText("");
      } else {
         text.setText(Calculator.format(num));
      }
   }

   private void bindKey(KeyStroke stroke, String name, JButton button) {
      JRootPane root = frame.getRootPane();
      root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(stroke, name);
      root.getActionMap().put(name, new AbstractAction() {
         @Override
         public void actionPerformed(ActionEvent e) {
            button.doClick();
         }
      });
   }
}
