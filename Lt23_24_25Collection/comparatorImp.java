package Lt23_24_25Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class comparatorImp {

    public static void main(String[] args) {

        List<Students> student = new ArrayList<>();

        student.add(new Students(19,"Vipul",68));
        student.add(new Students(15,"Shreya",48));
        student.add(new Students(12,"Rajat",58));
        student.add(new Students(12,"Billu",78));
        student.add(new Students(7,"Nikhil",18));

        System.out.println(student);

//        Collections.sort(student, new Comparator<Students>() {
//            @Override
//            public int compare(Students o1, Students o2) {
//                return o1.weight - o2.weight;
//            }
//        });

//        Collections.sort(student, new WeightComparator());

        Collections.sort(student,((o1, o2) -> o1.weight-o2.weight));

        System.out.println(student);

    }
}
