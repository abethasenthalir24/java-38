class Solution3 {

    public int passThePillow(int n, int time) {
        int cycle = 2 * (n - 1);
        int t = time % cycle;

        if (t <= n - 1) {
            return 1 + t;
        } else {
            return n - (t - (n - 1));
        }
    }

    public static void main(String[] args) {
        Solution3 s3 = new Solution3();

        
        int n = 4;
        int time = 5;

        System.out.println("Person holding the pillow: " + s3.passThePillow(n, time));
    }
}
