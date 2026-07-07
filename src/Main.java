import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;

public class Main {
// sap 
        public static void main(String[] args){

                // 5 Students - RV College, 5 students CMRIT college
                // Student - Name, ROllNumber, Score, College
//                List<Student> list = new ArrayList<>();
//
//
//                List<Student> sortedList = list.stream().sorted((a,b)->{
//                        if(a.score>b.score) return 1;
//                        else if(a.score<b.score) return -1;
//                        else{
//                                if(a.college.equals("RV College")) return 1;
//                                else return -1;
//                        }
//                }).toList();


                LRUCache lruCache = new LRUCache(2);

                lruCache.put(1,10);
                lruCache.put(2,20);
                lruCache.put(3,30);

                lruCache.put(4,40);
                System.out.println(lruCache.get(4));
                System.out.println(lruCache.get(2));


        }

}


//class Student {
//        String name;
//        int rollNo;
//        int score;
//        String college;
//
//        public Student(String name , int rollNo, int score, String college){
//                this.name = name;
//                this.rollNo = rollNo;
//                this.score = score;
//                this.college = college;
//        }
//}
