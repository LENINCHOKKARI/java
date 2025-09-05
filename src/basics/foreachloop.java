////also called as enchanced for loop::::
public class foreachloop {

    public static void main(String[] args) {

        int nums[] = new int[4];
        nums[0] = 4;
        nums[1] = 6;
        nums[2] = 8;
        nums[3] = 5;

        // for(int i=0; i<nums.length; i++){
        //     System.out.println(nums[i]);
        // }

        for(int n :nums){
            System.err.println(n);
        }

        
    }
    
}
