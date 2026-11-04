package vista;

import controlador.EcosistemaController;
import java.awt.CardLayout;
import java.awt.Color;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VistaPrincipal extends javax.swing.JFrame {
    private EcosistemaController controlador;

    private DefaultTableModel modeloEntidades;
    private DefaultTableModel modeloLongevos;
    private DefaultTableModel modeloNacMuertes;
    private DefaultTableModel modeloMaxMin;
    private DefaultTableModel modeloHistorial;
    private DefaultListModel<String> modeloEventos;

    private Color colorEstadoNormal;

    public VistaPrincipal() {
        initComponents();

        modeloEntidades = (DefaultTableModel) tblEntidades.getModel();
        modeloLongevos = (DefaultTableModel) tblLongevos.getModel();
        modeloNacMuertes = (DefaultTableModel) tblNacMuertes.getModel();
        modeloMaxMin = (DefaultTableModel) tblMaxMin.getModel();
        modeloHistorial = (DefaultTableModel) tblHistorial.getModel();

        modeloEventos = new DefaultListModel<>();
        lstEventos.setModel(modeloEventos);

        colorEstadoNormal = lblEstado.getForeground();
    }

    public void setControlador(EcosistemaController controlador) {
        this.controlador = controlador;
    }

    public void irAConfiguracion() {
        ((CardLayout) panelCards.getLayout()).show(panelCards, "config");
    }

    public void irASimulacion() {
        ((CardLayout) panelCards.getLayout()).show(panelCards, "sim");
    }

    public void irAReporte() {
        ((CardLayout) panelCards.getLayout()).show(panelCards, "reporte");
    }

    public void actualizarEstado(int turno, int turnosTotales, String clima,
            int plantas, int conejos, int lobos) {
        lblTurno.setText("Turno: " + turno + " / " + turnosTotales);
        lblClimaActual.setText("Clima: " + clima);
        lblNPlantas.setText("Plantas: " + plantas);
        lblNConejos.setText("Conejos: " + conejos);
        lblNLobos.setText("Lobos: " + lobos);
    }

    public void actualizarEntidades(ArrayList<Object[]> filas) {
        modeloEntidades.setRowCount(0);
        for (Object[] fila : filas) {
            modeloEntidades.addRow(fila);
        }
    }

    public void actualizarEventos(ArrayList<String> eventos) {
        modeloEventos.clear();
        for (String evento : eventos) {
            modeloEventos.addElement(evento);
        }
        if (!eventos.isEmpty()) {
            lstEventos.ensureIndexIsVisible(0);
        }
    }

    public void actualizarIntervencion(boolean habilitada, String texto) {
        lblIntervencion.setText(texto);
        cmbClimaNuevo.setEnabled(habilitada);
        btnCambiarClima.setEnabled(habilitada);
        cmbTipo.setEnabled(habilitada);
        txtEnergia.setEnabled(habilitada);
        btnAgregar.setEnabled(habilitada);
    }

    public void habilitarAvanzar(boolean habilitado) {
        btnAvanzar.setEnabled(habilitado);
    }

    public void habilitarReporte(boolean habilitado) {
        btnVerReporte.setEnabled(habilitado);
    }

    public void habilitarRetomar(boolean habilitado) {
        btnRetomar.setEnabled(habilitado);
        mnuRetomar.setEnabled(habilitado);
    }

    public void mostrarSinSimulacion() {
        lblTurno.setText("Turno: -");
        lblClimaActual.setText("Clima: -");
        lblNPlantas.setText("Plantas: -");
        lblNConejos.setText("Conejos: -");
        lblNLobos.setText("Lobos: -");
        modeloEntidades.setRowCount(0);
        modeloEventos.clear();
        modeloEventos.addElement("Todavía no hay una simulación en curso.");
        modeloEventos.addElement("Configurá una desde el menú Simulación > Nueva simulación.");
        actualizarIntervencion(false, "No hay una simulación en curso.");
        habilitarAvanzar(false);
        habilitarReporte(false);
    }

    public void cargarReporte(String causa, String detalleCausa, String actividad, String cazador,
            ArrayList<Object[]> longevos, ArrayList<Object[]> nacimientosMuertes,
            ArrayList<Object[]> maximosMinimos, ArrayList<Object[]> historial) {
        lblCausa.setText(causa);
        lblCausaDetalle.setText(detalleCausa);
        lblActividad.setText(actividad);
        lblCazador.setText(cazador);
        llenarTabla(modeloLongevos, longevos);
        llenarTabla(modeloNacMuertes, nacimientosMuertes);
        llenarTabla(modeloMaxMin, maximosMinimos);
        llenarTabla(modeloHistorial, historial);
        tabsReporte.setSelectedIndex(0);
    }

    private void llenarTabla(DefaultTableModel modelo, ArrayList<Object[]> filas) {
        modelo.setRowCount(0);
        for (Object[] fila : filas) {
            modelo.addRow(fila);
        }
    }

    public void mostrarMensaje(String texto) {
        lblEstado.setForeground(colorEstadoNormal);
        lblEstado.setText(texto);
    }

    public void mostrarError(String texto) {
        lblEstado.setForeground(new Color(183, 28, 28));
        lblEstado.setText(texto.replace('\n', ' '));
        JOptionPane.showMessageDialog(this, texto, "Atención", JOptionPane.WARNING_MESSAGE);
    }

    public void mostrarErrorConfig(String texto) {
        lblErrorConfig.setText(texto.isEmpty() ? " " : texto);
    }

    public boolean confirmar(String pregunta) {
        int respuesta = JOptionPane.showConfirmDialog(this, pregunta, "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return respuesta == JOptionPane.YES_OPTION;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        panelCards = new javax.swing.JPanel();
        panelConfig = new javax.swing.JPanel();
        lblTituloConfig = new javax.swing.JLabel();
        lblSubConfig = new javax.swing.JLabel();
        panelPoblacion = new javax.swing.JPanel();
        lblPlantas = new javax.swing.JLabel();
        txtPlantas = new javax.swing.JTextField();
        lblRangoPlantas = new javax.swing.JLabel();
        lblConejos = new javax.swing.JLabel();
        txtConejos = new javax.swing.JTextField();
        lblRangoConejos = new javax.swing.JLabel();
        lblLobos = new javax.swing.JLabel();
        txtLobos = new javax.swing.JTextField();
        lblRangoLobos = new javax.swing.JLabel();
        panelEscenario = new javax.swing.JPanel();
        lblClima = new javax.swing.JLabel();
        cmbClima = new javax.swing.JComboBox<>();
        lblTurnos = new javax.swing.JLabel();
        txtTurnos = new javax.swing.JTextField();
        lblRangoTurnos = new javax.swing.JLabel();
        lblErrorConfig = new javax.swing.JLabel();
        btnRetomar = new javax.swing.JButton();
        btnComenzar = new javax.swing.JButton();
        panelSimulacion = new javax.swing.JPanel();
        panelEstado = new javax.swing.JPanel();
        lblTurno = new javax.swing.JLabel();
        lblClimaActual = new javax.swing.JLabel();
        lblNPlantas = new javax.swing.JLabel();
        lblNConejos = new javax.swing.JLabel();
        lblNLobos = new javax.swing.JLabel();
        scrEntidades = new javax.swing.JScrollPane();
        tblEntidades = new javax.swing.JTable();
        scrEventos = new javax.swing.JScrollPane();
        lstEventos = new javax.swing.JList<>();
        panelIntervencion = new javax.swing.JPanel();
        lblIntervencion = new javax.swing.JLabel();
        lblCambiarClima = new javax.swing.JLabel();
        cmbClimaNuevo = new javax.swing.JComboBox<>();
        btnCambiarClima = new javax.swing.JButton();
        lblAgregar = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox<>();
        lblEnergia = new javax.swing.JLabel();
        txtEnergia = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnNueva = new javax.swing.JButton();
        btnVerReporte = new javax.swing.JButton();
        btnAvanzar = new javax.swing.JButton();
        panelReporte = new javax.swing.JPanel();
        lblTituloReporte = new javax.swing.JLabel();
        lblCausa = new javax.swing.JLabel();
        lblCausaDetalle = new javax.swing.JLabel();
        tabsReporte = new javax.swing.JTabbedPane();
        panelResumen = new javax.swing.JPanel();
        lblActividad = new javax.swing.JLabel();
        lblCazador = new javax.swing.JLabel();
        scrLongevos = new javax.swing.JScrollPane();
        tblLongevos = new javax.swing.JTable();
        scrNacMuertes = new javax.swing.JScrollPane();
        tblNacMuertes = new javax.swing.JTable();
        panelEstadisticas = new javax.swing.JPanel();
        scrMaxMin = new javax.swing.JScrollPane();
        tblMaxMin = new javax.swing.JTable();
        scrHistorial = new javax.swing.JScrollPane();
        tblHistorial = new javax.swing.JTable();
        btnVolverSim = new javax.swing.JButton();
        btnNuevaReporte = new javax.swing.JButton();
        lblEstado = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        menuSimulacion = new javax.swing.JMenu();
        mnuNueva = new javax.swing.JMenuItem();
        mnuIrSimulacion = new javax.swing.JMenuItem();
        mnuRetomar = new javax.swing.JMenuItem();
        mnuSalir = new javax.swing.JMenuItem();
        menuReportes = new javax.swing.JMenu();
        mnuVerReporte = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Simulador de Ecosistema");

        panelCards.setPreferredSize(new java.awt.Dimension(1240, 650));
        panelCards.setLayout(new java.awt.CardLayout());
        lblTituloConfig.setText("Configuración inicial");
        lblTituloConfig.setFont(new java.awt.Font("Segoe UI", 1, 26));
        lblTituloConfig.setForeground(new java.awt.Color(27, 94, 32));

        lblSubConfig.setText("Elegí cómo arranca el ecosistema. Después lo vas a ver evolucionar turno a turno.");
        lblSubConfig.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblSubConfig.setForeground(new java.awt.Color(110, 110, 110));

        panelPoblacion.setBorder(javax.swing.BorderFactory.createTitledBorder("Población inicial"));
        lblPlantas.setText("Plantas");
        lblPlantas.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblPlantas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/planta.png")));

        txtPlantas.setText("15");
        txtPlantas.setFont(new java.awt.Font("Segoe UI", 0, 14));

        lblRangoPlantas.setText("entre 5 y 30");
        lblRangoPlantas.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblRangoPlantas.setForeground(new java.awt.Color(110, 110, 110));

        lblConejos.setText("Conejos");
        lblConejos.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblConejos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/conejo.png")));

        txtConejos.setText("8");
        txtConejos.setFont(new java.awt.Font("Segoe UI", 0, 14));

        lblRangoConejos.setText("entre 2 y 15");
        lblRangoConejos.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblRangoConejos.setForeground(new java.awt.Color(110, 110, 110));

        lblLobos.setText("Lobos");
        lblLobos.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblLobos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/lobo.png")));

        txtLobos.setText("2");
        txtLobos.setFont(new java.awt.Font("Segoe UI", 0, 14));

        lblRangoLobos.setText("entre 1 y 5");
        lblRangoLobos.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblRangoLobos.setForeground(new java.awt.Color(110, 110, 110));

        javax.swing.GroupLayout panelPoblacionLayout = new javax.swing.GroupLayout(panelPoblacion);
        panelPoblacion.setLayout(panelPoblacionLayout);
        panelPoblacionLayout.setHorizontalGroup(
            panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPoblacionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblConejos, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblLobos, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtConejos, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLobos, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblRangoPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelPoblacionLayout.setVerticalGroup(
            panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPoblacionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelPoblacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        panelEscenario.setBorder(javax.swing.BorderFactory.createTitledBorder("Escenario"));
        lblClima.setText("Clima inicial");
        lblClima.setFont(new java.awt.Font("Segoe UI", 0, 14));

        cmbClima.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SOLEADO", "LLUVIOSO", "SEQUIA", "INVIERNO" }));

        lblTurnos.setText("Turnos totales");
        lblTurnos.setFont(new java.awt.Font("Segoe UI", 0, 14));

        txtTurnos.setText("20");
        txtTurnos.setFont(new java.awt.Font("Segoe UI", 0, 14));

        lblRangoTurnos.setText("entre 10 y 50");
        lblRangoTurnos.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblRangoTurnos.setForeground(new java.awt.Color(110, 110, 110));

        javax.swing.GroupLayout panelEscenarioLayout = new javax.swing.GroupLayout(panelEscenario);
        panelEscenario.setLayout(panelEscenarioLayout);
        panelEscenarioLayout.setHorizontalGroup(
            panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEscenarioLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblClima, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbClima, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(lblRangoTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelEscenarioLayout.setVerticalGroup(
            panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEscenarioLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelEscenarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRangoTurnos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        lblErrorConfig.setText(" ");
        lblErrorConfig.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblErrorConfig.setForeground(new java.awt.Color(183, 28, 28));

        btnRetomar.setText("Retomar simulación guardada");
        btnRetomar.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnRetomar.setEnabled(false);
        btnRetomar.addActionListener(this::btnRetomarActionPerformed);

        btnComenzar.setText("Comenzar simulación");
        btnComenzar.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnComenzar.addActionListener(this::btnComenzarActionPerformed);

        javax.swing.GroupLayout panelConfigLayout = new javax.swing.GroupLayout(panelConfig);
        panelConfig.setLayout(panelConfigLayout);
        panelConfigLayout.setHorizontalGroup(
            panelConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelConfigLayout.createSequentialGroup()
                            .addGap(0, 0, Short.MAX_VALUE)
                            .addGroup(panelConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTituloConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblSubConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(panelPoblacion, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(panelEscenario, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblErrorConfig, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(panelConfigLayout.createSequentialGroup()
                                            .addComponent(btnRetomar, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(0, 0, Short.MAX_VALUE)
                                            .addComponent(btnComenzar, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(0, 0, Short.MAX_VALUE))
        );
        panelConfigLayout.setVerticalGroup(
            panelConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelConfigLayout.createSequentialGroup()
                            .addGap(0, 0, Short.MAX_VALUE)
                            .addComponent(lblTituloConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblSubConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(panelPoblacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(panelEscenario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblErrorConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnRetomar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnComenzar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(0, 0, Short.MAX_VALUE))
        );

        panelCards.add(panelConfig, "config");

        panelEstado.setBorder(javax.swing.BorderFactory.createTitledBorder("Estado del ecosistema"));
        lblTurno.setText("Turno: -");
        lblTurno.setFont(new java.awt.Font("Segoe UI", 1, 16));

        lblClimaActual.setText("Clima: -");
        lblClimaActual.setFont(new java.awt.Font("Segoe UI", 1, 16));

        lblNPlantas.setText("Plantas: -");
        lblNPlantas.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblNPlantas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/planta.png")));

        lblNConejos.setText("Conejos: -");
        lblNConejos.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblNConejos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/conejo.png")));

        lblNLobos.setText("Lobos: -");
        lblNLobos.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblNLobos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/lobo.png")));

        javax.swing.GroupLayout panelEstadoLayout = new javax.swing.GroupLayout(panelEstado);
        panelEstado.setLayout(panelEstadoLayout);
        panelEstadoLayout.setHorizontalGroup(
            panelEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadoLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(40, 40, 40)
                            .addComponent(lblClimaActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, Short.MAX_VALUE)
                            .addComponent(lblNPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(24, 24, 24)
                            .addComponent(lblNConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(24, 24, 24)
                            .addComponent(lblNLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addContainerGap())
        );
        panelEstadoLayout.setVerticalGroup(
            panelEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadoLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelEstadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblClimaActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNConejos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNLobos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        scrEntidades.setBorder(javax.swing.BorderFactory.createTitledBorder("Entidades vivas"));
        tblEntidades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Tipo", "Nombre", "Energía", "Edad (turnos)", "Detalle"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        if (tblEntidades.getColumnModel().getColumnCount() > 0) {
            tblEntidades.getColumnModel().getColumn(0).setPreferredWidth(110);
            tblEntidades.getColumnModel().getColumn(1).setPreferredWidth(130);
            tblEntidades.getColumnModel().getColumn(2).setPreferredWidth(70);
            tblEntidades.getColumnModel().getColumn(3).setPreferredWidth(100);
            tblEntidades.getColumnModel().getColumn(4).setPreferredWidth(170);
        }
        tblEntidades.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblEntidades.setRowHeight(26);

        scrEntidades.setViewportView(tblEntidades);

        scrEventos.setBorder(javax.swing.BorderFactory.createTitledBorder("Eventos del último turno"));
        lstEventos.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = {  };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lstEventos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        lstEventos.setFont(new java.awt.Font("Segoe UI", 0, 12));

        scrEventos.setViewportView(lstEventos);

        panelIntervencion.setBorder(javax.swing.BorderFactory.createTitledBorder("Intervención del jugador (cada 3 turnos)"));
        lblIntervencion.setText("No hay una simulación en curso.");
        lblIntervencion.setFont(new java.awt.Font("Segoe UI", 1, 14));

        lblCambiarClima.setText("Cambiar clima a:");
        lblCambiarClima.setFont(new java.awt.Font("Segoe UI", 0, 14));

        cmbClimaNuevo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SOLEADO", "LLUVIOSO", "SEQUIA", "INVIERNO" }));

        btnCambiarClima.setText("Cambiar clima");
        btnCambiarClima.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnCambiarClima.addActionListener(this::btnCambiarClimaActionPerformed);

        lblAgregar.setText("Agregar:");
        lblAgregar.setFont(new java.awt.Font("Segoe UI", 0, 14));

        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Planta", "Conejo", "Lobo" }));

        lblEnergia.setText("Energía (10-100, opcional):");
        lblEnergia.setFont(new java.awt.Font("Segoe UI", 0, 14));

        txtEnergia.setFont(new java.awt.Font("Segoe UI", 0, 14));
        txtEnergia.setToolTipText("Dejala vacía para que la energía sea al azar");

        btnAgregar.setText("Agregar entidad");
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        javax.swing.GroupLayout panelIntervencionLayout = new javax.swing.GroupLayout(panelIntervencion);
        panelIntervencion.setLayout(panelIntervencionLayout);
        panelIntervencionLayout.setHorizontalGroup(
            panelIntervencionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelIntervencionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblIntervencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelIntervencionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblCambiarClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(cmbClimaNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnCambiarClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(30, 30, 30)
                            .addComponent(lblAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblEnergia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtEnergia, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelIntervencionLayout.setVerticalGroup(
            panelIntervencionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelIntervencionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblIntervencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelIntervencionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblCambiarClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbClimaNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnCambiarClima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblEnergia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtEnergia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        btnNueva.setText("Nueva simulación");
        btnNueva.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnNueva.addActionListener(this::btnNuevaActionPerformed);

        btnVerReporte.setText("Ver reporte final");
        btnVerReporte.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnVerReporte.setEnabled(false);
        btnVerReporte.addActionListener(this::btnVerReporteActionPerformed);

        btnAvanzar.setText("AVANZAR TURNO");
        btnAvanzar.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnAvanzar.setEnabled(false);
        btnAvanzar.addActionListener(this::btnAvanzarActionPerformed);

        javax.swing.GroupLayout panelSimulacionLayout = new javax.swing.GroupLayout(panelSimulacion);
        panelSimulacion.setLayout(panelSimulacionLayout);
        panelSimulacionLayout.setHorizontalGroup(
            panelSimulacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSimulacionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelSimulacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(panelEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(panelSimulacionLayout.createSequentialGroup()
                                            .addComponent(scrEntidades, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(scrEventos, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(panelIntervencion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(panelSimulacionLayout.createSequentialGroup()
                                            .addComponent(btnNueva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(btnVerReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(0, 0, Short.MAX_VALUE)
                                            .addComponent(btnAvanzar, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addContainerGap())
        );
        panelSimulacionLayout.setVerticalGroup(
            panelSimulacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSimulacionLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(panelEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(panelSimulacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(scrEntidades, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
                                    .addComponent(scrEventos, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(panelIntervencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelSimulacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnNueva, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnVerReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnAvanzar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        panelCards.add(panelSimulacion, "sim");

        lblTituloReporte.setText("Reporte final");
        lblTituloReporte.setFont(new java.awt.Font("Segoe UI", 1, 26));
        lblTituloReporte.setForeground(new java.awt.Color(27, 94, 32));

        lblCausa.setText(" ");
        lblCausa.setFont(new java.awt.Font("Segoe UI", 1, 16));

        lblCausaDetalle.setText(" ");
        lblCausaDetalle.setFont(new java.awt.Font("Segoe UI", 0, 14));

        tabsReporte.setFont(new java.awt.Font("Segoe UI", 0, 14));
        lblActividad.setText("Turno de mayor actividad: -");
        lblActividad.setFont(new java.awt.Font("Segoe UI", 0, 14));

        lblCazador.setText("Lobo con más cacerías exitosas: -");
        lblCazador.setFont(new java.awt.Font("Segoe UI", 0, 14));

        scrLongevos.setBorder(javax.swing.BorderFactory.createTitledBorder("Entidad más longeva de cada tipo"));
        tblLongevos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Tipo", "Nombre", "Edad (turnos)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        if (tblLongevos.getColumnModel().getColumnCount() > 0) {
            tblLongevos.getColumnModel().getColumn(0).setPreferredWidth(90);
            tblLongevos.getColumnModel().getColumn(1).setPreferredWidth(150);
            tblLongevos.getColumnModel().getColumn(2).setPreferredWidth(100);
        }
        tblLongevos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblLongevos.setRowHeight(26);

        scrLongevos.setViewportView(tblLongevos);

        scrNacMuertes.setBorder(javax.swing.BorderFactory.createTitledBorder("Nacimientos y muertes (toda la simulación)"));
        tblNacMuertes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Población", "Nacimientos", "Muertes"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        if (tblNacMuertes.getColumnModel().getColumnCount() > 0) {
            tblNacMuertes.getColumnModel().getColumn(0).setPreferredWidth(100);
            tblNacMuertes.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblNacMuertes.getColumnModel().getColumn(2).setPreferredWidth(100);
        }
        tblNacMuertes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblNacMuertes.setRowHeight(26);

        scrNacMuertes.setViewportView(tblNacMuertes);

        javax.swing.GroupLayout panelResumenLayout = new javax.swing.GroupLayout(panelResumen);
        panelResumen.setLayout(panelResumenLayout);
        panelResumenLayout.setHorizontalGroup(
            panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelResumenLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblActividad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCazador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(panelResumenLayout.createSequentialGroup()
                                            .addComponent(scrLongevos, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(scrNacMuertes, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)))
                            .addContainerGap())
        );
        panelResumenLayout.setVerticalGroup(
            panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelResumenLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblActividad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblCazador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(scrLongevos, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(scrNacMuertes, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addContainerGap())
        );
        tabsReporte.addTab("Resumen", panelResumen);

        scrMaxMin.setBorder(javax.swing.BorderFactory.createTitledBorder("Máximo y mínimo de cada población"));
        tblMaxMin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Población", "Máximo", "Turno del máximo", "Mínimo", "Turno del mínimo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        if (tblMaxMin.getColumnModel().getColumnCount() > 0) {
            tblMaxMin.getColumnModel().getColumn(0).setPreferredWidth(100);
            tblMaxMin.getColumnModel().getColumn(1).setPreferredWidth(80);
            tblMaxMin.getColumnModel().getColumn(2).setPreferredWidth(130);
            tblMaxMin.getColumnModel().getColumn(3).setPreferredWidth(80);
            tblMaxMin.getColumnModel().getColumn(4).setPreferredWidth(130);
        }
        tblMaxMin.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblMaxMin.setRowHeight(26);

        scrMaxMin.setViewportView(tblMaxMin);

        scrHistorial.setBorder(javax.swing.BorderFactory.createTitledBorder("Población turno a turno"));
        tblHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Turno", "Plantas", "Conejos", "Lobos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        if (tblHistorial.getColumnModel().getColumnCount() > 0) {
            tblHistorial.getColumnModel().getColumn(0).setPreferredWidth(80);
            tblHistorial.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblHistorial.getColumnModel().getColumn(2).setPreferredWidth(100);
            tblHistorial.getColumnModel().getColumn(3).setPreferredWidth(100);
        }
        tblHistorial.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblHistorial.setRowHeight(26);

        scrHistorial.setViewportView(tblHistorial);

        javax.swing.GroupLayout panelEstadisticasLayout = new javax.swing.GroupLayout(panelEstadisticas);
        panelEstadisticas.setLayout(panelEstadisticasLayout);
        panelEstadisticasLayout.setHorizontalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(scrMaxMin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(scrHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addContainerGap())
        );
        panelEstadisticasLayout.setVerticalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(scrMaxMin, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(scrHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addContainerGap())
        );
        tabsReporte.addTab("Estadísticas de población", panelEstadisticas);

        btnVolverSim.setText("Volver a la simulación");
        btnVolverSim.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnVolverSim.addActionListener(this::btnVolverSimActionPerformed);

        btnNuevaReporte.setText("Nueva simulación");
        btnNuevaReporte.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnNuevaReporte.addActionListener(this::btnNuevaReporteActionPerformed);

        javax.swing.GroupLayout panelReporteLayout = new javax.swing.GroupLayout(panelReporte);
        panelReporte.setLayout(panelReporteLayout);
        panelReporteLayout.setHorizontalGroup(
            panelReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelReporteLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(panelReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTituloReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCausa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCausaDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tabsReporte, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(panelReporteLayout.createSequentialGroup()
                                            .addComponent(btnVolverSim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(btnNuevaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addContainerGap())
        );
        panelReporteLayout.setVerticalGroup(
            panelReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelReporteLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblTituloReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblCausa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblCausaDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(tabsReporte, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnVolverSim, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnNuevaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap())
        );

        panelCards.add(panelReporte, "reporte");

        lblEstado.setText("Listo.");
        lblEstado.setFont(new java.awt.Font("Segoe UI", 0, 14));

        menuSimulacion.setText("Simulación");
        mnuNueva.setText("Nueva simulación");
        mnuNueva.addActionListener(this::mnuNuevaActionPerformed);
        menuSimulacion.add(mnuNueva);

        mnuIrSimulacion.setText("Ir a la simulación");
        mnuIrSimulacion.addActionListener(this::mnuIrSimulacionActionPerformed);
        menuSimulacion.add(mnuIrSimulacion);

        mnuRetomar.setText("Retomar simulación guardada");
        mnuRetomar.addActionListener(this::mnuRetomarActionPerformed);
        menuSimulacion.add(mnuRetomar);

        mnuSalir.setText("Salir");
        mnuSalir.addActionListener(this::mnuSalirActionPerformed);
        menuSimulacion.add(mnuSalir);

        barraMenu.add(menuSimulacion);

        menuReportes.setText("Reportes");
        mnuVerReporte.setText("Ver reporte final");
        mnuVerReporte.addActionListener(this::mnuVerReporteActionPerformed);
        menuReportes.add(mnuVerReporte);

        barraMenu.add(menuReportes);

        setJMenuBar(barraMenu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(panelCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addComponent(panelCards, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap()
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnComenzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComenzarActionPerformed
        controlador.comenzarSimulacion(txtPlantas.getText(), txtConejos.getText(), txtLobos.getText(),
                (String) cmbClima.getSelectedItem(), txtTurnos.getText());
    }//GEN-LAST:event_btnComenzarActionPerformed

    private void btnRetomarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetomarActionPerformed
        controlador.retomarSimulacion();
    }//GEN-LAST:event_btnRetomarActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
        controlador.avanzarTurno();
    }//GEN-LAST:event_btnAvanzarActionPerformed

    private void btnCambiarClimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarClimaActionPerformed
        controlador.cambiarClima((String) cmbClimaNuevo.getSelectedItem());
    }//GEN-LAST:event_btnCambiarClimaActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        controlador.agregarEntidad((String) cmbTipo.getSelectedItem(), txtEnergia.getText());
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnNuevaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaActionPerformed
        controlador.nuevaSimulacion();
    }//GEN-LAST:event_btnNuevaActionPerformed

    private void btnVerReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerReporteActionPerformed
        controlador.verReporte();
    }//GEN-LAST:event_btnVerReporteActionPerformed

    private void btnVolverSimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverSimActionPerformed
        controlador.verSimulacion();
    }//GEN-LAST:event_btnVolverSimActionPerformed

    private void btnNuevaReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaReporteActionPerformed
        controlador.nuevaSimulacion();
    }//GEN-LAST:event_btnNuevaReporteActionPerformed

    private void mnuNuevaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuNuevaActionPerformed
        controlador.nuevaSimulacion();
    }//GEN-LAST:event_mnuNuevaActionPerformed

    private void mnuIrSimulacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuIrSimulacionActionPerformed
        controlador.verSimulacion();
    }//GEN-LAST:event_mnuIrSimulacionActionPerformed

    private void mnuRetomarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuRetomarActionPerformed
        controlador.retomarSimulacion();
    }//GEN-LAST:event_mnuRetomarActionPerformed

    private void mnuSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSalirActionPerformed
        dispose();
    }//GEN-LAST:event_mnuSalirActionPerformed

    private void mnuVerReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuVerReporteActionPerformed
        controlador.verReporte();
    }//GEN-LAST:event_mnuVerReporteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnCambiarClima;
    private javax.swing.JButton btnComenzar;
    private javax.swing.JButton btnNueva;
    private javax.swing.JButton btnNuevaReporte;
    private javax.swing.JButton btnRetomar;
    private javax.swing.JButton btnVerReporte;
    private javax.swing.JButton btnVolverSim;
    private javax.swing.JComboBox<String> cmbClima;
    private javax.swing.JComboBox<String> cmbClimaNuevo;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel lblActividad;
    private javax.swing.JLabel lblAgregar;
    private javax.swing.JLabel lblCambiarClima;
    private javax.swing.JLabel lblCausa;
    private javax.swing.JLabel lblCausaDetalle;
    private javax.swing.JLabel lblCazador;
    private javax.swing.JLabel lblClima;
    private javax.swing.JLabel lblClimaActual;
    private javax.swing.JLabel lblConejos;
    private javax.swing.JLabel lblEnergia;
    private javax.swing.JLabel lblErrorConfig;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblIntervencion;
    private javax.swing.JLabel lblLobos;
    private javax.swing.JLabel lblNConejos;
    private javax.swing.JLabel lblNLobos;
    private javax.swing.JLabel lblNPlantas;
    private javax.swing.JLabel lblPlantas;
    private javax.swing.JLabel lblRangoConejos;
    private javax.swing.JLabel lblRangoLobos;
    private javax.swing.JLabel lblRangoPlantas;
    private javax.swing.JLabel lblRangoTurnos;
    private javax.swing.JLabel lblSubConfig;
    private javax.swing.JLabel lblTituloConfig;
    private javax.swing.JLabel lblTituloReporte;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JLabel lblTurnos;
    private javax.swing.JList<String> lstEventos;
    private javax.swing.JMenu menuReportes;
    private javax.swing.JMenu menuSimulacion;
    private javax.swing.JMenuItem mnuIrSimulacion;
    private javax.swing.JMenuItem mnuNueva;
    private javax.swing.JMenuItem mnuRetomar;
    private javax.swing.JMenuItem mnuSalir;
    private javax.swing.JMenuItem mnuVerReporte;
    private javax.swing.JPanel panelCards;
    private javax.swing.JPanel panelConfig;
    private javax.swing.JPanel panelEscenario;
    private javax.swing.JPanel panelEstadisticas;
    private javax.swing.JPanel panelEstado;
    private javax.swing.JPanel panelIntervencion;
    private javax.swing.JPanel panelPoblacion;
    private javax.swing.JPanel panelReporte;
    private javax.swing.JPanel panelResumen;
    private javax.swing.JPanel panelSimulacion;
    private javax.swing.JScrollPane scrEntidades;
    private javax.swing.JScrollPane scrEventos;
    private javax.swing.JScrollPane scrHistorial;
    private javax.swing.JScrollPane scrLongevos;
    private javax.swing.JScrollPane scrMaxMin;
    private javax.swing.JScrollPane scrNacMuertes;
    private javax.swing.JTabbedPane tabsReporte;
    private javax.swing.JTable tblEntidades;
    private javax.swing.JTable tblHistorial;
    private javax.swing.JTable tblLongevos;
    private javax.swing.JTable tblMaxMin;
    private javax.swing.JTable tblNacMuertes;
    private javax.swing.JTextField txtConejos;
    private javax.swing.JTextField txtEnergia;
    private javax.swing.JTextField txtLobos;
    private javax.swing.JTextField txtPlantas;
    private javax.swing.JTextField txtTurnos;
    // End of variables declaration//GEN-END:variables
}
