package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;
import software.ulpgc.pathfinder.GraphContainer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileGraphLoaderTest {
	@TempDir
	Path tempDir;

	@Test
	void loadsValidGraphFromFile() throws IOException {
		GraphContainer container = load("A,B,1.0", "B,C,2.0", "A,C,10.0");
		assertEquals(List.of("A", "B", "C"), container.shortestPathBetween("A", "C"));
		assertEquals(3.0, container.pathWeightBetween("A", "C"));
	}

	@Test
	void ignoresLinesWithWrongNumberOfFields() throws IOException {
		GraphContainer container = load("A,B,1.0", "linea-invalida", "B,C");
		assertEquals(List.of("A", "B"), container.shortestPathBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("A", "C"));
	}

	@Test
	void ignoresLinesWithNonNumericWeight() throws IOException {
		GraphContainer container = load("A,B,1.0", "B,C,pesado");
		assertEquals(1.0, container.pathWeightBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "C"));
	}

	@Test
	void emptyFileProducesEmptyGraph() throws IOException {
		GraphContainer container = load();
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("A", "B"));
	}

	@Test
	void missingFileThrowsIOException() {
		FileGraphLoader loader = new FileGraphLoader(tempDir.resolve("no-existe.csv").toFile());
		assertThrows(IOException.class, loader::load);
	}

	private GraphContainer load(String... lines) throws IOException {
		File file = Files.write(tempDir.resolve("graph.csv"), List.of(lines)).toFile();
		return new FileGraphLoader(file).load();
	}
}
