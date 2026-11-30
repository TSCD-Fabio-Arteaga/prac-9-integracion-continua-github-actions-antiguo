package test;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import software.ulpgc.pathfinder.GraphContainer;

import static org.junit.jupiter.api.Assertions.*;

public class GraphContainerErrorsTest {
	private GraphContainer container;

	@BeforeEach
	void setUp() {
		Graph<String, DefaultEdge> graph = new SimpleWeightedGraph<>(DefaultEdge.class);
		graph.addVertex("A");
		graph.addVertex("B");
		graph.addVertex("X");
		graph.addVertex("Y");
		graph.addEdge("A", "B");
		graph.setEdgeWeight("A", "B", 5.0);
		graph.addEdge("X", "Y");
		graph.setEdgeWeight("X", "Y", 1.0);
		container = new GraphContainer(graph);
	}

	@Test
	void shortestPathFailsWhenComponentsAreDisconnected() {
		var e = assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("A", "X"));
		assertEquals("No path exists between source and target", e.getMessage());
	}

	@Test
	void pathWeightFailsWhenComponentsAreDisconnected() {
		var e = assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "Y"));
		assertEquals("No path exists between source and target", e.getMessage());
	}

	@Test
	void pathWeightFailsWhenVertexDoesNotExist() {
		var e = assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "Z"));
		assertEquals("Source or target vertex does not exist in the graph", e.getMessage());
	}

	@Test
	void shortestPathFailsWhenSourceDoesNotExist() {
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("Z", "A"));
	}

	@Test
	void pathWeightBetweenConnectedVertices() {
		assertEquals(5.0, container.pathWeightBetween("A", "B"));
	}
}
