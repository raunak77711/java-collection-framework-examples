package SEM2.Week25;
import java.util.HashMap;
public class StudentGrade
{
    public static  void main(String args[])
    {
        HashMap<Integer,Integer> grades = new HashMap<Integer,Integer>();
        grades.put(101,85);
        grades.put(102,92);
        grades.put(103,78);

        //update the id
        grades.put(102,95);

        //remove
        grades.remove(101);

        if(grades.containsKey(103)){
            System.out.println("Score for 103: "+grades.get(103));
        }

        for(Integer i:grades.keySet() ){
            System.out.println("ID:"+i+" Score:"+grades.get(i));
        }
    }
}
// Code        	Meaning
//.put(key, value)	Add data
//.get(key)	Get value
//.keySet()	Get all keys
// .remove(key)	Delete item
//.containsKey(key)	Check if key exists
