import java.util.ArrayList;

public class CampusLifePlanner {

    public static void main(String[] args) {

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("OOP Homework", 3, 4));
        items.add(new ExamPreparation("Discrete Math Midterm", 5, 10));
        items.add(new ClubEvent("Debate Club Meeting", 2, 2));
        items.add(new Assignment("English Essay", 7, 5));

        System.out.println("---- ALL PLAN ITEMS ----");

        for (PlanItem item : items) {
            System.out.println(item.getSummary());
        }


        items.get(0).markCompleted();

        System.out.println("\n---- AFTER COMPLETION ----");

        for (PlanItem item : items) {
            System.out.println(item.getSummary());
        }


        int totalHours = 0;
        PlanItem mostUrgent = items.get(0);

        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }

            if (item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("\nTotal Remaining Study Hours: " + totalHours);
        System.out.println("Most Urgent Activity: " + mostUrgent.getSummary());
    }
}