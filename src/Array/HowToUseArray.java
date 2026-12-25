package Array;

public class HowToUseArray {

    public static void main(String[] args) {

        int[] arr = new int[10];
        //10 element are store buy an arr
        arr[0]=10;

        System.out.println(arr.length);
        //length
        //min index = 0
        //max index = array.length - 1 = 9\



        int[] arra2 = {1,2,3,4,5,6,7,8,9,10,11,12};
            //index = {0,1,2,3,4,5,6,7,8,9,10,11}


        System.out.println("get the value from the array using index "+ arra2[3]);
        System.out.println("get the value from the array using index "+ arra2[5]);
        System.out.println("get the value from the array using index "+ arra2[2]);
        System.out.println("get the value from the array using index "+ arra2[8]);
    }
}
