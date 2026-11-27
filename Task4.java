package D2ArraysSet2;

public class Task4 {
    public static void main(String[] args){
        int[] numbers = {1,2,34,56,7,-23,5,123};
        int smallest = numbers[0];
        int smallestIndex = 0;
        for(int i = 0;i<numbers.length;i++){
            if(smallest>numbers[i]){
                smallest=numbers[i];
                smallestIndex = i;
            }
        }
        System.out.println("Min: " + smallest + " index: " + smallestIndex);
    }
}
