/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author CLIVE
 */
public class SimpleBarChart extends JPanel{

    private int pendingCount;
    private int confirmedCount;
    private int completedCount;
    private int cancelledCount;

    public SimpleBarChart(int pendingCount, int confirmedCount, int completedCount,int cancelledCount){
        this.pendingCount = pendingCount;
        this.confirmedCount = confirmedCount;
        this.completedCount = completedCount;
        this.cancelledCount = cancelledCount;
        
        setPreferredSize(new Dimension(355, 171));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int panelHeight = getHeight();
        int barWidth = 40;

        int maxValue = pendingCount;

        if (confirmedCount > maxValue) {
            maxValue = confirmedCount;
        }

        if (completedCount > maxValue) {
            maxValue = completedCount;
        }

        if (cancelledCount > maxValue) {
            maxValue = cancelledCount;
        }

        if (maxValue == 0) {
            maxValue = 1;
        }


        int pendingHeight =
                (pendingCount * (panelHeight - 60)) / maxValue;

        int confirmedHeight =
                (confirmedCount * (panelHeight - 60)) / maxValue;

        int completedHeight =
                (completedCount * (panelHeight - 60)) / maxValue;

        int cancelledHeight =
                (cancelledCount * (panelHeight - 60)) / maxValue;


        int pendingX = 25;
        int confirmedX = 105;
        int completedX = 185;
        int cancelledX = 265;


        int pendingY =
                panelHeight - pendingHeight - 30;

        int confirmedY =
                panelHeight - confirmedHeight - 30;

        int completedY =
                panelHeight - completedHeight - 30;

        int cancelledY =
                panelHeight - cancelledHeight - 30;


        g.setColor(Color.BLUE);

        g.fillRect(
                pendingX,
                pendingY,
                barWidth,
                pendingHeight
        );

        g.fillRect(
                confirmedX,
                confirmedY,
                barWidth,
                confirmedHeight
        );

        g.fillRect(
                completedX,
                completedY,
                barWidth,
                completedHeight
        );

        g.fillRect(
                cancelledX,
                cancelledY,
                barWidth,
                cancelledHeight
        );


        g.setColor(Color.BLACK);

        g.drawString(
                "Pending",
                pendingX,
                panelHeight - 10
        );

        g.drawString(
                "Confirmed",
                confirmedX,
                panelHeight - 10
        );

        g.drawString(
                "Completed",
                completedX,
                panelHeight - 10
        );

        g.drawString(
                "Cancelled",
                cancelledX,
                panelHeight - 10
        );


        g.drawString(
                String.valueOf(pendingCount),
                pendingX + 15,
                pendingY - 5
        );

        g.drawString(
                String.valueOf(confirmedCount),
                confirmedX + 15,
                confirmedY - 5
        );

        g.drawString(
                String.valueOf(completedCount),
                completedX + 15,
                completedY - 5
        );

        g.drawString(
                String.valueOf(cancelledCount),
                cancelledX + 15,
                cancelledY - 5
        );
    }
}
