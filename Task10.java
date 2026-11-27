package D2ArraysSet2;

public class Task10 {
    public static void main(String[] args){
        int [][] numbers = {
                {0,2,3},
                {4,0,6},
                {0,8,0}
        };
        int zero = 0;
        for(int i = 0;i<numbers.length;i++){
            for (int j = 0;j<numbers[i].length;j++){
                if(numbers[i][j]==0){
                    zero++;
                }
            }
        }
        System.out.println("Zeros: " + zero);
    }
}
