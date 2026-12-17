import java.util.Scanner;

// PARENT CLASS
abstract class Displayable {
    abstract void displayDetails();
}

// STUDENT CLASS
class Student extends Displayable {

    private int id;
    private String name;
    private String branch;
    private double cgpa;

    Student(int id, String name, String branch, double cgpa) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
        System.out.println("--------------------------");
    }
}

// COMPANY CLASS
class Company extends Displayable {

    private int id;
    private String name;
    private String role;
    private String packageDetails;
    private double minCgpa;
    private String[] eligibleBranches;
    private String interviewDate;

    Company(int id, String name, String role,
            String packageDetails, double minCgpa,
            String[] eligibleBranches, String interviewDate) {

        this.id = id;
        this.name = name;
        this.role = role;
        this.packageDetails = packageDetails;
        this.minCgpa = minCgpa;
        this.eligibleBranches = eligibleBranches;
        this.interviewDate = interviewDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMinCgpa() {
        return minCgpa;
    }

    public String getInterviewDate() {
        return interviewDate;
    }

    // CHECK CGPA AND BRANCH
    boolean isEligible(Student s) {

        if (s.getCgpa() < minCgpa) {
            return false;
        }

        for (String branch : eligibleBranches) {

            if (branch.equalsIgnoreCase("ALL") ||
                branch.equalsIgnoreCase(s.getBranch())) {
                return true;
            }
        }

        return false;
    }

    @Override
    void displayDetails() {

        System.out.println("Company ID: " + id);
        System.out.println("Company: " + name);
        System.out.println("Job Role: " + role);
        System.out.println("Package: " + packageDetails);
        System.out.println("Minimum CGPA: " + minCgpa);

        System.out.print("Eligible Branches: ");

        for (String b : eligibleBranches) {
            System.out.print(b + " ");
        }

        System.out.println();
        System.out.println("--------------------------");
    }
}

// APPLICATION CLASS
class Application extends Displayable {

    private Student student;
    private Company company;

    Application(Student student, Company company) {
        this.student = student;
        this.company = company;
    }

    public int getStudentId() {
        return student.getId();
    }

    public int getCompanyId() {
        return company.getId();
    }

    @Override
    void displayDetails() {

        System.out.println("Student: " + student.getName());
        System.out.println("Student ID: " + student.getId());
        System.out.println("Company: " + company.getName());
        System.out.println("Status: Applied");
        System.out.println("--------------------------");
    }
}

// MAIN CLASS
public class PlacementManagement {

    static Scanner sc = new Scanner(System.in);

