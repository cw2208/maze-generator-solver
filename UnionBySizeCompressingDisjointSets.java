package disjointsets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A quick-union-by-size data structure with path compression.
 * @see DisjointSets for more documentation.
 */
public class UnionBySizeCompressingDisjointSets<T> implements DisjointSets<T> {
    // Do NOT rename or delete this field. We will be inspecting it directly in our private tests.
    List<Integer> pointers;
    Map<T, Integer> ids;
    //ArrayList<Integer> compress;

    /*
    However, feel free to add more fields and private helper methods. You will probably need to
    add one or two more fields in order to successfully implement this class.
    */

    public UnionBySizeCompressingDisjointSets() {
        this.pointers = new ArrayList<>();
        this.ids = new HashMap<>();
        //this.compress = new ArrayList<Integer>();
    }

    @Override
    public void makeSet(T item) {
        ids.put(item, pointers.size());
        pointers.add(-1);
    }

    @Override
    public int findSet(T item) {
        Integer index = ids.get(item);
        //List<Integer> compress = new ArrayList<>();
        if (index == null) {
            throw new IllegalArgumentException(item + " is not in any set.");
        }

        index = findRoot(index);
        // while (pointers.get(index) >= 0) {
        //     index = pointers.get(index);
        //     compress.add(index);
        // }
        //
        // for (int i = 0; i < compress.size() - 1; i++) {
        //     pointers.set(compress.get(i), index);
        // }
        //
        // compress.clear();

        return index;
    }

    private int findRoot(int index) {
        if (pointers.get(index) < 0) {
            return index;
        } else {
            int root = findRoot(pointers.get(index));
            pointers.set(index, root);
            return root;
        }
    }

    @Override
    public boolean union(T item1, T item2) {
        int rootA = this.findSet(item1);
        int rootB = this.findSet(item2);


        if (rootA == rootB) {
            return false;
        }

        if (-1 * pointers.get(rootA) >= -1 * pointers.get(rootB)) {

            //ids.union(item2, item1);
            pointers.set(rootA, pointers.get(rootA) + (pointers.get(rootB)));
            pointers.set(rootB, rootA);

        } else {
            //ids.union(item1, item2);
            pointers.set(rootB, pointers.get(rootB) + (pointers.get(rootA)));
            pointers.set(rootA, rootB);
        }

        return true;
    }
}
