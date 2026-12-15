import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrackerBoard board = new TrackerBoard();

        int choice;

        do {

            System.out.println("\n========== BUGDESK ==========");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Feature");
            System.out.println("3. Display Issues");
            System.out.println("4. Display Developers");
            System.out.println("5. Assign Developer");
            System.out.println("6. Display Assigned Issues");
            System.out.println("7. Search Issue");
            System.out.println("8. Sort Issues");
            System.out.println("9. Resolve Issue");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                    case 2:

                        System.out.print("Enter Title: ");

                        String title = sc.nextLine();

                        System.out.print("Enter Severity: ");

                        String severity = sc.nextLine();

                        String id = "BUG-" + board.count++;

                        Issue issue;

                        if (choice == 1)

                            issue = new BugReport(id, title, severity);

                        else

                            issue = new FeatureRequest(id, title, severity);

                        board.addIssue(issue);

                        break;

                    case 3:

                        board.display();

                        break;

                    case 4:

                        board.displayDevelopers();

                        break;

                    case 5:

                        System.out.print("Enter Issue ID: ");

                        String issueId = sc.nextLine();

                        System.out.print("Enter Employee ID: ");

                        String empId = sc.nextLine();

                        board.assign(issueId, empId);

                        break;

                    case 6:

                        System.out.print("Enter Employee ID: ");

                        String employeeId = sc.nextLine();

                        board.displayAssignedIssues(employeeId);

                        break;

                    case 7:

                        System.out.print("Enter Keyword: ");

                        board.search(sc.nextLine());

                        break;

                    case 8:

                        board.sort();

                        break;

                    case 9:

                        System.out.print("Enter Issue ID: ");

                        board.resolve(sc.nextLine());

                        break;

                    case 10:

                        System.out.println("Thank You for Using BugDesk!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                }

            }

            catch (DuplicateIssueException | IssueNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 10);

        sc.close();

    }

}