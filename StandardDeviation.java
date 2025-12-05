
import java.util.Arrays;
public class StandardDeviation{
public static void main(String[]args){

//    int[] arrayList = {2, 5, 3, 8, 7, -3};
//    int[] arrayList = {48, 36, 10, 19, 12, 17};
    int[] arrayList = {5, 6, 12, -7};
    int number = 5;

//    System.out.println(sumOfArray(arrayList));
//    System.out.println(lenghtOfArray(arrayList));
//    System.out.println(meanOfArray(arrayList));
//    System.out.println(Arrays.toString(deviationOfArray(arrayList)));
//    System.out.println(Arrays.toString(arrayOfNumbers(arrayList)));
//    System.out.println(Arrays.toString(largestIndex(arrayList)));
//    System.out.println(differenceOfIndex(arrayList));
//    System.out.println(Arrays.toString(twoIndex(arrayList, number)));
    


}

public static int sumOfArray(int[] userInput){
     
    int sum = 0;

    for(int count = 0; count < userInput.length; count++){
            sum += userInput[count];
            
    }
        
         return sum;
   }    


public static int lenghtOfArray(int[] userInput){

    int length = userInput.length;
            

        return length;
       

}


public static double meanOfArray(int[] userInput){

    int lengthOf = lenghtOfArray(userInput);
    int sumOf = sumOfArray(userInput);

        double mean = (double)sumOf/lengthOf;

        return (double)mean;

}
 

public static double[] deviationOfArray(int[] userInput){
    double [] deviationArray = new double [userInput.length];
    double deviation;
    double subtraction;
    double mean = meanOfArray(userInput);
    for(int count = 0; count < userInput.length; count++){
        subtraction = userInput[count] - mean;
        deviationArray[count] = subtraction;
    }

        return deviationArray;  
  }             


//public static double[] deviationOfArray(int[] userInput){
//    double [] deviationSquare = new double [userInput.length];
//    double deviation;
//    double subtraction;
//    for(int count = 0; count < userInput.length; count++){
//        deviation
//    }
//
//        return deviationArray;  
//  }             
//

public static int [] arrayOfNumbers(int[] userInput){
    int [] numbers = new int [userInput.length];
    
        for(int count = 0; count < userInput.length; count++){
           if(userInput[count] % 2 == 0){
                numbers[count] = userInput[count] * userInput[count];}
            
             else numbers[count] = userInput[count] + 1; 
    }
            return numbers;
}


public static int [] largestIndex(int[] userInput){
    int [] numbers = new int [2];
    int largest = userInput[0];
    int smallest = userInput[0];
        for(int count = 0; count < userInput.length; count++){
            if(userInput[count] >= largest){largest = userInput[count];
                    numbers[0] = count;}
 
            if(userInput[count] < smallest){smallest = userInput[count];
                    numbers[1] = count;}
    }
        return numbers;
}


public static int differenceOfIndex(int[] userInput){
    int largest = userInput[0];
    int smallest = userInput[0];
           for(int count = 0; count < userInput.length; count++){
            if(userInput[count] > largest){largest = userInput[count];}
            if(userInput[count] < smallest){smallest = userInput[count];}
       }
        return largest - smallest;
}
           

public static int[] twoIndex(int[] userInput, int number){
    int [] numbers = new int [2];
    for(int count = 0; count < userInput.length; count++){
        for(int index = 0; count < userInput.length; count++){
                if(userInput[count] + userInput[count] == 0)
            }
        }            

    
    
}
           
   





      
}
