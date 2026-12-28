 // Name: King Tei Jedidiah Otum | Student ID: 22468382 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment is due on Friday at midnight."));
        service.add(new PushNotification("tok_abc12345", "Lab moved to Room 2."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0201234567", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-04 08:00");
    }
}
