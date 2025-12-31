/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Forms;
import java.awt.*;
import java.awt.print.*;
import javax.swing.*;

public class PanelPrinter implements Printable {

    private final JPanel panelToPrint;

    public PanelPrinter(JPanel panel) {
        this.panelToPrint = panel;
    }

    @Override
    public int print(Graphics g, PageFormat pageFormat, int pageIndex) throws PrinterException {
        if (pageIndex > 0) {
            return NO_SUCH_PAGE;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

        // Calculate scale to fit the panel on A4
        double scaleX = pageFormat.getImageableWidth() / panelToPrint.getWidth();
        double scaleY = pageFormat.getImageableHeight() / panelToPrint.getHeight();
        double scale = Math.min(scaleX, scaleY);

        g2d.scale(scale, scale);

        // Paint the panel on the Graphics object
        panelToPrint.print(g2d);

        return PAGE_EXISTS;
    }

    public void printPanel() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(this);

        boolean doPrint = job.printDialog();
        if (doPrint) {
            try {
                job.print();
            } catch (PrinterException e) {
                e.printStackTrace();
            }
        }
    }
}