package SEM2.Week25;

import java.util.HashSet;

public class DuplicateEmailDetector {
    public static void main(String[] args) {
        String [] emails={
                "alice@email.com",
                "bob@email.com",
                "alice@email.com",
                "charlie@email.com"
        };
        HashSet<String>set=new HashSet<>();
        for(String s:emails){
            if(set.contains(s)){
                System.out.println("Duplicate Email:"+" "+s);
                break;
            }
            set.add(s);
        }
    }
}
