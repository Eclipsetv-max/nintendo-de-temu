package com.nintendo.temu;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EmulatorLauncher {

    private final Path emulatorBinary;

    public EmulatorLauncher(Path emulatorBinary) {
        this.emulatorBinary = emulatorBinary;
    }

    public Process launch(GameEntry gameEntry) throws IOException {
        if (gameEntry == null) {
            throw new IllegalArgumentException("No hay juego seleccionado.");
        }
        if (!Files.exists(emulatorBinary)) {
            throw new IOException("No se encontró el emulador en: " + emulatorBinary);
        }

        List<String> command = new ArrayList<>();
        command.add(emulatorBinary.toString());
        command.add(gameEntry.filePath().toString());

        return new ProcessBuilder(command)
                .redirectErrorStream(true)
                .start();
    }
}
