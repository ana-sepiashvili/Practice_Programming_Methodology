import acm.graphics.GRect;
import acm.program.GraphicsProgram;

import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

public class Problem70 extends GraphicsProgram implements ComponentListener {
    private static final int ROWS = 10;
    private static final int COLS = 10;

    private GRect[][] cells = new GRect[ROWS][COLS];

    public void init() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                cells[r][c] = new GRect(0, 0, 1, 1);
                add(cells[r][c]);
            }
        }
        getGCanvas().addComponentListener(this); // "this" is the listener
    }

    @Override
    public void componentResized(ComponentEvent e) {
        double cellWidth = (double) getGCanvas().getWidth() / COLS;
        double cellHeight = (double) getGCanvas().getHeight() / ROWS;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                cells[r][c].setBounds(c * cellWidth, r * cellHeight, cellWidth, cellHeight);
            }
        }
    }

    @Override
    public void componentMoved(ComponentEvent e) {}

    @Override
    public void componentShown(ComponentEvent e) {}

    @Override
    public void componentHidden(ComponentEvent e) {}

    public static void main(String[] args) {
        new Problem70().start(args);
    }
}