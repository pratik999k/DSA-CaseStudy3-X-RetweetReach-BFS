import java.util.*;

public class RetweetReachBFS {

    static class Graph {

        Map<String,
                List<String>>
                graph =
                new HashMap<>();

        void addEdge(
                String from,
                String to
        ) {

            graph.putIfAbsent(
                    from,
                    new ArrayList<>()
            );

            graph.get(from)
                    .add(to);
        }

        int bfsReach(
                String source,
                int maxDepth
        ) {

            Queue<String>
                    queue =
                    new LinkedList<>();

            Queue<Integer>
                    level =
                    new LinkedList<>();

            Set<String>
                    visited =
                    new HashSet<>();

            queue.add(source);
            level.add(0);

            visited.add(source);

            while (
                    !queue.isEmpty()
            ) {

                String current =
                        queue.poll();

                int depth =
                        level.poll();

                if (
                        depth == maxDepth
                )
                    continue;

                for (
                        String next :
                        graph.getOrDefault(
                                current,
                                new ArrayList<>()
                        )
                ) {

                    if (
                            !visited.contains(
                                    next
                            )
                    ) {

                        visited.add(
                                next
                        );

                        queue.add(
                                next
                        );

                        level.add(
                                depth + 1
                        );
                    }
                }
            }

            return visited.size();
        }
    }

    public static void main(
            String[] args
    ) {

        Graph g =
                new Graph();

        g.addEdge("A", "B");
        g.addEdge("A", "C");

        g.addEdge("B", "D");
        g.addEdge("B", "E");

        g.addEdge("C", "E");
        g.addEdge("C", "F");

        g.addEdge("D", "G");

        g.addEdge("E", "H");

        g.addEdge("F", "I");

        int reach =
                g.bfsReach(
                        "A",
                        3
                );

        System.out.println(
                "Source User: A"
        );

        System.out.println(
                "Traversal Depth: 3"
        );

        System.out.println(
                "Predicted Reach = "
                        + reach
                        + " users"
        );

        System.out.println(
                "\nVisited Set Prevented Duplicate Counting"
        );

        System.out.println(
                "Complexity = O(V + E)"
        );
    }
}