import controller.StudentController;
import javax.swing.SwingUtilities;
import ui.StudentFrame;

public class Main {

    public static void main(String[] args) {
        StudentController controller = new StudentController();

        SwingUtilities.invokeLater(() -> {
            StudentFrame frame = new StudentFrame(controller);
            frame.setVisible(true);
        });
    }
}
