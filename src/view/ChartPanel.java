package view;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JPanel;

public class ChartPanel extends JPanel {

    public enum Type { BAR, DONUT }

    private static final Color[] COLORS = {
        new Color(34, 197, 94), new Color(59, 130, 246), new Color(139, 92, 246),
        new Color(249, 115, 22), new Color(234, 179, 8), new Color(236, 72, 153),
        new Color(20, 184, 166), new Color(100, 116, 139)
    };

    private final String title;
    private final Type type;
    private Map<String, Integer> data = new LinkedHashMap<>();

    public ChartPanel(String title, Type type) {
        this.title = title;
        this.type = type;
        setOpaque(false);
        setBackground(Color.WHITE);
    }

    public void setData(Map<String, Integer> data) {
        this.data = (data == null) ? new LinkedHashMap<>() : data;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();
        g.setColor(getBackground());
        g.fillRoundRect(0, 0, w, h, 25, 25);

        g.setFont(new Font("Segoe UI", Font.BOLD, 15));
        g.setColor(new Color(31, 41, 55));
        g.drawString(title, 20, 30);

        int total = 0;
        for (int v : data.values()) total += v;

        if (total == 0) {
            g.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            g.setColor(new Color(107, 114, 128));
            String msg = "No data yet";
            FontMetrics fm = g.getFontMetrics();
            g.drawString(msg, (w - fm.stringWidth(msg)) / 2, h / 2);
        } else if (type == Type.BAR) {
            drawBars(g, w, h);
        } else {
            drawDonut(g, w, h, total);
        }
        g.dispose();
    }

    private void drawBars(Graphics2D g, int w, int h) {
        int left = 40, right = 20, top = 50, bottom = 36;
        int cw = w - left - right, ch = h - top - bottom;
        if (cw <= 0 || ch <= 0) return;

        int max = 1;
        for (int v : data.values()) max = Math.max(max, v);
        int axisMax = (int) Math.ceil(max / 4.0) * 4;  

        g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        FontMetrics fm = g.getFontMetrics();

        for (int i = 0; i <= 4; i++) {
            int y = top + ch - (int) (ch * i / 4.0);
            g.setColor(new Color(235, 238, 242));
            g.drawLine(left, y, left + cw, y);
            g.setColor(new Color(107, 114, 128));
            String t = String.valueOf(axisMax * i / 4);
            g.drawString(t, left - 8 - fm.stringWidth(t), y + 4);
        }

        int n = data.size();
        double slot = cw / (double) n;
        int bw = (int) Math.min(48, slot * 0.6);
        int i = 0;
        for (Map.Entry<String, Integer> e : data.entrySet()) {
            int bh = (int) (ch * (e.getValue() / (double) axisMax));
            int x = (int) (left + slot * i + (slot - bw) / 2);
            int y = top + ch - bh;
            g.setColor(COLORS[i % COLORS.length]);
            g.fillRoundRect(x, y, bw, bh, 8, 8);

            g.setColor(new Color(31, 41, 55));
            String val = String.valueOf(e.getValue());
            g.drawString(val, x + (bw - fm.stringWidth(val)) / 2, y - 5);

            g.setColor(new Color(107, 114, 128));
            String label = e.getKey();
            while (label.length() > 3 && fm.stringWidth(label) > slot - 4) {
                label = label.substring(0, label.length() - 2) + "…";
            }
            g.drawString(label, (int) (left + slot * i + (slot - fm.stringWidth(label)) / 2), top + ch + 18);
            i++;
        }
    }

    private void drawDonut(Graphics2D g, int w, int h, int total) {
        int top = 50;
        int size = Math.min(h - top - 20, (int) (w * 0.5));
        if (size <= 20) return;
        int x = 24, y = top + (h - top - 20 - size) / 2;
        int thick = Math.max(14, size / 5);

        double start = 90;
        int i = 0;
        g.setStroke(new BasicStroke(thick, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER));
        for (Map.Entry<String, Integer> e : data.entrySet()) {
            double ext = -360.0 * e.getValue() / total;
            g.setColor(COLORS[i % COLORS.length]);
            g.draw(new Arc2D.Double(x + thick / 2.0, y + thick / 2.0, size - thick, size - thick,
                    start, ext, Arc2D.OPEN));
            start += ext;
            i++;
        }

        g.setFont(new Font("Segoe UI", Font.BOLD, 22));
        g.setColor(new Color(31, 41, 55));
        FontMetrics fm = g.getFontMetrics();
        String t = String.valueOf(total);
        g.drawString(t, x + (size - fm.stringWidth(t)) / 2, y + size / 2 + 4);
        g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        g.setColor(new Color(107, 114, 128));
        fm = g.getFontMetrics();
        g.drawString("total", x + (size - fm.stringWidth("total")) / 2, y + size / 2 + 20);

        int lx = x + size + 28, ly = top + Math.max(10, (h - top - data.size() * 24) / 2 + 12);
        g.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        fm = g.getFontMetrics();
        i = 0;
        for (Map.Entry<String, Integer> e : data.entrySet()) {
            if (ly > h - 12) break;
            g.setColor(COLORS[i % COLORS.length]);
            g.fillRoundRect(lx, ly - 10, 12, 12, 4, 4);
            g.setColor(new Color(31, 41, 55));
            g.drawString(e.getKey().trim() + "  (" + e.getValue() + ")", lx + 20, ly);
            ly += 24;
            i++;
        }
    }
}
