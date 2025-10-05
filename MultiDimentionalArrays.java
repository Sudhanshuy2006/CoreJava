public class MultiDimentionalArrays {

    public static void main(String[] args) {
        int nums[][] = new int[4][5];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                nums[i][j] = (int) (Math.random() * 10);

            }

        }
        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 5; j++) {

                System.out.print(nums[i][j] + " ");
            }
            System.out.println();

        }
        
        //enhanced arrays 
        for (int n[]: nums) {                       //n is single arrays not a single value....so it is enhanced arrays...
            for (int m : n) { //m is taking value from n so will be print m ..
                System.out.print(m + " ");
            }
            System.out.println();
        }

    }
}