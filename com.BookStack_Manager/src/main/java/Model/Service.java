package Model;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Properties;
import Model.MailUtil;
import oracle.sql.DatumWithConnection; 

public class Service 
{
//=========================================DBConnection===============================================================================	
	private static final Service DBConnection = null;

	public static Connection DBConnection() {

	    Connection con = null;

	    try {

	        FileInputStream fis = new FileInputStream("C:\\Users\\Shafiya Anjum\\OneDrive\\Desktop\\Full Stack Development\\com.BookStack_Manager\\src\\main\\webapp\\OracleLoction.properties");

	        Properties p = new Properties();
	        p.load(fis);

	        Class.forName(p.getProperty("key1"));

	        con = DriverManager.getConnection(
	                p.getProperty("key2"),
	                p.getProperty("key3"),
	                p.getProperty("key4"));

	        System.out.println("Database Connected ✅");

	    } catch (Exception e) {
	        System.out.println("❌ Database connection error");
	        e.printStackTrace();
	    }

	    return con;
	}//close of method  DBConnection
//================================================= Sing_up==========================================================================
	
	public int Sing_up(Data_SingUp user) {

	    System.out.println("\n[Sing_up] ========== START ==========");

	    if (user == null) {
	        System.out.println("[Sing_up] FAIL: user is NULL");
	        return -2;
	    }

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {

	        // ── Read data safely ──
	    	String fullName   = user.getFullName() == null ? "" : user.getFullName().trim();
	    	String email      = user.getEmail() == null ? "" : user.getEmail().trim();
	    	String phone      = user.getPhoneNumber() == null ? "" : user.getPhoneNumber().trim();
	    	String password   = user.getPassword() == null ? "" : user.getPassword().trim();
	    	String membership = user.getMembership() == null ? "" : user.getMembership().trim();
	    	String roll       = user.getRollNumber() == null ? "" : user.getRollNumber().trim();
	    	String address    = user.getAddress() == null ? "" : user.getAddress().trim();
	    	String gender     = user.getGender() == null ? "" : user.getGender().trim();
	        // ── Required check ──
	        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty()
	                || password.isEmpty() || membership.isEmpty()) {

	            System.out.println("[Sing_up] Required fields missing");
	            return -2;
	        }

	        // ── DB Connection ──
	        System.out.println("[Sing_up] Connecting DB...");
	        try {
	            con = DBConnection.DBConnection();
	        } catch (Exception e) {
	            System.out.println("[Sing_up] DB connection failed");
	            e.printStackTrace();
	            return -2;
	        }

	        // ── Duplicate email check ──
	        ps = con.prepareStatement(
	                "SELECT COUNT(*) FROM BOOKSTACK_LIBRARY WHERE EMAIL=?"
	        );
	        ps.setString(1, email);
	        rs = ps.executeQuery();

	        if (rs.next() && rs.getInt(1) > 0) {
	            System.out.println("[Sing_up] Email already exists");
	            return -1;
	        }

	        rs.close();
	        ps.close();

	        // ── INSERT (PLAIN PASSWORD - NO HASH) ──
	        String sql = "INSERT INTO BOOKSTACK_LIBRARY "
	                + "(FULL_NAME, EMAIL, PHONE_NUMBER, PASSWORD, MEMBERSHIP, ROLL_NUMBER, ADDRESS, GENDER) "
	                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

	        ps = con.prepareStatement(sql);

	        ps.setString(1, fullName);
	        ps.setString(2, email);
	        ps.setString(3, phone);

	        // ❌ NO HASHING HERE (plain password stored)
	        ps.setString(4, password);

	        ps.setString(5, membership);
	        ps.setString(6, roll.isEmpty() ? null : roll);
	        ps.setString(7, address.isEmpty() ? null : address);
	        ps.setString(8, gender.isEmpty() ? null : gender);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("[Sing_up] SUCCESS");
	            return 1;
	        } else {
	            return 0;
	        }

	    } catch (Exception e) {
	        System.out.println("[Sing_up] ERROR: " + e.getMessage());
	        e.printStackTrace();
	        return -2;

	    } finally {
	        try { if (rs != null) rs.close(); } catch (Exception e) {}
	        try { if (ps != null) ps.close(); } catch (Exception e) {}
	        try { if (con != null) con.close(); } catch (Exception e) {}

	        System.out.println("[Sing_up] ========== END ==========\n");
	    }
	}//close of method Sing_up
