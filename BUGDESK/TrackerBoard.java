import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class TrackerBoard {

    int count = 1;
    ArrayList<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue) throws DuplicateIssueException {
        for (Issue existing : issues) {
            if (existing.id.equalsIgnoreCase(issue.id)) {
                throw new DuplicateIssueException("Issue with ID " + issue.id + " already exists.");
            }
        }
        issues.add(issue);
        System.out.println("Issue added successfully with ID: " + issue.id);
    }

    public void display() {
        if (issues.isEmpty()) {
            System.out.println("No issues found.");
            return;
        }
        System.out.println("\nID | Title | Severity | Status | Developer");
        for (Issue issue : issues) {
            issue.display();
        }
    }

    public void displayDevelopers() {
        System.out.println("\nEmp ID | Name | Email");
        for (Developer dev : Developer.developersList) {
            dev.display();
        }
    }

    public void assign(String issueId, String empId) throws IssueNotFoundException {
        Issue targetIssue = findIssueById(issueId);
        Developer targetDev = findDeveloperById(empId);

        if (targetDev == null) {
            System.out.println("Developer with ID " + empId + " not found.");
            return;
        }

        targetIssue.assignTo(targetDev.name);
        System.out.println("Assigned " + issueId + " to " + targetDev.name);
    }

    public void displayAssignedIssues(String empId) {
        Developer targetDev = findDeveloperById(empId);
        if (targetDev == null) {
            System.out.println("Developer with ID " + empId + " not found.");
            return;
        }

        boolean found = false;
        for (Issue issue : issues) {
            if (issue.developer.equalsIgnoreCase(targetDev.name)) {
                issue.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No issues assigned to " + targetDev.name);
        }
    }

    public void search(String keyword) {
        boolean found = false;
        for (Issue issue : issues) {
            if (issue.title.toLowerCase().contains(keyword.toLowerCase()) ||
                issue.id.toLowerCase().contains(keyword.toLowerCase())) {
                issue.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching issues found.");
        }
    }

    public void sort() {
        Collections.sort(issues, new Comparator<Issue>() {
            @Override
            public int compare(Issue i1, Issue i2) {
                return Integer.compare(i2.priority(), i1.priority()); // Highest priority first
            }
        });
        System.out.println("Issues sorted by priority:");
        display();
    }

    public void resolve(String issueId) throws IssueNotFoundException {
        Issue targetIssue = findIssueById(issueId);
        targetIssue.status = "Resolved";
        System.out.println("Issue " + issueId + " marked as Resolved.");
    }

    private Issue findIssueById(String issueId) throws IssueNotFoundException {
        for (Issue issue : issues) {
            if (issue.id.equalsIgnoreCase(issueId)) {
                return issue;
            }
        }
        throw new IssueNotFoundException("Issue ID " + issueId + " not found.");
    }

    private Developer findDeveloperById(String empId) {
        for (Developer dev : Developer.developersList) {
            if (dev.empId.equalsIgnoreCase(empId)) {
                return dev;
            }
        }
        return null;
    }
}