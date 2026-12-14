public class LargestArray {
    public static void main(String[]args){
        int[]numbers={44,90,78,65,67};
        int largest=numbers[0];

        for(int n:numbers){
            if(n>largest){
                largest=n;
            }
        }
        System.out.println("largest value: "+largest);
    }
    
}
