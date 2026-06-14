import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public static void main(String args[]){
    System.out.println("test es 1a: " + isEven(10));    
    System.out.println("test es 1b: " + isEven(9));    

    int[] nums = {2,3,10,5,6,9,8,1};

    System.out.println("\nArray dei integer per i test: "+ Arrays.toString(nums));

    System.out.println("\nEs 2 ---------- ");  
    calcAvg(nums);

    System.out.println("\nEs 3 ---------- ");
    printEvenIndexedNums(nums);

    System.out.println("\nEs 4 ---------- ");
    printMaxNumber(nums);

    System.out.println("\nEs 5 ---------- ");
    calcSommaInput();
}


//es 1
public static boolean isEven(int num){
    if(num%2==0)
        return true;

    return false;
}


// es 2
public static void calcAvg(int[] nums){
    int sumAll = 0;
    for(int num : nums){
        sumAll += num;
        //    System.out.println(sumAll);
    }
    int avgAll = sumAll/nums.length;
    System.out.println("la media di tutti i numeri integer è: " + avgAll);

    // media per numeri pari
    int sumEven = 0;
    for(int num : nums){
        if(isEven(num))
            sumEven += num;
    }
    int avgEven = sumEven/nums.length;
    System.out.println("la media di tutti i numeri integer è: " + avgEven);
    
    // media per numeri dispari
    int sumOdd = 0;
    for(int num : nums){
        if(!isEven(num))
            sumOdd += num;
    }
    int avgOdd = sumOdd/nums.length;
    System.out.println("la media di tutti i numeri integer è: " + avgOdd);
}

// es 3
public static void printEvenIndexedNums(int[] nums){
    for(int i=0;i<nums.length;i++){
        if(isEven(i))
            System.out.println("es 3: " + nums[i]);
            
    }
}

// es 4
public static void printMaxNumber(int[] nums){
    int max = 0;
    for(int i=0;i<nums.length;i++){
        if(nums[i]>max)
            max = nums[i];
    }

    System.out.println("Il numero maggiore dell'array è "+max);
}


// es 5
public static void calcSommaInput(){
    Scanner read = new Scanner(System.in);
    System.out.print("Inserisci un numero correspondente alla lunghezza di un array desiderato: ");

    int input = read.nextInt();
    int[] nums = new int[input];

    for(int i=0;i<input;i++){
        System.out.print("Inserisci un numero ["+i+"]: ");
        nums[i] = read.nextInt();
    }

    int somma = 0;
    for(int num : nums){
        somma += num;
    }

    System.out.println("numeri inseriti sono: "+ Arrays.toString(nums));
    System.out.println("la somma è: "+ somma);

    read.close();
}

public static boolean isPalindromo(String input){
    if(input == "")
        return false;

    // to be implemented :)

    return true;
}