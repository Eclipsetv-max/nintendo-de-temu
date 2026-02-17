package com.nintendo.temu;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {

    private final DefaultListModel<GameEntry> gameListModel = new DefaultListModel<>();
    private final JList<GameEntry> gameList = new JList<>(gameListModel);
    private final JLabel statusLabel = new JLabel("Listo para añadir juegos .nsp");
    private final List<GameEntry> games = new ArrayList<>();

    public MainWindow() {
        super("Nintendo NSP Launcher (Java)");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addGameButton = new JButton("Añadir juego (.nsp)");
        JButton playGameButton = new JButton("Jugar juego seleccionado");

        topPanel.add(addGameButton);
        topPanel.add(playGameButton);

        add(topPanel, BorderLayout.NORTH);

        gameList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(gameList), BorderLayout.CENTER);

        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(statusLabel, BorderLayout.SOUTH);

        addGameButton.addActionListener(e -> addGame());
        playGameButton.addActionListener(e -> playSelectedGame());
    }

    private void addGame() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Selecciona un juego NSP");
        int result = chooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            statusLabel.setText("Selección cancelada.");
            return;
        }

        Path selectedPath = chooser.getSelectedFile().toPath();
        if (!GameValidator.isNspFile(selectedPath)) {
            statusLabel.setText("Archivo no válido. Solo se permiten archivos .nsp");
            JOptionPane.showMessageDialog(this,
                    "Debes seleccionar un archivo con extensión .nsp",
                    "Archivo inválido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String defaultTitle = chooser.getSelectedFile().getName().replaceFirst("(?i)\\.nsp$", "");
        String title = JOptionPane.showInputDialog(this,
                "Nombre del juego:",
                defaultTitle);

        if (title == null || title.isBlank()) {
            title = defaultTitle;
        }

        GameEntry entry = new GameEntry(title.trim(), selectedPath);
        games.add(entry);
        gameListModel.addElement(entry);
        statusLabel.setText("Juego añadido: " + entry.title());
    }

    private void playSelectedGame() {
        GameEntry selected = gameList.getSelectedValue();
        if (selected == null) {
            statusLabel.setText("Selecciona un juego para jugar.");
            JOptionPane.showMessageDialog(this,
                    "Primero selecciona un juego de la lista.",
                    "Sin selección",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String emulatorPathInput = JOptionPane.showInputDialog(this,
                "Ruta del emulador compatible (Ryujinx/Yuzu):",
                "/usr/bin/ryujinx");

        if (emulatorPathInput == null || emulatorPathInput.isBlank()) {
            statusLabel.setText("No se indicó ruta de emulador.");
            return;
        }

        EmulatorLauncher launcher = new EmulatorLauncher(Path.of(emulatorPathInput.trim()));
        try {
            launcher.launch(selected);
            statusLabel.setText("Intentando arrancar: " + selected.title());
            JOptionPane.showMessageDialog(this,
                    "Se lanzó el juego en el emulador configurado.",
                    "Lanzamiento",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            statusLabel.setText("Error al arrancar: " + ex.getMessage());
            JOptionPane.showMessageDialog(this,
                    "No se pudo iniciar el juego. Verifica que el emulador exista y sea compatible.\n" + ex.getMessage(),
                    "Error de lanzamiento",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
