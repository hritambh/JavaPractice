package Interviews.Paytm;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
//[0,6]
//intervals = [[1,3],[2,6],[8,10],[15,18]] ,  O/P :  [[1,6],[8,10],[15,18]]
public class quet1 {
    public static int[][] merge(int[][] intervals){
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        boolean isMerged = true;
        while (isMerged){
            isMerged=false;
            for (int i = 0; i < list.size(); i++) {
                for (int j = i+1; j <list.size() ; j++) {
                    int[] a = list.get(i);
                    int[] b = list.get(j);

                    if ((Math.max(a[0],b[0]) <= Math.min(a[1],b[1]))){
                        int start = Math.min(a[0],b[0]);
                        int end = Math.max(a[1],b[1]);
//                    System.out.println(start+"  "+end);
                        list.set(i,new int[]{start,end});
                        list.remove(j);

                        isMerged = true;
                        break;
                    }
                }
                if (isMerged)
                    break;
            }
        }
        return list.toArray(new int[list.size()][]);
    }
    public static void main(String[] args) {
        int [][] intervals = {{1,3},{2,6},{5,10}};
//        int [][] intervals = {{1,3}};
        int [][] result = merge(intervals);

        for (int[] interval: result) {
            System.out.print(Arrays.toString(interval));
        }
    }
}
