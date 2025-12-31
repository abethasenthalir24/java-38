class Solution5 {

    public boolean canWinNim(int n) {
        return (n % 4) != 0;
    }

    public static void main(String[] args) {
        Solution5 s5 = new Solution5();

        int n = 7;

        System.out.println("Can win Nim: " + s5.canWinNim(n));
    }
}

