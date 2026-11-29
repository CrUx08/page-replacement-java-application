
public class FIFO {

    public static void main(String[] args) {

        int[] pages = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};

        int[] frames = new int[3];

        int faults = 0;
        int hits = 0;
        int count = 0;

        for (int page : pages) {

            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (frames[i] == page) {
                    found = true;
                    break;
                }
            }

            if (found) {
                hits++;
                System.out.print(page + " -> HIT");
            } else {

                faults++;

                if (count < 3) {
                    frames[count] = page;
                    count++;
                } else {

                    for (int i = 0; i < 2; i++) {
                        frames[i] = frames[i + 1];
                    }

                    frames[2] = page;
                }

                System.out.print(page + " -> FAULT: ");

            }

            System.out.println(
                java.util.Arrays.toString(frames)
            );
        }

        System.out.println("Total faults: " + faults);
        System.out.println("Total hits: " + hits);
    }
}
