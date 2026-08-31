import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ForgotPassword_Backend")
public class ForgotPassword_Backend extends HttpServlet {

    // ✅ PUT YOUR REAL GMAIL AND APP PASSWORD HERE
    private static final String SENDER_EMAIL    = "codecampuslms@gmail.com";  
    private static final String SENDER_PASSWORD = "aygm pggk qozf gmdc";   

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        String name  = request.getParameter("Name");
        String email = request.getParameter("Email");

        System.out.println("ForgotPassword: name=" + name + " | email=" + email);

        // ─── Basic null / empty check ──────────────────────────────────────
        if (name == null || email == null || name.trim().isEmpty() || email.trim().isEmpty()) {
            out.print("{\"status\":\"error\",\"message\":\"Missing name or email\"}");
            return;
        }

        name  = name.trim();
        email = email.trim();

        try {
            Model.Service ser = new Model.Service();

            // ─── Match FULL_NAME + EMAIL in DB ────────────────────────────
            Model.codecampus_Data user = ser.findByNameAndEmail(name, email);

            if (user == null) {
                System.out.println("ForgotPassword: no match found for name=" + name + " email=" + email);
                out.print("{\"status\":\"not_found\",\"message\":\"Name and email do not match\"}");
                return;
            }

            // ─── Generate new random password ─────────────────────────────
            String newPassword = generatePassword(10);
            System.out.println("ForgotPassword: generated new password for " + email);

            // ─── Update DB ────────────────────────────────────────────────
            boolean updated = ser.updatePassword(email, newPassword);

            if (!updated) {
                System.out.println("ForgotPassword: DB update failed for " + email);
                out.print("{\"status\":\"error\",\"message\":\"Failed to update password in DB\"}");
                return;
            }

            // ─── Send email ───────────────────────────────────────────────
            sendPasswordEmail(email, user.getFullName(), newPassword);
            System.out.println("ForgotPassword: email sent successfully to " + email);

            out.print("{\"status\":\"success\",\"message\":\"New password sent to " + email + "\"}");

        } catch (MessagingException me) {
            System.out.println("ForgotPassword EMAIL ERROR: " + me.getMessage());
            me.printStackTrace();
            out.print("{\"status\":\"email_error\",\"message\":\"Password updated but email failed to send. Check server logs.\"}");

        } catch (Exception e) {
            System.out.println("ForgotPassword GENERAL ERROR: " + e.getMessage());
            e.printStackTrace();
            out.print("{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}");
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    // ─── Generate random password (letters + digits + symbols) ────────────
    private String generatePassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$!";
        StringBuilder sb = new StringBuilder();
        java.util.Random rnd = new java.util.Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }

    // ─── Send email via Gmail SMTP ─────────────────────────────────────────
    private void sendPasswordEmail(String toEmail, String userName, String newPassword)
            throws MessagingException, UnsupportedEncodingException {

        Properties props = new Properties();
        props.put("mail.smtp.auth",            "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host",            "smtp.gmail.com");
        props.put("mail.smtp.port",            "587");
        props.put("mail.smtp.ssl.trust",       "smtp.gmail.com");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
            }
        });

        MimeMessage msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress(SENDER_EMAIL, "CodeCampus Support"));
        msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        msg.setSubject("Your New Password — CodeCampus");

        String body =
            "Hello " + userName + ",\n\n" +
            "We received a request to reset your CodeCampus account password.\n\n" +
            "Your new temporary password is:\n\n" +
            "    " + newPassword + "\n\n" +
            "Please log in and change this password immediately from your profile settings.\n\n" +
            "If you did not request this, please contact support immediately.\n\n" +
            "Best regards,\n" +
            "The CodeCampus Team";

        msg.setText(body);
        Transport.send(msg);
    }
}