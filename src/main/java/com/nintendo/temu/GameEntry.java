package com.nintendo.temu;

import java.nio.file.Path;

public record GameEntry(String title, Path filePath) {

    @Override
    public String toString() {
        return title + " (" + filePath.getFileName() + ")";
    }
}
