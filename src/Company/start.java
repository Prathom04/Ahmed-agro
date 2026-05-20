package Company;

import javax.swing.SwingUtilities;

public class start {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Login lg = new Login(600, 400);
            lg.setUpLogin();
        });
    }
}
