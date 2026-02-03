public class MarksArray {
    static void main(String[] args) {
        int [][] marks={
                {65,70,80},
                {55,60,75},
                {90,85,88}
        };
        int sum=0, count=0;

        for (int i=0; i<marks.length; i++){
            for (int j=0; j<marks.length; j++){
                System.out.println(marks[i][j]+" ");
            }
            System.out.println();
        }
        for (int[] row: marks){
            for (int value: row){
                sum +=value;
                count++;
            }
        }
        System.out.println("total= "+sum);
        System.out.println("Average= "+(sum/(double) count));
    }
}
