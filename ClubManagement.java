import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Club {

    public static final int ADD_MEMBER=1;
    public static final int SHOW_MEMBERS=2;
    public static final int DELETE_MEMBER=3;
    public static final int EXIT=4;


    private Long studentId;
    private String studentName;
    private String clubName;
    private String role;

    Club(Long studentId, String studentName, String clubName, String role){
        this.studentId = studentId;
        this.studentName = studentName;
        this.clubName = clubName;
        this.role = role;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Getter methods
    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getClubName() {
        return clubName;
    }

    public String getRole()
    {
        return role;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Student Club Details ---\n");
        sb.append("Student ID   : " + getStudentId()+"\n");
        sb.append("Student Name : " + getStudentName()+"\n");
        sb.append("Club Name    : " + getClubName()+"\n");
        sb.append("Role         : " + getRole()+"\n");
        return sb.toString();
    }
}
public class StudentClubManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Club> clubMembesrs = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== STUDENT CLUB MANAGEMENT =====");
            System.out.println(Club.ADD_MEMBER+". Add Student to Club");
            System.out.println(Club.SHOW_MEMBERS+". View Student Club Details");
            System.out.println(Club.DELETE_MEMBER+". Delete the student record");
            System.out.println(Club.EXIT+". Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case Club.ADD_MEMBER:
                    System.out.print("Enter Student ID: ");
                    Long studentId = sc.nextLong();
                    System.out.print("Enter Student Name: ");
                    sc.nextLine();
                    String studentName = sc.nextLine();
                    System.out.print("Enter Club Name: ");
                    String club = sc.nextLine();
                    System.out.print("Enter Role (Member/President/Secretary): ");
                    String role = sc.nextLine();
                    Club clubMember = new Club(studentId,studentName,club,role);
                    clubMembesrs.add(clubMember);
                    System.out.println("Student added to club successfully!");
                    break;
                case Club.SHOW_MEMBERS:
                    for (Club c : clubMembesrs){
                        System.out.println(c);
                    }
                    break;

                case Club.EXIT:
                    System.out.println("Exiting program... Thank you!");
                    break;

                case Club.DELETE_MEMBER:
                    System.out.print("Enter Student ID: ");
                    Long delId = sc.nextLong();
                    boolean found =false;
                    for(Club c : clubMembesrs){
                        if (delId.equals(c.getStudentId())){
                            found = true;
                            System.out.println("Deleting student record with ID :"+delId);
                            clubMembesrs.remove(c);
                            break;
                        }
                    }
                    if (!found){
                        System.out.println("Couldn't able to find the ID :"+"'"+delId+"'");
                    }
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != Club.EXIT);

        sc.close();
    }
}
