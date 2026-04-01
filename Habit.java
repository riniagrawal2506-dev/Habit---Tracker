class Habit {
    private String name;
    private boolean completed;

    // Constructor
    public Habit(String name) {
        this.name = name;
        this.completed = false;
    }

    // Getter
    public String getName() {
        return name;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setter
    public void toggleStatus() {
        completed = !completed;
    }

    // Display method
    public void display() {
        System.out.println(name + " - " + (completed ? "Done" : "Pending"));
    }
}