package Array;

public class pac4 {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10};

        int dup = arr[0];

        for ( int i  = 0 ; i < arr.length ; i++){

            for (int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j])
                    System.out.println("this are dupliacte value"+arr[i]);
                    dup = arr[0];
            }
        }
    }
}
