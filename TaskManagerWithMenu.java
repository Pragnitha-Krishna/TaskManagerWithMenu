import java.util.Scanner;

abstract class AbstractTaskList {
    abstract void addTask(String name, int priority);
    abstract void showTasks();
    abstract boolean deleteTask(String name);
}

class TaskNode {
    String taskName;
    int priority;
    TaskNode next;
    TaskNode prev;
    
    TaskNode(String name, int priority) {
        this.taskName = name;
        this.priority = priority;
        this.next = null;
        this.prev = null;
    }
}

class DoublyTaskList extends AbstractTaskList {
    private TaskNode head;
    
    @Override
    void addTask(String name, int priority) {
        TaskNode newNode = new TaskNode(name, priority);
        if (head == null) {
            head = newNode;
        } else {
            TaskNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
        System.out.println("Task '" + name + "' added successfully!");
    }
    
    @Override
    void showTasks() {
        if (head == null) {
            System.out.println("No tasks available.");
            return;
        }
        
        System.out.println("\n=== TASK LIST ===");
        TaskNode temp = head;
        int count = 1;
        while (temp != null) {
            System.out.println(count + ". [Task: " + temp.taskName + ", Priority: " + temp.priority + "]");
            temp = temp.next;
            count++;
        }
        System.out.println("================\n");
    }
    
    @Override
    boolean deleteTask(String name) {
        if (head == null) {
            return false;
        }
        
        TaskNode temp = head;
        
        // If head node is the one to delete
        if (head.taskName.equalsIgnoreCase(name)) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            }
            return true;
        }
        
        // Search for the node to delete
        while (temp != null && !temp.taskName.equalsIgnoreCase(name)) {
            temp = temp.next;
        }
        
        if (temp == null) {
            return false;
        }
        
        // Node found, adjust links
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        
        return true;
    }
}

public class TaskManagerWithMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AbstractTaskList taskList = new DoublyTaskList();
        int choice;
        
        System.out.println("=== TASK MANAGEMENT SYSTEM ===\n");
        
        do {
            System.out.println("1. ADD TASK");
            System.out.println("2. VIEW TASKS");
            System.out.println("3. DELETE TASK");
            System.out.println("4. EXIT");
            System.out.print("Enter your choice: ");
            
            try {
                choice = sc.nextInt();
                sc.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter task name: ");
                        String taskName = sc.nextLine();
                        System.out.print("Enter priority (1-5): ");
                        int priority = sc.nextInt();
                        sc.nextLine(); // Consume newline
                        
                        if (priority < 1 || priority > 5) {
                            System.out.println("Priority must be between 1 and 5!");
                        } else {
                            taskList.addTask(taskName, priority);
                        }
                        break;
                        
                    case 2:
                        taskList.showTasks();
                        break;
                        
                    case 3:
                        System.out.print("Enter task name to delete: ");
                        String deleteName = sc.nextLine();
                        boolean deleted = taskList.deleteTask(deleteName);
                        if (deleted) {
                            System.out.println("Task '" + deleteName + "' deleted successfully!");
                        } else {
                            System.out.println("Task '" + deleteName + "' not found!");
                        }
                        break;
                        
                    case 4:
                        System.out.println("Thank you for using Task Manager!");
                        System.out.println("Exiting the application...");
                        break;
                        
                    default:
                        System.out.println("Invalid choice! Please enter 1-4.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // Clear the invalid input
                choice = 0; // Reset choice to continue loop
            }
            
            System.out.println(); // Add spacing between operations
            
        } while (choice != 4);
        
        sc.close();
    }
}
