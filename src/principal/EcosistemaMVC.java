package principal;

import controlador.EcosistemaController;
import dao.EcosistemaDAO;
import vista.VistaPrincipal;

public class EcosistemaMVC {
    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
        }

        java.awt.EventQueue.invokeLater(() -> {
            VistaPrincipal vista = new VistaPrincipal();
            EcosistemaDAO dao = new EcosistemaDAO();

            EcosistemaController controlador =
                    new EcosistemaController(vista, dao);

            vista.setControlador(controlador);

            controlador.iniciar();

            vista.setLocationRelativeTo(null);
            vista.setVisible(true);
        });
    }
}
