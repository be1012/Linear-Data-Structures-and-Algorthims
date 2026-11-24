package Assingment2;

import java.util.LinkedList;

public class Greedy {

    //Schema
    /*
    greedy(d) Select from a set of decisons
    A = 0 instilasing the solution set
    While D = 0 While decions are left
        pick x, E D according to some criterion Choose which decison to consider next
        D= D - {x}  Commit the decions if possible discard it forever otherwise
        if x is compatiable with A
        A = A u {x}
        retunr A
    *  */
    public static LinkedList<Activity> activitySelection(LinkedList<Activity> activities) {
        // TASK 1.B.a
        LinkedList<Activity> chosenActivity = new LinkedList<>();

        if (activities.isEmpty()) {
            return chosenActivity;
        }

        Activity lastAdd = activities.get(0);
        chosenActivity.add(lastAdd);

        for (int i = 1; i < activities.size(); i++) {
            Activity currentAct = activities.get(i);

            if (!lastAdd.overlap(currentAct)){
                chosenActivity.add(currentAct);
                lastAdd = currentAct;
            }
        }
        return chosenActivity;

    }

    public static LinkedList<Integer> makeChange(int amount, int[] denominations) {
        // TASK 1.B.b
        LinkedList<Integer> change = new LinkedList<>();

        for (int denomination : denominations) {
            while (amount >= denomination) {
                change.add(denomination);
                amount = amount - denomination;
            }
        }
        return change;

    }

    public static void main(String[] args) {
        LinkedList<Activity> activities = new LinkedList<Activity>();
        activities.add(new Activity(1,1, 4));
        activities.add(new Activity(2, 3, 5));
        activities.add(new Activity(3, 0, 6));
        activities.add(new Activity(4, 5, 7));
        activities.add(new Activity(5, 3, 8));
        activities.add(new Activity(6, 5, 9));
        activities.add(new Activity(7, 6, 10));
        activities.add(new Activity(8, 8, 11));
        activities.add(new Activity(9, 8, 12));
        activities.add(new Activity(10, 2, 13));
        activities.add(new Activity(11, 12, 14));
        activitySelection(activities).forEach(a -> a.print());

        System.out.println();
        makeChange(1234, new int[] { 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 }).forEach(i -> System.out.println(i));
    }
}
