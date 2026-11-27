package D2ArraysSet2;
public class Task2 {
    public static void main(String[] args) {
        int[] numbers = {-1, -2, -3, 1, 2, 3, 4, 5, 6, 0};
        int sum = 0;
        for(int el : numbers){
            if(el>0){
                sum+=el;
            }
        }
        System.out.println(sum);
    }
}