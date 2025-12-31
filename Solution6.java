class Solution6 {

    public boolean isSameAfterReversals(int num) {
        return num == 0 || num % 10 != 0;
    }

    public static void main(String[] args) {
        Solution6 s6 = new Solution6();

      
        int num = 120;

        System.out.println("Is same after reversals: " + s6.isSameAfterReversals(num));
    }
}
