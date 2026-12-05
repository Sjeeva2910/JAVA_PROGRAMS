import java.util.Arrays;
class MoveZeroes {////success i thinkkk
   public void moveZeroes(int[]nums){
    int compareElement=0;
    for(int i=1;i<nums.length;i++){
        if(nums[compareElement]==0 && nums[i]!=0){
            int temp=nums[i];
            nums[i]=nums[compareElement];
            nums[compareElement]=temp;
            compareElement++;
        }
        if(nums[compareElement]!=0){
            compareElement++;

        }
    }
   }
   public static void main(String args[]){
    MoveZeroes obj=new MoveZeroes();
    int nums[]={0,1,0,1,1};
    obj.moveZeroes(nums);
    System.out.println(Arrays.toString(nums));
    
   }
}
   
    