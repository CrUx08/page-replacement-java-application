
public class LRU {

    public static void main(String[] args) {

        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};

        int[] frames = {-1, -1, -1};
        int[] lastUsed = new int[3];

        int faults = 0;
        int hits = 0;

        // Process each page request
        for (int t = 0; t < pages.length; t++) {

            int page = pages[t];
            int foundIndex = -1;

            // 1. Check whether the page is already in memory
            for (int i = 0; i < 3; i++) {
                if (frames[i] == page) {
                    foundIndex = i;
                    break;
                }
            }

            // 2. If found, update its last-used position
            if (foundIndex != -1) {

                hits++;
                lastUsed[foundIndex] = t;

                System.out.print(page + " -> HIT ");

            } else {

                // 3. Page is missing: this is a page fault
                faults++;

                int target = -1;

                // Look for an empty frame first
                for (int i = 0; i < 3; i++) {
                    if (frames[i] == -1) {
                        target = i;
                        break;
                    }
                }

                // 4. If memory is full, find the least recently used page
                if (target == -1) {

                    target = 0;

                    for (int i = 1; i < 3; i++) {
                        if (lastUsed[i] < lastUsed[target]) {
                            target = i;
                        }
                    }
                }

                // 5. Put the new page into the selected frame
                frames[target] = page;
                lastUsed[target] = t;

                System.out.print(page + " -> FAULT ");
            }

            System.out.println(java.util.Arrays.toString(frames));
        }

        System.out.println("Total faults: " + faults);
        System.out.println("Total hits: " + hits);
    }
}
