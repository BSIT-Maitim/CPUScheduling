package myPackage;
import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            // === Menu Display ===
            System.out.println("\n=== CPU SCHEDULING SIMULATION ===");
            System.out.println("1. First Come First Serve (FCFS)");
            System.out.println("2. Shortest Job First (Non-Preemptive)");
            System.out.println("3. Shortest Job First (Preemptive)");
            System.out.println("4. Priority Scheduling (Non-Preemptive)");
            System.out.println("5. Priority Scheduling (Preemptive)");
            System.out.println("6. Exit");
            System.out.print("Choose algorithm: ");
            int choice = sc.nextInt();

            // Exit condition
            if (choice == 6) {
                System.out.println("Program Ended.");
                break;
            }

            // === Input Section ===
            System.out.print("\nEnter number of processes: ");
            int n = sc.nextInt();
            Process[] p = new Process[n]; // Array of Process objects

            // Accepting input for each process
            for (int i = 0; i < n; i++) {
                System.out.println("\nProcess " + (i + 1));
                System.out.print("Arrival Time: ");
                int at = sc.nextInt();
                System.out.print("Burst Time: ");
                int bt = sc.nextInt();

                // Priority only needed for Priority Scheduling
                int prio = 0;
                if (choice == 4 || choice == 5) {
                    System.out.print("Priority: ");
                    prio = sc.nextInt();
                }

                // Create new Process object and store in array
                p[i] = new Process(i + 1, at, bt, prio);
            }

            // === Algorithm Selection ===
            switch (choice) {
                case 1 -> fcfs(p);
                case 2 -> sjfNonPreemptive(p);
                case 3 -> sjfPreemptive(p);
                case 4 -> priorityNonPreemptive(p);
                case 5 -> priorityPreemptive(p);
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    // ===================================================
    // 1. FIRST COME FIRST SERVE (FCFS)
    // Non-preemptive. Processes are executed in order of arrival.
    // ===================================================
    static void fcfs(Process[] p) {
        sortByArrival(p); // Sort by Arrival Time
        int time = 0;
        System.out.println("\nGantt Chart:");
        for (Process proc : p) {
            if (time < proc.getArrivalTime()) time = proc.getArrivalTime();
            proc.setWaitingTime(time - proc.getArrivalTime());
            time += proc.getBurstTime();
            proc.setTurnaroundTime(proc.getWaitingTime() + proc.getBurstTime());
            proc.setCompletionTime(time);
            System.out.print("| P" + proc.getPid() + " ");
        }
        System.out.println("|");
        printResults(p, "First Come First Serve (FCFS)");
    }

    // ===================================================
    // 2. SHORTEST JOB FIRST (NON-PREEMPTIVE)
    // Chooses the shortest available process at each step.
    // ===================================================
    static void sjfNonPreemptive(Process[] p) {
        sortByArrival(p);
        int n = p.length, completed = 0, time = 0;
        boolean[] done = new boolean[n];
        System.out.println("\nGantt Chart:");
        while (completed < n) {
            int idx = -1, minBT = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!done[i] && p[i].getArrivalTime() <= time && p[i].getBurstTime() < minBT) {
                    minBT = p[i].getBurstTime();
                    idx = i;
                }
            }
            if (idx == -1) { time++; continue; }
            System.out.print("| P" + p[idx].getPid() + " ");
            time += p[idx].getBurstTime();
            p[idx].setCompletionTime(time);
            p[idx].setTurnaroundTime(time - p[idx].getArrivalTime());
            p[idx].setWaitingTime(p[idx].getTurnaroundTime() - p[idx].getBurstTime());
            done[idx] = true;
            completed++;
        }
        System.out.println("|");
        printResults(p, "Shortest Job First (Non-Preemptive)");
    }

    // ===================================================
    // 3. SHORTEST JOB FIRST (PREEMPTIVE)
    // Also known as Shortest Remaining Time First (SRTF).
    // Process with the least remaining time executes next.
    // ===================================================
    static void sjfPreemptive(Process[] p) {
        int n = p.length, completed = 0, time = 0;
        System.out.println("\nGantt Chart:");
        while (completed != n) {
            int idx = -1, minRemain = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (p[i].getArrivalTime() <= time && p[i].getRemainingTime() > 0 && p[i].getRemainingTime() < minRemain) {
                    minRemain = p[i].getRemainingTime();
                    idx = i;
                }
            }
            if (idx == -1) { time++; continue; }

            // Execute the process for 1 unit of time
            System.out.print("|P" + p[idx].getPid());
            p[idx].setRemainingTime(p[idx].getRemainingTime() - 1);

            // If process is done, record completion
            if (p[idx].getRemainingTime() == 0) {
                completed++;
                p[idx].setCompletionTime(time + 1);
                p[idx].setTurnaroundTime(p[idx].getCompletionTime() - p[idx].getArrivalTime());
                p[idx].setWaitingTime(p[idx].getTurnaroundTime() - p[idx].getBurstTime());
            }
            time++;
        }
        System.out.println("|");
        printResults(p, "Shortest Job First (Preemptive)");
    }

    // ===================================================
    // 4. PRIORITY SCHEDULING (NON-PREEMPTIVE)
    // Process with the highest priority (lowest number)
    // is executed first and runs to completion.
    // ===================================================
    static void priorityNonPreemptive(Process[] p) {
        sortByArrival(p);
        int n = p.length, completed = 0, time = 0;
        boolean[] done = new boolean[n];
        System.out.println("\nGantt Chart:");
        while (completed < n) {
            int idx = -1, highest = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!done[i] && p[i].getArrivalTime() <= time && p[i].getPriority() < highest) {
                    highest = p[i].getPriority();
                    idx = i;
                }
            }
            if (idx == -1) { time++; continue; }
            System.out.print("| P" + p[idx].getPid() + " ");
            time += p[idx].getBurstTime();
            p[idx].setCompletionTime(time);
            p[idx].setTurnaroundTime(time - p[idx].getArrivalTime());
            p[idx].setWaitingTime(p[idx].getTurnaroundTime() - p[idx].getBurstTime());
            done[idx] = true;
            completed++;
        }
        System.out.println("|");
        printResults(p, "Priority Scheduling (Non-Preemptive)");
    }

    // ===================================================
    // 5. PRIORITY SCHEDULING (PREEMPTIVE)
    // Process with the highest priority can preempt others.
    // ===================================================
    static void priorityPreemptive(Process[] p) {
        int n = p.length, completed = 0, time = 0;
        System.out.println("\nGantt Chart:");
        while (completed != n) {
            int idx = -1, highest = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (p[i].getArrivalTime() <= time && p[i].getRemainingTime() > 0 && p[i].getPriority() < highest) {
                    highest = p[i].getPriority();
                    idx = i;
                }
            }
            if (idx == -1) { time++; continue; }

            System.out.print("|P" + p[idx].getPid());
            p[idx].setRemainingTime(p[idx].getRemainingTime() - 1);
            if (p[idx].getRemainingTime() == 0) {
                completed++;
                p[idx].setCompletionTime(time + 1);
                p[idx].setTurnaroundTime(p[idx].getCompletionTime() - p[idx].getArrivalTime());
                p[idx].setWaitingTime(p[idx].getTurnaroundTime() - p[idx].getBurstTime());
            }
            time++;
        }
        System.out.println("|");
        printResults(p, "Priority Scheduling (Preemptive)");
    }

    // ===================================================
    // Helper Functions
    // ===================================================

    // Sort processes based on Arrival Time
    static void sortByArrival(Process[] p) {
        for (int i = 0; i < p.length - 1; i++) {
            for (int j = i + 1; j < p.length; j++) {
                if (p[i].getArrivalTime() > p[j].getArrivalTime()) {
                    Process temp = p[i];
                    p[i] = p[j];
                    p[j] = temp;
                }
            }
        }
    }

    // Displays all process results and computes averages
    static void printResults(Process[] p, String algo) {
        System.out.println("\n=== " + algo + " RESULTS ===");
        System.out.println("PID\tAT\tBT\tPR\tWT\tTAT");
        double totalWT = 0, totalTAT = 0;

        for (Process proc : p) {
            System.out.println(proc.getPid() + "\t" + proc.getArrivalTime() + "\t" +
                    proc.getBurstTime() + "\t" + proc.getPriority() + "\t" +
                    proc.getWaitingTime() + "\t" + proc.getTurnaroundTime());
            totalWT += proc.getWaitingTime();
            totalTAT += proc.getTurnaroundTime();
        }

        System.out.printf("\nAverage Waiting Time: %.2f", totalWT / p.length);
        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / p.length);
        System.out.println("\nCPU Utilization: 100%\n");
    }
}