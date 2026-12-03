package hauntedhousehill;
import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class GameFlowTest {
    static final List<Throwable> failures = new ArrayList<>();
    static void edt(Runnable task) throws Exception {
        SwingUtilities.invokeAndWait(task);
        SwingUtilities.invokeAndWait(() -> {});
        if (!failures.isEmpty()) throw new AssertionError(failures.get(0));
    }
    static JFrame active() {
        List<JFrame> shown = new ArrayList<>();
        for (Frame f : Frame.getFrames()) if (f instanceof JFrame && f.isVisible()) shown.add((JFrame) f);
        if (shown.size() != 1) throw new AssertionError("Expected one window, found " + shown.size());
        return shown.get(0);
    }
    static void buttons(Container parent, List<JButton> out) {
        for (Component c : parent.getComponents()) {
            if (c instanceof JButton) out.add((JButton)c);
            else if (c instanceof Container && !(c instanceof JScrollPane)) buttons((Container)c, out);
        }
    }
    static JButton button(String name) {
        List<JButton> all = new ArrayList<>();
        buttons(active(), all);
        for (JButton b : all) if (b.getText().equals(name)) return b;
        throw new AssertionError("Missing button: " + name);
    }
    static void click(String name) throws Exception { edt(() -> button(name).doClick(0)); }
    static void closeAll() throws Exception {
        edt(() -> { for (Frame f : Frame.getFrames()) f.dispose(); });
    }
    static void layout() throws Exception {
        for (Dimension size : new Dimension[]{new Dimension(720,520), new Dimension(960,700)}) {
            edt(() -> { active().setSize(size); active().validate(); });
            edt(() -> {
                JFrame frame = active();
                List<JButton> all = new ArrayList<>();
                buttons(frame.getContentPane(), all);
                List<Rectangle> bounds = new ArrayList<>();
                Rectangle content = new Rectangle(0,0,frame.getContentPane().getWidth(),frame.getContentPane().getHeight());
                for (JButton b : all) {
                    Rectangle box = SwingUtilities.convertRectangle(b.getParent(), b.getBounds(),frame.getContentPane());
                    if (box.width <= 0 || box.height <= 0 || !content.contains(box))
                        throw new AssertionError("Offscreen button " + b.getText() + " " + box);
                    for (Rectangle other : bounds) if (box.intersects(other)) throw new AssertionError("Overlapping buttons");
                    bounds.add(box);
                    if (b.getFontMetrics(b.getFont()).stringWidth(b.getText()) > b.getWidth()-b.getInsets().left-b.getInsets().right)
                        throw new AssertionError("Clipped button text: " + b.getText());
                }
            });
        }
    }
    public static void main(String[] args) throws Exception {
        Thread.setDefaultUncaughtExceptionHandler((thread,error) -> { failures.add(error); error.printStackTrace(); });
        try {
            String[][] choices = {{"Jobless","think Fast","Underdog"},{"Boxer","Right Hook","Block"},{"Doctor","Medicine","Scalpel"},{"Detective","Gun","chase"}};
            for (String[] choice : choices) {
                HauntedHouseHill.main(new String[0]);
                edt(() -> {});
                layout(); click("Start"); layout(); click(choice[0]); layout(); click("Continue..."); layout();
                edt(() -> { button("Attack"); button(choice[1]); button(choice[2]); });
                click(choice[1]);
                closeAll();
                System.out.println("PASS startup and class skills: " + choice[0]);
            }
            Player player = Player.createPlayer(2);
            player.setAttack(10000); player.setSpeed(10000);
            edt(() -> new TextBoxScreen(player));
            click("Continue...");
            for (int kill=1; kill<=12; kill++) {
                click("Attack");
                if (player.getKills()!=kill) throw new AssertionError("Kill progression: " + player.getKills() + " expected " + kill);
                if (kill % 3 == 0) { layout(); click("Continue..."); layout(); }
            }
            click("Attack");
            edt(() -> button("Quit"));
            System.out.println("PASS all four floors, boss, and ending");
            closeAll();
            Player doomed = Player.createPlayer(1);
            doomed.setCurrentHp(1);
            doomed.setAttack(0);
            doomed.setSpeed(0);
            edt(() -> new BattleScreenGUI(doomed));
            click("Attack");
            layout(); click("Keep Going"); edt(() -> button("Start"));
            System.out.println("PASS game over and restart");
            closeAll();
            Player lowAp = Player.createPlayer(1);
            lowAp.setCurrentAp(1);
            lowAp.thinkFast();
            if (lowAp.getCurrentAp() != 1) throw new AssertionError("Skill overspent AP");
            lowAp.setCurrentAp(lowAp.getMaxAp());
            lowAp.underDog(Enemy.pullEnemyT1());
            if (lowAp.getCurrentAp() > lowAp.getMaxAp()) throw new AssertionError("AP exceeded max");
            System.out.println("PASS skill AP bounds");
            System.exit(0);
        } catch (Throwable error) {
            error.printStackTrace();
            System.exit(1);
        }
    }
}
