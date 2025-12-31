class Solution4 {

    public boolean hasAlternatingBits(int n) {
        int x = n ^ (n >> 1);
        return (x & (x + 1)) == 0;
    }

    public static void main(String[] args) {
        Solution4 s4 = new Solution4();

        
        int n = 10; 

        System.out.println("Has alternating bits: " + s4.hasAlternatingBits(n));
    }
}

