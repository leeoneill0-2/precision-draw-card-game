package precisiondraw;

public class Scoring {

    //  scoring rules
     //<target...
    public static int score(int total, int target) {
        if (total == target) return -5;
        if (total < target) return target - total;
        return 2 * (total - target);
    }
}
