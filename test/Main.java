package test;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String n = obj.nextLine();
    
        if(iswonderful(n)){
            System.out.println("Wonder");
        }else{
            System.out.println("-1");
        }
    }
    public static boolean iswonderful(String input){
        Set<Character> charset=new HashSet<Character>();
        for(char c:input.toCharArray()){
            charset.add(c);
            if(charset.size()>3){
                return false;
            }
            return charset.size()==3;
        }
		return false;
        
    }
}