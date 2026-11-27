package D2ArraysSet2;

public class Task6 {
    public static void main(String[] args){
        int [] numbers = {1,2,3,4,5,6,7,8};
        int greaterThanFirst = 0;
        for(int i = 0;i<numbers.length;i++){
            if(numbers[i]>numbers[0]){
                greaterThanFirst++;
            }
        }
        System.out.println("Greater than first: " + greaterThanFirst);
    }
}
