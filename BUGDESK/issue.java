interface Assignable {

    void assignTo(String name);

}

// Abstract Class

abstract class Issue implements Assignable {

    String id, title, severity, status, developer;

    Issue(String id, String title, String severity) {

        this.id = id;
        this.title = title;
        this.severity = severity;

        status = "Backlog";
        developer = "Not Assigned";

    }

    abstract int priority();

    public void assignTo(String name) {

        developer = name;
        status = "In-Progress";

    }

    void display() {

        System.out.println(id + " | " + title + " | "
                + severity + " | " + status + " | " + developer);

    }

}

// Bug Class

class BugReport extends Issue {

    BugReport(String id, String title, String severity) {

        super(id, title, severity);

    }

    int priority() {

        if (severity.equalsIgnoreCase("High"))
            return 100;

        else if (severity.equalsIgnoreCase("Medium"))
            return 50;

        else
            return 20;

    }

}

// Feature Class

class FeatureRequest extends Issue {

    FeatureRequest(String id, String title, String severity) {

        super(id, title, severity);

    }

    int priority() {

        return 30;

    }

}