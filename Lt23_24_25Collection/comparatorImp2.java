package Lt23_24_25Collection;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class comparatorImp2  {

    public static void main(String[] args) {
        Integer [] arr = {3,2,5,8,6,9};
        Arrays.sort(arr,new arrComparator());
        for(int a: arr){
            System.out.print(a+", ");
        }
    }




}
