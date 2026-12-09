import java.util.Scanner;
public class StudentGrades{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of Students enrolled: ");
        int students = input.nextInt();
        System.out.print("Enter the number of quizzes: ");
        int quiz = input.nextInt();
        int[][] profile = new int[students][quiz];
        for(int index =  0; index < profile.length; index++){
            for(int count = 0; count < profile[index].length; count++){
                System.out.printf("Enter Student %d score for quiz %d: ", index + 1, count + 1);
                int score = input.nextInt();
                if(score >= 0 && score <= 100){
                    profile[index][count] = score;
                }else{
                    while(score < 0 || score > 100){
                        System.out.print("Invalid Input! Enter a score between 0 and 100! \n");
                        System.out.printf("Enter Student %d score for quiz %d: ", index + 1, count + 1);
                        score = input.nextInt();
                    }
                     profile[index][count] = score;
                }
            }
        }
        double[] averageScore = new double[students];
        int averageIndex = 0;
        for(int[] student : profile){
            double average = 0;
            double sum = 0;
            for(int score : student){
                sum += score;
            }
            average = sum/student.length;
            averageScore[averageIndex] = average;
            averageIndex++;
        }

        double[] quizAverage = new double[quiz];
        int quizAverageIndex = 0;
        for(int count = 0; count < quiz; count++){
            double sum = 0;
            double average = 0;
            for(int index = 0; index < students; index++){
                sum += profile[index][count];
            }

            average = sum/profile.length;
            System.out.println(profile.length + " " + sum);
            quizAverage[quizAverageIndex] = average;
            quizAverageIndex++;
            
        }
        double largest = quizAverage[0];
        int largestIndex = 1;
        for(int index = 0; index < quizAverage.length; index++){
            if(quizAverage[index] > largest){
                largest = quizAverage[index];
                largestIndex = index;
            }
        }
        System.out.println("********** QUIZ GRADE REPORT ==========");
        System.out.printf("%s", "Student");
        for(int index = 0; index < profile[0].length; index++){
            System.out.printf("\t%s %d", "QUIZ", index + 1); 
        }
        System.out.printf("\t%s%n", "Average");
        for(int count = 0; count < profile.length; count++){
            System.out.printf("%d", count + 1);
            for(int index = 0; index < profile[0].length; index++){
                System.out.printf("\t%d", profile[count][index]);
            }
            System.out.printf("\t%.2f%n", averageScore[count]);
        }

        System.out.printf("Quiz Averages: ");
        for(int index = 0; index < quizAverage.length; index++){
            System.out.printf("\t%s %d: %.2f", "QUIZ", index + 1, quizAverage[index]); 
        }
        System.out.printf("%nBest Average is QUIZ %d: %.2f%n", largestIndex, largest);
        
    }
}
