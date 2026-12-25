package Array;

public class pac1 {

    public static void main(String[] args) {

        int[] arr = {50, 20, 80, 15, 60};

        int max = arr[0];

        for( int i =1 ; i < arr.length ; i++){

            if(arr[i]>max){
                max = arr[i];
            }

        }
        System.out.printf("largest no"+max);
    }
}
