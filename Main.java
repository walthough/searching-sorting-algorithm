import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main (String [] args){
        int[] values = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        boolean isRunning = true;
        while(isRunning){

            printMenu();

            String choice = input.nextLine();

            if(choice.equalsIgnoreCase("q")){
                isRunning = false;
            }
            else if(choice.equals("1")){
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
                int num = input.nextInt();
                input.nextLine();
                System.out.println();
                LinearSearching(values, num);
                System.out.println();
            }
            else if(choice.equals("2")){
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
                int num = input.nextInt();
                input.nextLine();
                System.out.println();
                BinarySearching(values, num);
                System.out.println();
            }
            else if(choice.equals("3")){
                int[] numbers = randomNumbers(random);

                System.out.println();
                System.out.println("Data set before insertion sorting:");
                printNumbers(numbers);

                InsertionSorting(numbers);

                System.out.println();
                System.out.println("Data set after insertion sorting:");
                printNumbers(numbers);
                System.out.println();
            }
            else if(choice.equals("4")){
                int[] numbers = randomNumbers(random);

                System.out.println();
                System.out.println("Data set before merge sorting:");
                printNumbers(numbers);

                int[] temp = new int[numbers.length];
                MergeSorting(numbers, temp, 0, numbers.length - 1);

                System.out.println();
                System.out.println("Data set after merge sorting:");
                printNumbers(numbers);
                System.out.println();
            }
            else if(choice.equals("5")){
                System.out.println("Choice " + choice + " not implemented.");
                System.out.println();
            }
        }
        input.close();
    }

    private static void LinearSearching(int[] values, int num){
        boolean found = false;
        for(int i = 0; i < values.length; i++){
            if(values[i] == num){
                found = true;
                break;
            }
        }

        if(found){
            System.out.println("Found");
        }
        else{
            System.out.println("Not found");
        }
    }

    private static void BinarySearching(int[] values, int num){
        int low = 0;
        int high = values.length - 1;
        boolean found = false;

        while(low <= high){
            int middle = low + (high - low) / 2;
            if(values[middle] == num){
                found = true;
                break;
            }
            else if(num < values[middle]){
                high = middle - 1;
            }
            else{
                low = middle + 1;
            }
        }

        if(found){
            System.out.println("Found");
        }
        else{
            System.out.println("Not found");
        }
    }

    private static void InsertionSorting(int[] numbers){
        for(int i = 1; i < numbers.length; i++){
            int current = numbers[i];
            int j;
            for(j = i - 1; j >= 0 && numbers[j] > current; j--){
                numbers[j + 1] = numbers[j];
            }
            numbers[j + 1] = current;
        }
    }

    private static void MergeSorting(int[] numbers, int[] temp, int left, int right){
        if(left >= right){
            return;
        }

        int middle = left + (right - left) / 2;
        MergeSorting(numbers, temp, left, middle);
        MergeSorting(numbers, temp, middle + 1, right);

        int first = left;
        int second = middle + 1;
        int index = left;

        while(first <= middle && second <= right){
            if(numbers[first] <= numbers[second]){
                temp[index++] = numbers[first++];
            }
            else{
                temp[index++] = numbers[second++];
            }
        }
        while(first <= middle){
            temp[index++] = numbers[first++];
        }
        while(second <= right){
            temp[index++] = numbers[second++];
        }

        for(int i = left; i <= right; i++){
            numbers[i] = temp[i];
        }
    }

    private static int[] randomNumbers(Random random){
        int[] numbers = new int[10];
        for(int i = 0; i < numbers.length; i++){
            numbers[i] = random.nextInt(201) - 100;
        }
        return numbers;
    }

    private static void printNumbers(int[] numbers){
        for(int i = 0; i < numbers.length - 1; i++){
            System.out.print(numbers[i] + " ");
        }
        System.out.println(numbers[numbers.length - 1]);
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   n^2 type of sorting");
        System.out.println("4)   n * log(n) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice:  ");
    }
}