    // COMPANY ARRAY
    static Company[] companies = {

        new Company(1, "Infosys", "System Engineer",
                "3.6 LPA", 6.0,
                new String[]{"CSE", "ISE", "ECE", "EEE", "ME", "CIVIL"},
                "25-11-2026"),

        new Company(2, "TCS", "Software Developer",
                "3.5 LPA", 6.0,
                new String[]{"ALL"}, "04-12-2026"),

        new Company(3, "Wipro", "Project Engineer",
                "4 LPA", 6.0,
                new String[]{"CSE", "ISE", "ECE", "EEE"},
                "06-12-2026"),

        new Company(4, "Accenture", "Associate Software Engineer",
                "4.5 LPA", 6.0,
                new String[]{"ALL"}, "08-12-2026"),

        new Company(5, "Cognizant", "Programmer Analyst",
                "4 LPA", 6.5,
                new String[]{"CSE", "ISE", "ECE", "EEE"},
                "10-12-2026"),

        new Company(6, "Amazon", "Software Developer",
                "12 LPA", 7.5,
                new String[]{"CSE", "ISE", "ECE"},
                "27-11-2026"),

        new Company(7, "Google", "Software Engineer",
                "15 LPA", 8.0,
                new String[]{"CSE", "ISE"},
                "29-11-2026"),

        new Company(8, "Microsoft", "Java Developer",
                "10 LPA", 7.0,
                new String[]{"CSE", "ISE", "ECE"},
                "02-12-2026"),

        new Company(9, "IBM", "Software Engineer",
                "6 LPA", 6.5,
                new String[]{"CSE", "ISE", "ECE", "EEE"},
                "12-12-2026"),

        new Company(10, "Capgemini", "Analyst",
                "4 LPA", 6.0,
                new String[]{"ALL"}, "14-12-2026"),

        new Company(11, "Bosch", "Embedded Engineer",
                "5 LPA", 6.5,
                new String[]{"ECE", "EEE", "ME"},
                "16-12-2026"),

        new Company(12, "Siemens", "Graduate Engineer",
                "6 LPA", 6.5,
                new String[]{"ECE", "EEE", "ME", "CIVIL"},
                "18-12-2026"),

        new Company(13, "L&T", "Graduate Engineer Trainee",
                "4.5 LPA", 6.0,
                new String[]{"ALL"}, "20-12-2026"),

        new Company(14, "Toyota", "Production Engineer",
                "5 LPA", 6.5,
                new String[]{"ME", "EEE", "ECE"},
                "22-12-2026"),

        new Company(15, "Deloitte", "Technology Analyst",
                "7 LPA", 7.0,
                new String[]{"CSE", "ISE", "ECE"},
                "24-12-2026")
    };

    // STUDENT AND APPLICATION ARRAYS
    static Student[] students = new Student[100];
    static Application[] applications = new Application[100];

    static int studentCount = 0;
    static int applicationCount = 0;

    // POLYMORPHISM
    static void showDetails(Displayable d) {
        d.displayDetails();
    }

    // REGISTER STUDENT
    static void registerStudent() {

        if (studentCount == students.length) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.println("\n====== STUDENT REGISTRATION ======");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < studentCount; i++) {

            if (students[i].getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Branch (CSE/ISE/ECE/EEE/ME/CIVIL): ");
        String branch = sc.nextLine().trim().toUpperCase();

        if (!branch.matches("CSE|ISE|ECE|EEE|ME|CIVIL")) {
            System.out.println("Invalid branch!");
            return;
        }

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        if (cgpa < 0 || cgpa > 10) {
            System.out.println("Invalid CGPA! Enter between 0 and 10.");
            return;
        }

        students[studentCount++] =
                new Student(id, name, branch, cgpa);

        System.out.println("\nStudent registered successfully!");
    }

    // DISPLAY COMPANIES
    static void displayCompanies() {

        System.out.println("\n====== COMPANY DETAILS ======");

        for (Company c : companies) {
            showDetails(c);
        }
    }

    // DISPLAY STUDENTS
    static void displayStudents() {

        System.out.println("\n====== STUDENT DETAILS ======");

        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            showDetails(students[i]);
        }
    }

