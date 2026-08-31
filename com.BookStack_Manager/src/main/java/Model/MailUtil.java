//package Model;
//
//import java.util.Properties;
//import javax.mail.*;
//import javax.mail.internet.*;
//
//public class MailUtil {
//
//    public static void sendEmail(String to, String subject, String messageText) {
//
//        final String from = "codecampuslms@gmail.com";        // 🔁 replace
//        final String password = "aygm pggk qozf gmdc";       // 🔁 replace
//
//        Properties props = new Properties();
//        props.put("mail.smtp.host", "smtp.gmail.com");
//        props.put("mail.smtp.port", "587");
//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true");
//
//        Session session = Session.getInstance(props,
//                new Authenticator() {
//                    protected PasswordAuthentication getPasswordAuthentication() {
//                        return new PasswordAuthentication(from, password);
//                    }
//                });
//
//        try {
//            Message message = new MimeMessage(session);
//            message.setFrom(new InternetAddress(from));
//            message.setRecipients(
//                    Message.RecipientType.TO,
//                    InternetAddress.parse(to)
//            );
//            message.setSubject(subject);
//            message.setText(messageText);
//
//            Transport.send(message);
//
//            System.out.println("✅ Email Sent to: " + to);
//
//        } catch (MessagingException e) {
//            e.printStackTrace();
//        }
//    }
//}

//===================================================================================================

package Model;
import java.util.Properties;

import javax.mail.Session;
import javax.mail.Message;
import javax.mail.Transport;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.MessagingException;

import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
public class MailUtil {

    public static void sendEmail(String to, String subject, String messageText) {

        final String from = "codecampuslms@gmail.com";
        final String password = "aygm pggk qozf gmdc";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(messageText);

            Transport.send(message);

            System.out.println("✅ Email Sent to: " + to);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}