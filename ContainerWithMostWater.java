public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int watercontaining=Integer.MIN_VALUE;
        for(int i=0;i<height.length;i++){
            int heights=Math.min(height[left],height[right]);
            int widthchecking=right-left;
            int width=heights*widthchecking;
            if(width>watercontaining){
                watercontaining=width;
            }
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }                        
        }
        return watercontaining;
    }

    public static void main(String[] args) {
        ContainerWithMostWater obj = new ContainerWithMostWater();
        int height[] = {1,8,6,2,5,4,8,3,7};
        int result = obj.maxArea(height);
        System.out.println(result);
    }
}