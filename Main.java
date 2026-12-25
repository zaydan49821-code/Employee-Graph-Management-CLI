package finalDs;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        EmployeeQueue list = new EmployeeQueue();
        
        // Build graph from Activity 4 [cite: 122-130]
        Graph g = new Graph(4);
        g.addEdge(0, 1, 5); 
        g.addEdge(0, 2, 9); 
        g.addEdge(1, 2, 1); 
        g.addEdge(1, 3, 4); 
        g.addEdge(2, 3, 2); 

        int pick = 0;

        while (pick != 4) {
            System.out.println("\n*** Employee System ***");
            System.out.println("1. Add worker");
            System.out.println("2. Delete worker");
            System.out.println("3. Distance road");
            System.out.println("4. Close");
            System.out.print("Select -> ");

            try {
                pick = Integer.parseInt(scan.nextLine());

                if (pick == 1) {
                    System.out.print("Name: ");
                    String n = scan.nextLine();
                    System.out.print("ID: ");
                    int id = Integer.parseInt(scan.nextLine());
                    System.out.print("Salary: ");
                    double s = Double.parseDouble(scan.nextLine());

                    if (s < 0) {
                        System.out.println("Error: Salary is positive only!");
                    } else {
                        list.enqueue(new Employee(n, id, s));
                    }
                } 
                else if (pick == 2) {
                    list.dequeue();
                } 
                else if (pick == 3) {
                    System.out.println("Find the shortest way...");
                    BellmanFord.Bellman(g, 0, 3);
                } 
                else if (pick == 4) {
                    System.out.println("System finish. Bye.");
                } 
                else {
                    System.out.println("Wrong number. Try 1 to 4.");
                }
            } catch (Exception e) {
                System.out.println("Bad input! Only numbers please.");
            }
        }
        scan.close();
    }
}