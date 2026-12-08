package org.psp.regression;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.nio.file.Files;
import static org.junit.jupiter.api.Assertions.*;

class InputFileReaderTest {
    @TempDir Path dir;
    @Test void readsRowsAndComments() throws Exception {
        Path file = dir.resolve("data.txt");
        Files.writeString(file, "# history\n1,2,3,4\n2;3;4;5\n3 4 5 6\n4,5,6,7\n5,6,7,8\n8,9,10\n");
        InputData input = new InputFileReader().read(file);
        assertEquals(5, input.historical().size()); assertEquals(new EstimateInput(8,9,10), input.estimate());
    }
    @Test void reportsBadAndMissingData() throws Exception {
        Path file = dir.resolve("bad.txt"); Files.writeString(file, "x,y,z,w\n1,2,3\n");
        assertThrows(IllegalArgumentException.class, () -> new InputFileReader().read(file));
    }
    @Test void rejectsWrongExtension() {
        assertThrows(IllegalArgumentException.class, () -> new InputFileReader().read(dir.resolve("x.csv")));
    }
}
