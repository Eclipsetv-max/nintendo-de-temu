package com.nintendo.temu;

import java.nio.file.Path;

public final class GameValidator {

    private GameValidator() {
    }

    public static boolean isNspFile(Path filePath) {
        if (filePath == null || filePath.getFileName() == null) {
            return false;
        }
        return filePath.getFileName().toString().toLowerCase().endsWith(".nsp");
    }
}
