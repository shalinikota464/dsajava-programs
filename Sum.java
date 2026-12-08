public class Sum {
    public static void main(String[] args){
        int[] arr={90,80,70,60,50,46};
        int sum=0;
        for(int i=0;i<=arr.length-1;i++){
            sum=sum+arr[i];
        }
        System.out.println("sum array elements:"+sum);
    }
    
}