//=================================================Sign_In========================================================================

	
	public Model.Data_SingUp Sign_In(String emailOrUsername, String password) {

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    Model.Data_SingUp user = null;

	    try {

	        if (emailOrUsername == null || password == null
	                || emailOrUsername.trim().isEmpty()
	                || password.trim().isEmpty()) {
	            return null;
	        }

	        con = DBConnection.DBConnection();

	        if (con == null) {
	            System.out.println("❌ DB CONNECTION FAILED");
	            return null;
	        }

	        String sql = "SELECT * FROM BOOKSTACK_LIBRARY "
	                   + "WHERE EMAIL = ? OR FULL_NAME = ?";

	        ps = con.prepareStatement(sql);
	        ps.setString(1, emailOrUsername.trim());
	        ps.setString(2, emailOrUsername.trim());

	        rs = ps.executeQuery();

	        if (rs.next()) {

	            String dbPassword = rs.getString("PASSWORD");

	            // ❌ NO HASHING — plain comparison
	            if (dbPassword != null && dbPassword.equals(password)) {

	                user = new Model.Data_SingUp();

	                user.setFullName(rs.getString("FULL_NAME"));
	                user.setEmail(rs.getString("EMAIL"));
	                user.setPhoneNumber(rs.getString("PHONE_NUMBER"));
	                user.setPassword(dbPassword);
	                user.setMembership(rs.getString("MEMBERSHIP"));
	                user.setRollNumber(rs.getString("ROLL_NUMBER"));
	                user.setAddress(rs.getString("ADDRESS"));
	                user.setGender(rs.getString("GENDER"));

	            } else {
	                System.out.println("❌ Wrong Password");
	                return null;
	            }

	        } else {
	            System.out.println("❌ User Not Found");
	            return null;
	        }

	    } catch (Exception e) {
	        System.out.println("❌ LOGIN ERROR");
	        e.printStackTrace();

	    } finally {
	        try { if (rs != null) rs.close(); } catch (Exception e) {}
	        try { if (ps != null) ps.close(); } catch (Exception e) {}
	        try { if (con != null) con.close(); } catch (Exception e) {}
	    }

	    return user;
	}//close of method Sign_In
//======================================================updateBookByEmail========================================================================    
	
	public boolean updateBookByEmail(String email, String bookName, String returnDate) 
	{
	    boolean status = false;

	    try 
	    {
	        Connection con = DBConnection();

	        if (con == null) {
	            System.out.println("❌ DB Connection Failed");
	            return false;
	        }

	        System.out.println("📩 EMAIL: " + email);
	        System.out.println("📘 BOOK: " + bookName);
	        System.out.println("📅 DATE: " + returnDate);

	        String sql = "UPDATE BOOKSTACK_LIBRARY SET BOOK_NAME=?, RETURN_DATE=?, EMAIL_SENT=0 WHERE EMAIL=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, bookName);

	        if (returnDate != null && !returnDate.isEmpty()) {
	            ps.setDate(2, java.sql.Date.valueOf(returnDate));
	        } else {
	            ps.setNull(2, java.sql.Types.DATE);
	        }

	        ps.setString(3, email);

	        int rows = ps.executeUpdate();

	        System.out.println("🔁 ROWS UPDATED: " + rows);

	        if (rows > 0) {
	            status = true;
	            System.out.println("✅ UPDATE SUCCESS");
	        } else {
	            System.out.println("❌ NO MATCH FOUND FOR EMAIL");
	        }

	        con.close();
	    } 
	    catch (Exception e) 
	    {
	        e.printStackTrace();
	    }

	    return status;
	}//close of method updateBookByEmail 
