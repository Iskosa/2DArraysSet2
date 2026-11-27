package D2ArraysSet2;

public class Task8 {
    public static void main(String[] args){
        double average = 0;
        int sum = 0;
        int above = 0;
        int[] temp = {8, 7, 7, 6, 5, 8, 4};
        for(int el : temp){
            System.out.print(el + " ");
            sum+=el;
        }
        System.out.println();
        average = (double) sum / temp.length;
        for(int el : temp){
            if(el > average){
                above++;
            }
        }
        System.out.println("Average: " + average + " Above: " + above);
    }
}
