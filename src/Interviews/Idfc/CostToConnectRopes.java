package Interviews.Idfc;

import java.util.*;

public class CostToConnectRopes {
    public static void main(String[] args) {
        int[] ropes = {4, 3, 2, 6};
//        2+3=5
//        {4, 5, 6}
//        4+5=9
//        {9, 6}
//        9+6=15
//        {15}
//        total cost = 5,9,15 = 29

        Arrays.sort(ropes);
        List<Integer> ropesArr = new ArrayList<>();

        for (int var: ropes)
            ropesArr.add(var);

        int cost = 0;

//        System.out.println("ropes intially   :: "+ropesArr);

        while (ropesArr.size()>1){
            int fir = ropesArr.remove(0);
            int sec = ropesArr.remove(0);


            int temp = fir+ sec;
//            System.out.println("Adding " + fir+" + "+ sec+ " gives " +  temp);
            cost+= temp;
            ropesArr.add(temp);
            Collections.sort(ropesArr);

//            System.out.println(ropesArr);
        }

        System.out.println(cost);


    }
}