//======================================================sendReminderEmails=========================================================
//  public int sendReminderEmails() {
//        int count = 0;
//
//        try {
//            Connection con = DBConnection(); // your existing method
//
//            String query = "SELECT * FROM BOOKSTACK_LIBRARY WHERE RETURN_DATE IS NOT NULL AND EMAIL_SENT = FALSE";
//            PreparedStatement ps = con.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//
//                String name = rs.getString("FULL_NAME");
//                String email = rs.getString("EMAIL");
//                String book = rs.getString("BOOK_NAME");
//                java.sql.Date returnDate = rs.getDate("RETURN_DATE");
//
//                LocalDate today = LocalDate.now();
//                LocalDate dueDate = returnDate.toLocalDate();
//
//                if (today.equals(dueDate)) {
//
//                    String subject = "📚 Book Return Reminder";
//                    String message = "Hello " + name + ",\n\n"
//                            + "Your book \"" + book + "\" is due TODAY (" + dueDate + ").";
//
//                    MailUtil ma=new MailUtil();
//                    ma.sendEmail(email, subject, message);
//
//                    // ✅ Mark as sent
//                    String update = "UPDATE BOOKSTACK_LIBRARY SET EMAIL_SENT = TRUE WHERE EMAIL = ?";
//                    PreparedStatement ps2 = con.prepareStatement(update);
//                    ps2.setString(1, email);
//                    ps2.executeUpdate();
//
//                    count++;
//                }
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return count;
//    }
//
//    // Dummy DB connection (replace with yours)
//    public Connection dBConnection() {
//        return null;
//    }//close of method
//
//	public boolean isEmailAlreadyRegistered(String email) {
//		// TODO Auto-generated method stub
//		return false;
//	}//close of method
	
	
	public int sendReminderEmails() {
	    int count = 0;

	    try {
	        Connection con = DBConnection();

	        String query = "SELECT * FROM BOOKSTACK_LIBRARY WHERE RETURN_DATE IS NOT NULL AND EMAIL_SENT = 0";
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            String name = rs.getString("FULL_NAME");
	            String email = rs.getString("EMAIL");
	            String book = rs.getString("BOOK_NAME");
	            java.sql.Date returnDate = rs.getDate("RETURN_DATE");

	            if (returnDate == null) continue;

	            LocalDate dueDate = returnDate.toLocalDate();
	            LocalDate today = LocalDate.now();

	            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(today, dueDate);

	            // ✔ SEND EMAIL 1 DAY BEFORE OR ON DUE DATE OR OVERDUE
	            if (daysLeft <= 1) {

	                String subject = "📚 Book Return Reminder - BookStack Library";

	                String message = "Hello " + name + ",\n\n"
	                        + "This is a reminder that your book(s): " + book + "\n"
	                        + "Return Date: " + dueDate + "\n\n"
	                        + (daysLeft < 0
	                            ? "⚠ Your book is OVERDUE!"
	                            : "⏰ Please return it on time.")
	                        + "\n\nThank you.";

	                MailUtil.sendEmail(email, subject, message);

	                String update = "UPDATE BOOKSTACK_LIBRARY SET EMAIL_SENT = 1 WHERE EMAIL = ?";
	                PreparedStatement ps2 = con.prepareStatement(update);
	                ps2.setString(1, email);
	                ps2.executeUpdate();

	                count++;
	            }
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return count;
	}
//====================================================View==Data=========================================================================
	// ─── Inside Model.Service ─────────────────────────────────────────────────────
	//
	//  Replace your existing viewRegisterDetails() with this.
	//  Only change: EMAIL and EMAIL_SENT added to the SELECT list.
	//  DBConnection(), error handling, and return are all unchanged.
	//
	// ─────────────────────────────────────────────────────────────────────────────

	public ResultSet viewRegisterDetails() {

	    ResultSet rs = null;

	    try {
	        Connection con = DBConnection();   // ← your existing method, unchanged

	        if (con == null) {
	            return null;
	        }

	        // Added EMAIL and EMAIL_SENT — all other logic is identical to the original
	        String query = "SELECT FULL_NAME, EMAIL, CREATED_AT, RETURN_DATE, BOOK_NAME, EMAIL_SENT "
	                     + "FROM BOOKSTACK_LIBRARY";

	        PreparedStatement ps = con.prepareStatement(query);
	        rs = ps.executeQuery();

	        return rs;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }

	} // close of method viewRegisterDetails
//========================================================Close===Method==============================================================================	
}//close of class

