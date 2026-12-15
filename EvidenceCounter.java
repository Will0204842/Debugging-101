public class EvidenceCounter {
    public static void main(String[] args) {
        String[] clues = {"2", "3"}
        int total = countClues(clues);
        System.out.println("Total = " + total);
        System.out.println(isClosed(total) ? "CLOSED" : "OPEN");
    }

    static int countClues(String[] clues) {
        String a = clues[0];
        String b = clues[2];
        return Integer.parseInt(a + b);
    }

    static boolean isClosed(int total) {
        return total >= 5;
    }
}
