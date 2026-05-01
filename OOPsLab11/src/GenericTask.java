 import java.util.*;

public class GenericTask {

    public static void main(String[] args) {

        List<Number> list = new ArrayList<>();
        list.add(10);
        list.add(5.5);
        list.add(20);
        list.add(2.3);

        for (int i=0;i<list.size();i++) {
            for (int j=0;j<list.size()- 1;j++) {

                double a = list.get(j).doubleValue();
                double b = list.get(j+1).doubleValue();

                if (a > b) {
                    Number temp = list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }


        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }


        double max = list.get(0).doubleValue();

        for (Number n : list) {
            if (n.doubleValue() > max) {
                max = n.doubleValue();
            }
        }


        System.out.println("The Sorted List is: "+list);
        System.out.println("The Sum is: "+sum);
        System.out.println("The Max is: "+max);
    }
}

