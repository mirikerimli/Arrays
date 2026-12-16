import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
       // Task1) 10 ölçülü array yarat, elementlərini ekrana çap et.
//        int [] arr = {1,2,3,4,5,6,7,8,9,10};
//        for(int i=0; i<arr.length; i++) {
//            System.out.println(arr[i]);
//        }
        //Task2) Arrayin bütün elementlərinin cəmini və ədədi ortasını tap.
//        int sum = 0;
//        int average = 0;
//        int [] arr = {1,2,3,4,5,6,7,8,9,10};
//        for(int i=0; i<arr.length; i++) {
//            sum+=arr[i];
//        }
//        average=sum/arr.length;
//        System.out.println(sum);
//        System.out.println(average);
        //Task3) Arrayin neçə cüt, neçə tək elementi olduğunu tap.
//        int evenCount = 0;
//        int oddCount = 0;
//        int [] arr = {1,2,3,4,5,6,7,8,9,10};
//        for(int i=0; i<arr.length; i++) {
//            if(arr[i]%2 ==0) {
//                evenCount++;
//            }
//            else{
//                oddCount++;
//            }
//        }
//        System.out.println(evenCount);
//        System.out.println(oddCount);
        //Task4) Arrayin ən böyük və ən kiçik elementini tap.
//        int [] arr = {1,-2,-33,4,45,-8,7,2,9,10};
//        int min = arr[0];
//        int max = arr[0];
//        for (int i = 0; i<arr.length; i++) {
//            if(max<arr[i]) {
//                max = arr[i];
//            }
//            if(min>arr[i]) {
//                min = arr[i];
//            }
//        }
//        System.out.println(min);
//        System.out.println(max);
        //Task5) Arrayin elementlərini sondan əvvələ doğru çap et.
//        int [] arr = {1,-2,-33,4,45,-8,7,2,9,10};
//        for (int i = arr.length -1; i>=0; i--) {
//            System.out.println(arr[i]);
//        }
        //Task6) İstifadəçi bir ədəd daxil edir. Bu ədəd arraydadırsa indeksini, yoxdursa "Tapılmadı" yaz.
        Scanner scanner = new Scanner(System.in);
        int [] arr = {1,-2,-33,4,45,-8,7,-2,9,10};
        boolean isExist = false;
        System.out.println("Type any number");
        int number = scanner.nextInt();
        for(int i =0; i<arr.length; i++) {
            if(number == arr[i]) {
               isExist = true;
                System.out.println("Index of the number is " + i);
            }
        }
        if(!isExist) {
            System.out.println("This number not found");
        }

        scanner.close();
    }
}
