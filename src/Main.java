import java.util.Scanner;

// =======================
// ADT Student
// =======================
class Student {
    String id;
    String name;
    double score;

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getGrade() {
        if (score < 5)
            return "Fail";
        else if (score < 7.5)
            return "Quite";
        else if (score < 9)
            return "Good";
        else if (score <= 10)
            return "Excellent";
        else
            return "Invalid Score";
    }

    public void display() {
        System.out.println("ID: " + id
                + " | Name: " + name
                + " | Score: " + score
                + " | Grade: " + getGrade());
    }
}

// =======================
// ADT MyList (thay ArrayList)
// =======================
class MyList<T> {

    private Object[] data;
    private int size;

    public MyList() {
        data = new Object[10];
        size = 0;
    }

    public void add(T value) {
        if (size == data.length) {
            expand();
        }
        data[size++] = value;
    }

    private void expand() {
        Object[] newData = new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length);
        data = newData;
    }

    public T get(int index) {
        return (T) data[index];
    }

    public void set(int index, T value) {
        data[index] = value;
    }

    public void remove(int index) {
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    public int size() {
        return size;
    }
}

// =======================
// ADT MyQueue (thay LinkedList)
// =======================
class MyQueue {
    private String[] data;
    private int front, rear, size, capacity;

    public MyQueue() {
        capacity = 20;
        data = new String[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void add(String msg) {
        if (size == capacity) expand();
        rear = (rear + 1) % capacity;
        data[rear] = msg;
        size++;
    }

    private void expand() {
        String[] newData = new String[capacity * 2];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(front + i) % capacity];
        }
        data = newData;
        front = 0;
        rear = size - 1;
        capacity *= 2;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println(data[(front + i) % capacity]);
        }
    }
}

// =======================
// Student Manager
// =======================
class StudentManager {

    MyList<Student> students = new MyList<>();
    MyQueue activityLog = new MyQueue();

    public void addStudent(Student s) {
        students.add(s);
        activityLog.add("Added student: " + s.name);
    }

    public Student searchById(String id) {
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.id.equals(id)) {
                activityLog.add("Searched student: " + id);
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id.equals(id)) {
                students.remove(i);
                activityLog.add("Deleted student: " + id);
                return true;
            }
        }
        return false;
    }

    public boolean editStudent(String id, String newName, double newScore) {
        Student s = searchById(id);
        if (s != null) {
            s.name = newName;
            s.score = newScore;
            activityLog.add("Edited student: " + id);
            return true;
        }
        return false;
    }

    public void displayAll() {
        for (int i = 0; i < students.size(); i++) {
            students.get(i).display();
        }
    }

    public void displayLog() {
        System.out.println("=== Activity Log ===");
        activityLog.display();
    }

    // ============= Bubble Sort =============
    public void bubbleSortByScore() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (students.get(j).score > students.get(j + 1).score) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        activityLog.add("Sorted using Bubble Sort");
    }

    // ============= Quick Sort =============
    public void quickSortByScore() {
        quickSort(0, students.size() - 1);
        activityLog.add("Sorted using Quick Sort");
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        double pivot = students.get(high).score;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (students.get(j).score <= pivot) {
                i++;
                Student temp = students.get(i);
                students.set(i, students.get(j));
                students.set(j, temp);
            }
        }

        Student temp = students.get(i + 1);
        students.set(i + 1, students.get(high));
        students.set(high, temp);

        return i + 1;
    }
}

// =======================
// Main Program
// =======================
public class Main {

    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z ]+");
    }

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== STUDENT MANAGER ======");
            System.out.println("1. Add student");
            System.out.println("2. Display all");
            System.out.println("3. Search by ID");
            System.out.println("4. Sort students");
            System.out.println("5. View log");
            System.out.println("6. Delete");
            System.out.println("7. Edit");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = -1;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("\n⚠ Enter a number!");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            switch (choice) {
                case 1:
                    while (true) {
                        try {
                            System.out.print("Enter ID: ");
                            String id = sc.nextLine();

                            String name;
                            while (true) {
                                System.out.print("Enter name: ");
                                name = sc.nextLine();
                                if (isValidName(name)) break;
                                else System.out.println("❌ Only letters allowed!");
                            }

                            System.out.print("Enter score: ");
                            double score = sc.nextDouble();
                            sc.nextLine();

                            manager.addStudent(new Student(id, name, score));
                            break;

                        } catch (Exception e) {
                            System.out.println("Invalid score! Try again.");
                            sc.nextLine();
                        }
                    }
                    break;

                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    String searchId = sc.nextLine();
                    Student found = manager.searchById(searchId);
                    if (found != null) found.display();
                    else System.out.println("Not found.");
                    break;

                case 4:
                    System.out.println("1. Bubble Sort");
                    System.out.println("2. Quick Sort");
                    System.out.print("Choose: ");
                    int sortChoice = sc.nextInt();
                    sc.nextLine();

                    if (sortChoice == 1) manager.bubbleSortByScore();
                    else if (sortChoice == 2) manager.quickSortByScore();
                    else System.out.println("Invalid!");

                    break;

                case 5:
                    manager.displayLog();
                    break;

                case 6:
                    System.out.print("Enter ID to delete: ");
                    String deleteId = sc.nextLine();
                    if (manager.deleteStudent(deleteId))
                        System.out.println("Deleted.");
                    else
                        System.out.println("Not found.");
                    break;

                case 7:
                    System.out.print("Enter ID to edit: ");
                    String editId = sc.nextLine();
                    Student editStu = manager.searchById(editId);
                    if (editStu == null) {
                        System.out.println("Not found!");
                        break;
                    }

                    System.out.print("New name: ");
                    String newName = sc.nextLine();

                    System.out.print("New score: ");
                    double newScore = sc.nextDouble();
                    sc.nextLine();

                    manager.editStudent(editId, newName, newScore);
                    System.out.println("Updated.");
                    break;

                case 0:
                    System.out.println("Bye!");
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}







