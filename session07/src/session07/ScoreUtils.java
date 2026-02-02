package session07;

public class ScoreUtils {
    private double[] scores;


    public ScoreUtils(double[] scores) {
      this.scores=scores;
    }

    public static boolean checkPass(double score){
        if(score >=5.0){
            return true ;
        }else{
            return false ;
        }
    }

    public static double calculateAverage(double[] scores){
        double avg = 0;
        for (int i=0 ;i<scores.length;i++){
            avg+=scores[i];
        }
       return (double) avg/scores.length ;
    }

    public static void main(String[] args) {
        double[] scores ={6.5,8.0,4.5};

        ScoreUtils value1 = new ScoreUtils(scores);
        double resultcheckpass= ScoreUtils.calculateAverage( scores);
        System.out.print("danh sách điểm: ");
        for (int i=0 ;i<scores.length;i++){
            System.out.printf("%.1f, ",scores[i]);
        }
        System.out.printf("\nđiểm trung bình cả lơp: %.2f",resultcheckpass);

        for (int i=0 ;i<scores.length;i++){
            System.out.printf("\nđiểm %.1f: %s",scores[i],ScoreUtils.checkPass(scores[i])?"đạt":"trượt");
        }
    }
}
