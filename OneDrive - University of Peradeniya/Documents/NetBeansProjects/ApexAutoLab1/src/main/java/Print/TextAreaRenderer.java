/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Print;
 // Custom renderer for text wrapping in cells
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.TableCellRenderer;


    class TextAreaRenderer extends JTextArea implements TableCellRenderer {

        public TextAreaRenderer() {
            setLineWrap(true);  // Enable text wrapping
            setWrapStyleWord(true); // Wrap at word boundaries
            setFont(new Font("Arial", Font.PLAIN, 14)); // Set text font size to 14

        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText(value != null ? value.toString() : ""); // Set the text
            setSize(table.getColumnModel().getColumn(column).getWidth(), getPreferredSize().height); // Adjust the size to fit the column width
            if (table.getRowHeight(row) != getPreferredSize().height) {
                table.setRowHeight(row, getPreferredSize().height); // Adjust row height dynamically based on text content
            }
            return this; // Return the component for rendering
        }
    }
