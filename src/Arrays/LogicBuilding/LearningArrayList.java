package Arrays.LogicBuilding;

import java.util.ArrayList;

public class LearningArrayList {
    static void main() {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(0,1);
        list.add(1,2);
        list.add(2,3);
        list.add(3,6);
        list.add(4,9);

        System.out.println(list);

        int[] arr = new int[5];

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        }

    }

