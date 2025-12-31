/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Table;

import java.awt.Component;
import javax.swing.*;
import javax.swing.table.*;

public class TextWrapTable {
    private final JTable table;

    public TextWrapTable(JTable table) {
        this.table = table;
    }

    public void enableTextWrap(int columnIndex) {
        TableColumn column = table.getColumnModel().getColumn(columnIndex);
        column.setCellRenderer(new TextWrapCellRenderer());
    }

    // Inner class for custom cell renderer
    class TextWrapCellRenderer extends JTextArea implements TableCellRenderer {

        public TextWrapCellRenderer() {
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            setText(value != null ? value.toString() : "");
            setSize(table.getColumnModel().getColumn(column).getWidth(), getPreferredSize().height);

            if (isSelected) {
                setForeground(table.getSelectionForeground());
                setBackground(table.getSelectionBackground());
            } else {
                setForeground(table.getForeground());
                setBackground(table.getBackground());
            }

            // Adjust row height based on the cell content
            int preferredHeight = getPreferredSize().height;
            if (table.getRowHeight(row) < preferredHeight) {
                table.setRowHeight(row, preferredHeight);
            }

            return this;
        }
    }
}
