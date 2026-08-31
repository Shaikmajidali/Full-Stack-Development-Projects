package Model;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class MailUtil {

    public static  void sendLoginDetails(String to, String name, String password) {

        final String from = "yourgmail@gmail.com";
        final String password = "your-16-character-app-password"; 

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
            new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(from, appPassword);
                }
            });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(to)
            );

            message.setSubject("🎓 CodeCampus LMS Login Details");

            // ✅ EMAIL BODY
            String msg =
                    "Hello " + name + ",\n\n" +
                    "Welcome to CodeCampus LMS 🎉\n\n" +
                    "Your Login Details:\n" +
                    "Username (Email): " + to + "\n" +
                    "Password: " + password + "\n\n" +
                    "Please keep it safe.\n\n" +
                    "Regards,\nCodeCampus Team";

            message.setText(msg);

            Transport.send(message);

            System.out.println("✅ Login details sent to: " + to);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }//close of method 
}//close of class
