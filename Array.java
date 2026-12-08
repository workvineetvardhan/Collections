package Collections;

import java.util.*;


public class  Array{
    public static void main(String arg[]){
        ArrayList<Integer>arr=new ArrayList<>();
        System.out.println("Enter the number :");
        Scanner sc=new Scanner(System.in);
        // Dynamic Size input 
        
        while(sc.hasNextLine()){

            String input=sc.nextLine().trim();

            if(input.isEmpty()){
                break;
            }

            try{
                arr.add(Integer.parseInt(input));

            }
            catch(NumberFormatException e){
                 System.out.println("Please Enter a Valid number!!! ");
            }
       
        }
        Collections.sort(arr);
        for(int it:arr){
            System.out.println("Num: "+it);
        }
        sc.close();

    }
}