package hauntedhousehill;

/** Legacy entry point for the introductory story screen. */
public class TextBoxScreenv2 extends TextBoxScreen {
    public TextBoxScreenv2() {
        super(Player.createPlayer(1));
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(TextBoxScreenv2::new);
    }
}
