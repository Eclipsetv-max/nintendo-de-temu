package com.nintendo.temu;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class GameValidatorTest {

    @Test
    void acceptsNspExtension() {
        assertTrue(GameValidator.isNspFile(Path.of("zelda.nsp")));
        assertTrue(GameValidator.isNspFile(Path.of("MARIO.NSP")));
    }

    @Test
    void rejectsNonNspExtension() {
        assertFalse(GameValidator.isNspFile(Path.of("pokemon.zip")));
        assertFalse(GameValidator.isNspFile(Path.of("readme.txt")));
    }
}
