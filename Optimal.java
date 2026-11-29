
public class Optimal {

    public static void main(String[] args) {

        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};

        int[] frames = {-1, -1, -1};

        int faults = 0;
        int hits = 0;

        for (int t = 0; t < pages.length; t++) {

            int page = pages[t];

            boolean found = false;

            // 1. Check if page is already in memory
            for (int i = 0; i < 3; i++) {
                if (frames[i] == page) {
                    found = true;
                    break;
                }
            }

            if (found) {

                hits++;
                System.out.print(page + " -> HIT ");

            } else {

                faults++;

                int target = -1;

                // 2. Find an empty frame
                for (int i = 0; i < 3; i++) {
                    if (frames[i] == -1) {
                        target = i;
                        break;
                    }
                }

                // 3. If full, look into the future
                if (target == -1) {

                    int farthest = -1;

                    for (int i = 0; i < 3; i++) {

                        int nextUse = -1;

                        for (int j = t + 1; j < pages.length; j++) {

                            if (frames[i] == pages[j]) {
                                nextUse = j;
                                break;
                            }
                        }

                        // Never used again: replace immediately
                        if (nextUse == -1) {
                            target = i;
                            break;
                        }

                        // Find the page used farthest in the future
                        if (nextUse > farthest) {
                            farthest = nextUse;
                            target = i;
                        }
                    }
                }

                // 4. Replace the selected page
                frames[target] = page;

                System.out.print(page + " -> FAULT ");
            }

            System.out.println(java.util.Arrays.toString(frames));
        }

        System.out.println("Total faults: " + faults);
        System.out.println("Total hits: " + hits);
    }
}
