package myPackage;

public class Process {
    // Private fields for encapsulation
    private int pid;               // Process ID
    private int arrivalTime;       // Time process arrives
    private int burstTime;         // Required CPU time
    private int priority;          // Process priority (lower = higher priority)
    private int waitingTime;       // Time waiting in the ready queue
    private int turnaroundTime;    // Total time from arrival to completion
    private int remainingTime;     // Remaining CPU burst (for preemptive)
    private int completionTime;    // When the process finishes

    // Constructor to initialize the process data
    public Process(int pid, int arrivalTime, int burstTime, int priority) {
        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime; // Initially same as burst time
    }

    // ====== Getters (Accessors) ======
    public int getPid() { return pid; }
    public int getArrivalTime() { return arrivalTime; }
    public int getBurstTime() { return burstTime; }
    public int getPriority() { return priority; }
    public int getWaitingTime() { return waitingTime; }
    public int getTurnaroundTime() { return turnaroundTime; }
    public int getRemainingTime() { return remainingTime; }
    public int getCompletionTime() { return completionTime; }

    // ====== Setters (Mutators) ======
    public void setWaitingTime(int waitingTime) { this.waitingTime = waitingTime; }
    public void setTurnaroundTime(int turnaroundTime) { this.turnaroundTime = turnaroundTime; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }
    public void setCompletionTime(int completionTime) { this.completionTime = completionTime; }
}

