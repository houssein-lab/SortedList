import java.util.ArrayList;

public class SortedList {
    private final ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    // Insert while keeping sorted order
    public void add(String value) {
        int index = findInsertIndex(value);
        list.add(index, value);
    }

    // Binary search
    public int search(String value) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareToIgnoreCase(list.get(mid));

            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return -low - 1; // insertion point
    }

    private int findInsertIndex(String value) {
        int low = 0;
        int high = list.size();

        while (low < high) {
            int mid = (low + high) / 2;
            if (value.compareToIgnoreCase(list.get(mid)) > 0)
                low = mid + 1;
            else
                high = mid;
        }
        return low;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }
}
