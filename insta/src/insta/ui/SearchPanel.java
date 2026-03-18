/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package insta.ui;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author riche
 */
public class SearchPanel extends JPanel {
   public SearchPanel() {
      setLayout(new BorderLayout());
      setBackground(new Color(0xFAFAFA));
      add(new JLabel("SEARCH", SwingConstants.CENTER), BorderLayout.CENTER);
   }
}
