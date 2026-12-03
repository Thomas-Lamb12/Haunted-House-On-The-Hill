package hauntedhousehill;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;

/** Fits the original game's controls to the window instead of fixed coordinates. */
final class GameLayout {
    private static final Color BACKGROUND = new Color(18, 20, 25);
    private static final Color SURFACE = new Color(30, 33, 40);
    private static final Color TEXT = new Color(231, 226, 215);
    private static final Color MUTED = new Color(156, 160, 168);
    private static final Color ACCENT = new Color(188, 151, 96);

    private GameLayout() {}

    static void show(JFrame frame) {
        JPanel root = (JPanel) frame.getContentPane();
        Component[] original = root.getComponents();
        List<JButton> buttons = new ArrayList<>();
        collectButtons(root, buttons);
        JTextArea story = findStory(root);
        root.removeAll();
        root.setLayout(new BorderLayout(20, 24));
        root.setBorder(new EmptyBorder(32, 40, 32, 40));
        root.setBackground(BACKGROUND);
        for (JButton button : buttons) styleButton(button);

        if (story != null) {
            root.add(label("HAUNTED HOUSE ON THE HILL", 14, ACCENT), BorderLayout.NORTH);
            story.setBackground(SURFACE);
            story.setForeground(TEXT);
            story.setFont(new Font(Font.SERIF, Font.PLAIN, 21));
            story.setMargin(new Insets(24, 28, 24, 28));
            story.setCaretPosition(0);
            JScrollPane scroll = new JScrollPane(story);
            scroll.setBorder(BorderFactory.createLineBorder(new Color(53, 56, 64)));
            root.add(scroll, BorderLayout.CENTER);
            root.add(buttonRow(buttons), BorderLayout.SOUTH);
        } else if (original.length > 5) {
            layoutBattle(root, original, buttons);
        } else {
            layoutMenu(root, original, buttons);
        }

        frame.setMinimumSize(new Dimension(720, 520));
        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getMaximumWindowBounds();
        frame.setSize(Math.min(960, screen.width - 40), Math.min(700, screen.height - 40));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void layoutMenu(JPanel root, Component[] original, List<JButton> buttons) {
        JLabel oldTitle = findLabel((Container) original[0]);
        String title = oldTitle == null ? "Haunted House On The Hill" : oldTitle.getText();
        boolean start = title.equals("Haunted House On The Hill");
        root.add(label("A HORROR RPG", 13, ACCENT), BorderLayout.NORTH);
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(Box.createVerticalGlue());
        JLabel heading = label(start ? "<html><center>Haunted House<br>On The Hill</center></html>" : title,
                start ? 48 : 38, TEXT);
        heading.setFont(new Font(Font.SERIF, Font.PLAIN, start ? 48 : 38));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(heading);
        center.add(Box.createVerticalStrut(20));
        JLabel subtitle = label(start ? "The night is long. The house is waiting."
                : buttons.size() == 4 ? "Choose who will face the house." : "Will you try again?", 16, MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(subtitle);
        center.add(Box.createVerticalStrut(36));
        JPanel actions = new JPanel(new GridLayout(buttons.size() == 4 ? 2 : buttons.size(),
                buttons.size() == 4 ? 2 : 1, 14, 14));
        actions.setOpaque(false);
        actions.setMaximumSize(new Dimension(buttons.size() == 4 ? 560 : 280, 132));
        actions.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (JButton button : buttons) actions.add(button);
        center.add(actions);
        center.add(Box.createVerticalGlue());
        root.add(center, BorderLayout.CENTER);
        root.add(label("HAUNTED HOUSE ON THE HILL", 11, MUTED), BorderLayout.SOUTH);
    }

    private static void layoutBattle(JPanel root, Component[] original, List<JButton> buttons) {
        JPanel encounter = (JPanel) original[0];
        List<JLabel> enemyLabels = new ArrayList<>();
        collectLabels(encounter, enemyLabels);
        encounter.removeAll();
        encounter.setBackground(SURFACE);
        encounter.setBorder(new EmptyBorder(36, 24, 36, 24));
        encounter.setLayout(new BorderLayout(12, 20));
        encounter.add(label("SOMETHING STIRS IN THE DARK", 13, ACCENT), BorderLayout.NORTH);
        if (!enemyLabels.isEmpty()) {
            JLabel name = enemyLabels.get(0);
            name.setHorizontalAlignment(SwingConstants.CENTER);
            name.setForeground(TEXT);
            name.setFont(new Font(Font.SERIF, Font.PLAIN, 42));
            encounter.add(name, BorderLayout.CENTER);
        }
        if (enemyLabels.size() > 1) {
            JPanel health = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
            health.setOpaque(false);
            health.add(label("ENEMY HP", 13, MUTED));
            JLabel amount = enemyLabels.get(1);
            amount.setForeground(TEXT);
            amount.setFont(new Font(Font.MONOSPACED, Font.BOLD, 22));
            health.add(amount);
            encounter.add(health, BorderLayout.SOUTH);
        }
        root.add(encounter, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(12, 20));
        bottom.setOpaque(false);
        JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0));
        stats.setOpaque(false);
        for (int i = 1; i <= 4 && i < original.length; i++) {
            JPanel panel = (JPanel) original[i];
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 8, 12));
            panel.setBackground(SURFACE);
            List<JLabel> labels = new ArrayList<>();
            collectLabels(panel, labels);
            for (JLabel text : labels) {
                text.setForeground(i <= 2 ? new Color(159, 198, 169) : new Color(155, 183, 218));
                text.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 20));
            }
            stats.add(panel);
        }
        bottom.add(stats, BorderLayout.NORTH);
        bottom.add(buttonRow(buttons), BorderLayout.SOUTH);
        root.add(bottom, BorderLayout.SOUTH);
        root.add(label("HAUNTED HOUSE ON THE HILL  /  ENCOUNTER", 13, ACCENT), BorderLayout.NORTH);
    }

    private static JPanel buttonRow(List<JButton> buttons) {
        JPanel row = new JPanel(new GridLayout(1, Math.max(1, buttons.size()), 14, 0));
        row.setOpaque(false);
        for (JButton button : buttons) row.add(button);
        return row;
    }

    private static void styleButton(JButton button) {
        button.setUI(new BasicButtonUI());
        button.setOpaque(true);
        button.setBackground(SURFACE);
        button.setForeground(TEXT);
        button.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 19));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 89, 72)),
                new EmptyBorder(15, 20, 15, 20)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static JLabel label(String text, int size, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, size));
        label.setForeground(color);
        return label;
    }

    private static void collectButtons(Container parent, List<JButton> result) {
        for (Component child : parent.getComponents()) {
            if (child instanceof JButton) result.add((JButton) child);
            else if (child instanceof Container && !(child instanceof JScrollPane)) {
                collectButtons((Container) child, result);
            }
        }
    }

    private static void collectLabels(Container parent, List<JLabel> result) {
        for (Component child : parent.getComponents()) {
            if (child instanceof JLabel) result.add((JLabel) child);
            else if (child instanceof Container) collectLabels((Container) child, result);
        }
    }

    private static JLabel findLabel(Container parent) {
        List<JLabel> labels = new ArrayList<>();
        collectLabels(parent, labels);
        return labels.isEmpty() ? null : labels.get(0);
    }

    private static JTextArea findStory(Container parent) {
        for (Component child : parent.getComponents()) {
            if (child instanceof JTextArea) return (JTextArea) child;
            if (child instanceof Container) {
                JTextArea found = findStory((Container) child);
                if (found != null) return found;
            }
        }
        return null;
    }
}
