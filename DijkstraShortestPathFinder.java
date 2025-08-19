package graphs.shortestpaths;

import graphs.BaseEdge;
import graphs.Graph;
import priorityqueues.DoubleMapMinPQ;
import priorityqueues.ExtrinsicMinPQ;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Computes shortest paths using Dijkstra's algorithm.
 * @see SPTShortestPathFinder for more documentation.
 */
public class DijkstraShortestPathFinder<G extends Graph<V, E>, V, E extends BaseEdge<V, E>>
    extends SPTShortestPathFinder<G, V, E> {

    protected <T> ExtrinsicMinPQ<T> createMinPQ() {
        return new DoubleMapMinPQ<>();
        /*
        If you have confidence in your heap implementation, you can disable the line above
        and enable the one below.
         */
        // return new ArrayHeapMinPQ<>();

        /*
        Otherwise, do not change this method.
        We override this during grading to test your code using our correct implementation so that
        you don't lose extra points if your implementation is buggy.
         */
    }

    @Override
    protected Map<V, E> constructShortestPathsTree(G graph, V start, V end) {

        ExtrinsicMinPQ<V> pq = createMinPQ();
        //Set<V> known = new HashSet<>();
        Map<V, E> edgeTo = new HashMap<>();
        Map<V, Double> distTo = new HashMap<>();

        if (Objects.equals(start, end)) {
            return edgeTo;
        }

        pq.add(start, 0.0);
        distTo.put(start, 0.0);

        while (!pq.isEmpty()) {
            V curr = pq.removeMin();
            if (Objects.equals(curr, end)) {
                return edgeTo;
            }

            for (E edge : graph.outgoingEdgesFrom(curr)) {
                V neighbor = edge.to();
                double newDist = distTo.get(curr) + edge.weight();

                if (!distTo.containsKey(neighbor) || newDist < distTo.get(neighbor)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, edge);

                    if (!pq.contains(neighbor)) {
                        pq.add(neighbor, newDist);
                    } else {
                        pq.changePriority(neighbor, newDist);
                    }
                }


            }
        }
        return edgeTo;
    }

    @Override
    protected ShortestPath<V, E> extractShortestPath(Map<V, E> spt, V start, V end) {

        List<E> path = new ArrayList<>();
        V curr = end;

        if (Objects.equals(start, end)) {
            return new ShortestPath.SingleVertex<>(start);
        }

        E edge = spt.get(end);
        if (edge == null) {
            return new ShortestPath.Failure<>();
        }

        while (spt.containsKey(curr)) {
            E currEdge = spt.get(curr);
            path.add(currEdge);
            curr = currEdge.from();

            if (curr.equals(start)) {
                Collections.reverse(path);
                return new ShortestPath.Success<>(path);
            }
        }
        return new ShortestPath.Failure<>();
    }

}
