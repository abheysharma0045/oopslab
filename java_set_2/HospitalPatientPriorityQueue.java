import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    private int patientId;
    private String name;
    private int priority;
    private long arrivalOrder;

    public Patient(int id, String name, int priority, long arrivalOrder) {
        this.patientId = id;
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }

    public int getPriority() { return priority; }
    public long getArrivalOrder() { return arrivalOrder; }

    public void display() {
        System.out.println(name + " - Priority " + priority
                + " (Patient ID: " + patientId + ")");
    }
}

public class HospitalPatientPriorityQueue {
    public static void main(String[] args) {
        Comparator<Patient> patientComparator = new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                int priorityCompare = Integer.compare(p1.getPriority(), p2.getPriority());
                if (priorityCompare != 0) return priorityCompare;
                return Long.compare(p1.getArrivalOrder(), p2.getArrivalOrder());
            }
        };

        PriorityQueue<Patient> queue = new PriorityQueue<>(patientComparator);
        long arrival = 0;

        queue.add(new Patient(1, "Patient A", 1, arrival++));
        queue.add(new Patient(2, "Patient B", 2, arrival++));
        queue.add(new Patient(3, "Patient C", 1, arrival++));
        queue.add(new Patient(4, "Patient D", 3, arrival++));

        System.out.println("Patient Processing Order:");
        while (!queue.isEmpty()) {
            queue.poll().display();
        }
    }
}
