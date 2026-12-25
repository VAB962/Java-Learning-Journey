package Array;

public class pac3 {

    public static void main(String[] args) {

        int[] arr = {10, 25, 7, 99, 43};

        int max = arr[0];
        int secmax = arr[0];

        for (int i = 0 ; i<arr.length ; i++){

            if (arr[i]>max){
                secmax=max;
                max=arr[i];

            } else if (arr[i]>secmax) {
                secmax=arr[i];
            }

        }
        System.out.println("will get max value"+max);

        System.out.println("will get secound max value"+secmax);
    }
}