    // FIND STUDENT
    static Student findStudent(int id) {

        for (Student s : students) {

            if (s != null && s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // DISPLAY ELIGIBLE COMPANIES
    static void displayEligibleCompanies() {

        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nEligible companies for " + s.getName());

        int count = 0;

        for (Company c : companies) {

            if (c.isEligible(s)) {

                count++;

                System.out.println("\n" + count + ". " + c.getName());
                showDetails(c);
            }
        }

        if (count == 0) {
            System.out.println("No eligible companies found.");
        } else {
            System.out.println("Total Eligible Companies: " + count);
        }
    }

    // APPLY FOR PLACEMENT
    static void applyForPlacement() {

        if (applicationCount == applications.length) {
            System.out.println("Application limit reached!");
            return;
        }

        System.out.print("\nEnter Student ID: ");
        int studentId = sc.nextInt();

        Student s = findStudent(studentId);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        // STORE ELIGIBLE COMPANIES IN AN ARRAY
        Company[] eligibleCompanies = new Company[companies.length];

        int count = 0;

        System.out.println("\nEligible Companies:");

        for (Company c : companies) {

            if (c.isEligible(s)) {

                eligibleCompanies[count] = c;

                System.out.println((count + 1) + ". "
                        + c.getName()
                        + " (Minimum CGPA: " + c.getMinCgpa() + ")");

                count++;
            }
        }

        if (count == 0) {
            System.out.println("No eligible companies!");
            return;
        }

        System.out.print("\nEnter Company Number to apply: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > count) {
            System.out.println("Invalid company number!");
            return;
        }

        // GET COMPANY USING DISPLAYED SERIAL NUMBER
        Company selectedCompany = eligibleCompanies[choice - 1];

        // CHECK DUPLICATE APPLICATION
        for (int i = 0; i < applicationCount; i++) {

            if (applications[i].getStudentId() == studentId &&
                applications[i].getCompanyId() == selectedCompany.getId()) {

                System.out.println("Already applied to this company!");
                return;
            }
        }

        applications[applicationCount++] =
                new Application(s, selectedCompany);

        System.out.println("\nApplication submitted successfully!");
        System.out.println("Student: " + s.getName());
        System.out.println("Company: " + selectedCompany.getName());
        System.out.println("Status: Applied");
    }

    // DISPLAY APPLICATIONS
    static void displayApplications() {

        System.out.println("\n====== APPLIED STUDENTS ======");

        if (applicationCount == 0) {
            System.out.println("No applications found.");
            return;
        }

        for (int i = 0; i < applicationCount; i++) {
            showDetails(applications[i]);
        }
    }

    // TRAINING DETAILS
    static void trainingDetails() {

        System.out.println("\n====== TRAINING DETAILS ======");
        System.out.println("1. Java Programming");
        System.out.println("2. Python Programming");
        System.out.println("3. Communication Skills");
        System.out.println("4. Aptitude Training");
        System.out.println("5. Interview Preparation");
    }


    // INTERVIEW SCHEDULE
    static void interviewSchedule() {

        System.out.println("\n====== INTERVIEW SCHEDULE ======");

        if (applicationCount == 0) {
            System.out.println("No interview schedule available.");
            return;
        }

        System.out.printf("%-18s %-18s%n",
                "Company", "Interview Date");

        System.out.println("------------------------------------");

        boolean[] displayed = new boolean[companies.length];

        for (int i = 0; i < applicationCount; i++) {

            int companyId = applications[i].getCompanyId();

            for (int j = 0; j < companies.length; j++) {

                if (companies[j].getId() == companyId &&
                    !displayed[j]) {

                    System.out.printf("%-18s %-18s%n",
                            companies[j].getName(),
                            companies[j].getInterviewDate());

                    displayed[j] = true;
                    break;
                }
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        int choice;

        System.out.println("==============================================");
        System.out.println(" COLLEGE PLACEMENT & TRAINING MANAGEMENT");
        System.out.println("==============================================");

        do {

            System.out.println("\n--------------- MAIN MENU ----------------");
            System.out.println("1. Register Student");
            System.out.println("2. Display Companies");
            System.out.println("3. Display Students");
            System.out.println("4. Check Eligible Companies");
            System.out.println("5. Apply for Placement");
            System.out.println("6. View Applied Students");
            System.out.println("7. Training Details");
            System.out.println("8. Interview Schedule");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    displayCompanies();
                    break;

                case 3:
                    displayStudents();
                    break;

                case 4:
                    displayEligibleCompanies();
                    break;

                case 5:
                    applyForPlacement();
                    break;

                case 6:
                    displayApplications();
                    break;

                case 7:
                    trainingDetails();
                    break;

                case 8:
                    interviewSchedule();
                    break;

                case 9:
                    System.out.println(
                        "\nThank you for using Placement Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Enter 1 to 9.");
            }

        } while (choice != 9);

        sc.close();
    }
}