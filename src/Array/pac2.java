package Array;

public class pac2 {

    public static void main(String[] args) {

        int[] arr = {50, 20, 80, 15, 60};

        int min = arr[0];

        for ( int i = 1 ; i< arr.length ; i++){

            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.printf("minimum value"+min);
    }
}
