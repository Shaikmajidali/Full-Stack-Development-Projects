package Model;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class Service 
{
private static final Statement DBConnection = null;

//=================================DBConnection==============================================
public static Connection MyConnection() {

    Connection con = null;

    try {
        FileInputStream p = new FileInputStream(
            "C:\\Users\\Shafiya Anjum\\OneDrive\\Desktop\\Full Stack Development\\com.SkillSwap\\src\\main\\webapp\\OracleLoction.properties"
        );

        Properties f = new Properties();
        f.load(p);
        p.close();

        // ✅ FIXED LINE
        Class.forName(f.getProperty("driver"));

        con = DriverManager.getConnection(
            f.getProperty("url"),
            f.getProperty("username"),
            f.getProperty("password")
        );

        System.out.println("✅ DB Connected");

    } catch (Exception e) {
        System.err.println("[MyConnection] ERROR — " + e.getMessage());
        e.printStackTrace();
    }

    return con;
}//close of method MyConnection
//=================================UserService===============================================
	 public int registerUser(UserData dd) {

		    int r = 0;

		    String sql = "INSERT INTO SKILLSWAP "
		            + "(FULL_NAME, USERNAME, EMAIL, PASSWORD, LOCATION, BIO, CREATED_AT) "
		            + "VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

		    try (Connection co = MyConnection();
		         PreparedStatement ii = co.prepareStatement(sql)) {

		        System.out.println("Connection: " + co);

		        ii.setString(1, dd.getFullName());
		        ii.setString(2, dd.getUsername());
		        ii.setString(3, dd.getEmail());
		        ii.setString(4, dd.getPassword());
		        ii.setString(5, dd.getLocation());
		        ii.setString(6, dd.getBio());

		        r = ii.executeUpdate();

		        System.out.println("Inserted: " + r);

		    } catch (Exception ee) {
		        ee.printStackTrace();
		    }

		    return r;
		}//close of method registerUser
//=================================loginUser==============================================
	 public boolean loginUser(String email, String password) {

		    boolean status = false;

		    String sql = "SELECT * FROM SKILLSWAP WHERE EMAIL = ? AND PASSWORD = ?";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email);
		        ps.setString(2, password);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            status = true; // user exists
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return status;
		}
	
//=================================SwapRequestService========================================
	 public UserData getUserByEmail(String email) {

		    UserData user = null;

		    String sql = "SELECT * FROM SKILLSWAP WHERE EMAIL = ?";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            user = new UserData();

		            user.setFullName(rs.getString("FULL_NAME"));
		            user.setUsername(rs.getString("USERNAME"));
		            user.setEmail(rs.getString("EMAIL"));
		            user.setLocation(rs.getString("LOCATION"));
		            user.setBio(rs.getString("BIO"));
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return user;
		}
	 
	// ── Add a skill ──────────────────────────────────────────
	 public void addSkill(String email, String skillName, String category,
             String type, String proficiency, String description) {

// ⚠️ Do NOT include SKILL_ID — Oracle generates it automatically
String sql = "INSERT INTO SKILLS (EMAIL, SKILL_NAME, CATEGORY, TYPE, PROFICIENCY, DESCRIPTION) " +
         "VALUES (?, ?, ?, ?, ?, ?)";

try (Connection con = MyConnection();
 PreparedStatement ps = con.prepareStatement(sql)) {

ps.setString(1, email);
ps.setString(2, skillName);
ps.setString(3, category);
ps.setString(4, type);
ps.setString(5, proficiency);
ps.setString(6, description);

int rows = ps.executeUpdate();
System.out.println("✅ addSkill inserted " + rows + " row(s)");

} catch (Exception e) {
System.out.println("❌ addSkill error: " + e.getMessage());
e.printStackTrace();
}
}

	 // ── Delete a skill (only if owned by that user) ──────────
	 public void deleteSkill(int skillId, String email) {

	     String sql = "DELETE FROM SKILLS WHERE SKILL_ID = ? AND EMAIL = ?";

	     try (Connection con = MyConnection();
	          PreparedStatement ps = con.prepareStatement(sql)) {

	         ps.setInt(1, skillId);
	         ps.setString(2, email);
	         ps.executeUpdate();

	     } catch (Exception e) {
	         e.printStackTrace();
	     }
	 }

	 // ── Get skills by email + type (OFFER / WANT) ────────────
	 public List<SkillData> getSkillsByEmailAndType(String email, String type) {
		    List<SkillData> skills = new ArrayList<>();

		    String sql = "SELECT SKILL_ID, SKILL_NAME, CATEGORY, TYPE, PROFICIENCY, DESCRIPTION " +
		                 "FROM SKILLS WHERE EMAIL = ? AND TYPE = ?";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email.trim());
		        ps.setString(2, type.trim());
		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            SkillData s = new SkillData();
		            s.setSkillId(rs.getInt("SKILL_ID"));
		            s.setSkillName(rs.getString("SKILL_NAME"));
		            s.setCategory(rs.getString("CATEGORY"));
		            s.setType(rs.getString("TYPE"));
		            s.setProficiencyLevel(rs.getString("PROFICIENCY"));
		            s.setDescription(rs.getString("DESCRIPTION"));
		            skills.add(s);
		        }

		        System.out.println("getSkillsByEmailAndType [" + email + "][" + type + "] = " + skills.size());

		    } catch (Exception e) {
		        System.out.println("❌ getSkillsByEmailAndType error: " + e.getMessage());
		        e.printStackTrace();
		    }
		    return skills;
		}
	 // ── Get pending request count ────────────────────────────
	 public int getPendingCount(String email) {
		    String sql = "SELECT COUNT(*) FROM SWAP_REQUESTS WHERE TO_EMAIL = ? AND STATUS = 'PENDING'";
		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) return rs.getInt(1);

		    } catch (Exception e) {
		        // Table doesn't exist yet — return 0 safely
		        System.out.println("getPendingCount skipped: " + e.getMessage());
		    }
		    return 0;
		}
	 
	 
//=================================Request=================================================================================
	 
	// ── Get requests received by this user ───────────────────
	 public List<RequestData> getReceivedRequests(String email) {

		    List<RequestData> list = new ArrayList<>();

		    String sql =
		        "SELECT r.REQUEST_ID, r.FROM_EMAIL, r.TO_EMAIL, r.MESSAGE, r.STATUS, " +
		        "TO_CHAR(r.CREATED_DATE,'DD-Mon-YYYY') AS CREATED_AT, " +
		        "NVL(s1.SKILL_NAME,'Unknown') AS OFFERED_SKILL, " +
		        "NVL(s2.SKILL_NAME,'Unknown') AS WANTED_SKILL, " +
		        "u.FULL_NAME AS SENDER_NAME " +
		        "FROM SWAP_REQUESTS r " +
		        "LEFT JOIN SKILLS s1 ON r.OFFERED_SKILL_ID = s1.SKILL_ID " +
		        "LEFT JOIN SKILLS s2 ON r.WANTED_SKILL_ID = s2.SKILL_ID " +
		        "JOIN SKILLSWAP u ON r.FROM_EMAIL = u.EMAIL " +
		        "WHERE TRIM(LOWER(r.TO_EMAIL)) = TRIM(LOWER(?)) " +
		        "ORDER BY r.CREATED_DATE DESC";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        // ✅ IMPORTANT FIX
		        ps.setString(1, email.trim().toLowerCase());

		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {

		            RequestData rd = new RequestData();

		            rd.setRequestId(rs.getInt("REQUEST_ID"));
		            rd.setFromEmail(rs.getString("FROM_EMAIL"));
		            rd.setToEmail(rs.getString("TO_EMAIL"));

		            rd.setSenderName(rs.getString("SENDER_NAME"));
		            rd.setOfferedSkillName(rs.getString("OFFERED_SKILL"));
		            rd.setWantedSkillName(rs.getString("WANTED_SKILL"));

		            rd.setMessage(rs.getString("MESSAGE"));
		            rd.setStatus(rs.getString("STATUS"));
		            rd.setCreatedAt(rs.getString("CREATED_AT"));

		            list.add(rd);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    System.out.println("✅ Received Requests Count: " + list.size());

		    return list;
		}
	 // ── Get requests sent by this user ───────────────────────
	 public List<RequestData> getSentRequests(String email) {

		    List<RequestData> list = new ArrayList<>();

		    String sql =
		        "SELECT r.REQUEST_ID, r.FROM_EMAIL, r.TO_EMAIL, r.MESSAGE, r.STATUS, " +
		        "TO_CHAR(r.CREATED_DATE,'DD-Mon-YYYY') AS CREATED_AT, " +
		        "NVL(s1.SKILL_NAME,'Unknown') AS OFFERED_SKILL, " +
		        "NVL(s2.SKILL_NAME,'Unknown') AS WANTED_SKILL, " +
		        "u.FULL_NAME AS RECEIVER_NAME " +
		        "FROM SWAP_REQUESTS r " +
		        "LEFT JOIN SKILLS s1 ON r.OFFERED_SKILL_ID = s1.SKILL_ID " +
		        "LEFT JOIN SKILLS s2 ON r.WANTED_SKILL_ID = s2.SKILL_ID " +
		        "JOIN SKILLSWAP u ON r.TO_EMAIL = u.EMAIL " +
		        "WHERE TRIM(LOWER(r.FROM_EMAIL)) = TRIM(LOWER(?)) " +
		        "ORDER BY r.CREATED_DATE DESC";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        // ✅ IMPORTANT FIX
		    	ps.setString(1, email.trim().toLowerCase());

		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {

		            RequestData rd = new RequestData();

		            rd.setRequestId(rs.getInt("REQUEST_ID"));
		            rd.setFromEmail(rs.getString("FROM_EMAIL"));
		            rd.setToEmail(rs.getString("TO_EMAIL"));

		            rd.setReceiverName(rs.getString("RECEIVER_NAME"));
		            rd.setOfferedSkillName(rs.getString("OFFERED_SKILL"));
		            rd.setWantedSkillName(rs.getString("WANTED_SKILL"));

		            rd.setMessage(rs.getString("MESSAGE"));
		            rd.setStatus(rs.getString("STATUS"));
		            rd.setCreatedAt(rs.getString("CREATED_AT"));

		            list.add(rd);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    System.out.println("✅ Sent Requests Count: " + list.size());

		    return list;
		}
	 // ── Accept / Reject / Complete a request ─────────────────
	 public void updateRequestStatus(int requestId, String status, String email) {
	     String sql = "UPDATE SWAP_REQUESTS SET STATUS = ? " +
	                  "WHERE REQUEST_ID = ? AND (FROM_EMAIL = ? OR TO_EMAIL = ?)";
	     try (Connection con = MyConnection();
	          PreparedStatement ps = con.prepareStatement(sql)) {
	         ps.setString(1, status);
	         ps.setInt(2, requestId);
	         ps.setString(3, email);
	         ps.setString(4, email);
	         int rows = ps.executeUpdate();
	         System.out.println("updateRequestStatus: " + rows + " row(s) updated to " + status);
	     } catch (Exception e) { e.printStackTrace(); }
	 }

	 // ── Save feedback & update user rating ───────────────────
	 public void saveFeedback(String fromEmail, String toEmail,
             int requestId, int rating, String comment) {

String sql = "INSERT INTO FEEDBACK (FROM_EMAIL, TO_EMAIL, REQUEST_ID, RATING, COMMENTS, CREATED_DATE) " +
     "VALUES (?, ?, ?, ?, ?, SYSDATE)";

try (Connection con = MyConnection();
PreparedStatement ps = con.prepareStatement(sql)) {

ps.setString(1, fromEmail);
ps.setString(2, toEmail);
ps.setInt(3, requestId);
ps.setInt(4, rating);
ps.setString(5, comment);
ps.executeUpdate();

// Update average rating on user
String updateRating = "UPDATE SKILLSWAP SET RATING = " +
"(SELECT AVG(RATING) FROM FEEDBACK WHERE TO_EMAIL = ?) WHERE EMAIL = ?";
PreparedStatement ps2 = con.prepareStatement(updateRating);
ps2.setString(1, toEmail);
ps2.setString(2, toEmail);
ps2.executeUpdate();

} catch (Exception e) {
e.printStackTrace();
}
}
	 
	 public void createSwapRequest(String senderEmail, String receiverEmail, int offeredSkillId, int wantedSkillId) {

		    try {
		        Connection con = MyConnection();

		        String sql = "INSERT INTO swap_requests (FROM_EMAIL, TO_EMAIL, OFFERED_SKILL_ID, WANTED_SKILL_ID, STATUS, CREATED_DATE) VALUES (?, ?, ?, ?, ?, SYSDATE)";

		        PreparedStatement ps = con.prepareStatement(sql);

		        ps.setString(1, senderEmail);
		        ps.setString(2, receiverEmail);
		        ps.setInt(3, offeredSkillId);
		        ps.setInt(4, wantedSkillId);
		        ps.setString(5, "PENDING");

		        int rows = ps.executeUpdate();

		        if (rows > 0) {
		            System.out.println("✅ Swap request inserted");
		        } else {
		            System.out.println("❌ Insert failed");
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
//================================================Browse======================================================	
	// ── Get all users except current user (with their skills) ─
	 public List<UserData> getAllUsersExcept(String email) {
		    List<UserData> users = new ArrayList<>();
//		    String sql = "SELECT EMAIL, FULL_NAME, USERNAME, LOCATION, BIO, RATING, TOTAL_SWAPS " +
//		                 "FROM SKILLSWAP WHERE EMAIL != ? ORDER BY FULL_NAME";
		    String sql = "SELECT EMAIL, FULL_NAME, USERNAME, LOCATION, BIO, RATING, TOTAL_SWAPS " +
		             "FROM SKILLSWAP WHERE LOWER(EMAIL) != LOWER(?) ORDER BY FULL_NAME";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email);
		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            UserData u = new UserData();
		            u.setEmail(rs.getString("EMAIL"));
		            u.setFullName(rs.getString("FULL_NAME"));
		            u.setUsername(rs.getString("USERNAME"));
		            u.setLocation(rs.getString("LOCATION"));
		            u.setBio(rs.getString("BIO"));
		            u.setRating(rs.getDouble("RATING"));
		            u.setTotalSwaps(rs.getInt("TOTAL_SWAPS"));
		            u.setOfferedSkills(getSkillsByEmailAndType(rs.getString("EMAIL"), "OFFER"));
		            u.setWantedSkills(getSkillsByEmailAndType(rs.getString("EMAIL"),  "WANT"));
		            users.add(u);
		        }

		    } catch (Exception e) {
		        System.out.println("getAllUsersExcept error: " + e.getMessage());
		        e.printStackTrace();
		    }
		    return users;
		}

	 // ── Get all skills for a user (both OFFER and WANT) ───────
	 public UserData getUserByEmails(String email) {
		    UserData user = null;
//		    String sql = "SELECT * FROM SKILLSWAP WHERE EMAIL = ?";
		    String sql = "SELECT * FROM SKILLSWAP WHERE LOWER(EMAIL) = LOWER(?)";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            user = new UserData();
		            user.setFullName(rs.getString("FULL_NAME"));
		            user.setUsername(rs.getString("USERNAME"));
		            user.setEmail(rs.getString("EMAIL"));
		            user.setLocation(rs.getString("LOCATION"));
		            user.setBio(rs.getString("BIO"));
		            user.setRating(rs.getDouble("RATING"));
		            user.setTotalSwaps(rs.getInt("TOTAL_SWAPS"));
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return user;
		}

	 // ── Get match IDs ─────────────────────────────────────────
	 // A match = other user offers what I want AND wants what I offer
	 public List<String> getMatchIds(String email) {
	     List<String> ids = new ArrayList<>();

	     String sql = "SELECT DISTINCT s1.EMAIL FROM SKILLS s1 " +
	                  "WHERE s1.TYPE = 'OFFER' " +
	                  "AND s1.SKILL_NAME IN (SELECT SKILL_NAME FROM SKILLS WHERE EMAIL = ? AND TYPE = 'WANT') " +
	                  "AND s1.EMAIL != ? " +
	                  "AND s1.EMAIL IN (" +
	                  "  SELECT EMAIL FROM SKILLS WHERE TYPE = 'WANT' " +
	                  "  AND SKILL_NAME IN (SELECT SKILL_NAME FROM SKILLS WHERE EMAIL = ? AND TYPE = 'OFFER')" +
	                  ")";

	     try (Connection con = MyConnection();
	          PreparedStatement ps = con.prepareStatement(sql)) {

	         ps.setString(1, email);
	         ps.setString(2, email);
	         ps.setString(3, email);
	         ResultSet rs = ps.executeQuery();

	         while (rs.next()) {
	             ids.add(rs.getString("EMAIL"));
	         }

	     } catch (Exception e) {
	         System.out.println("getMatchIds error: " + e.getMessage());
	     }
	     return ids;
	 }

	 // ── Send a swap request ───────────────────────────────────
//	 public void sendSwapRequest(String fromEmail, String toEmail,
//	                             int offeredSkillId, int wantedSkillId, String message) {
//
//	     String sql = "INSERT INTO SWAP_REQUESTS " +
//	                  "(FROM_EMAIL, TO_EMAIL, OFFERED_SKILL_ID, WANTED_SKILL_ID, MESSAGE, STATUS, CREATED_DATE) " +
//	                  "VALUES (?, ?, ?, ?, ?, 'PENDING', SYSDATE)";
//
//	     try (Connection con = MyConnection();
//	          PreparedStatement ps = con.prepareStatement(sql)) {
//
//	         ps.setString(1, fromEmail);
//	         ps.setString(2, toEmail);
//	         ps.setInt(3, offeredSkillId);
//	         ps.setInt(4, wantedSkillId);
//	         ps.setString(5, message);
//
//	         int rows = ps.executeUpdate();
//	         System.out.println("✅ sendSwapRequest inserted " + rows + " row(s)");
//
//	     } catch (Exception e) {
//	         System.out.println("❌ sendSwapRequest error: " + e.getMessage());
//	         e.printStackTrace();
//	     }
//	 }
	 public void sendSwapRequest(String fromEmail, String toEmail,
             int offeredSkillId, int wantedSkillId, String message) {

String sql = "INSERT INTO SWAP_REQUESTS " +
  "(FROM_EMAIL, TO_EMAIL, OFFERED_SKILL_ID, WANTED_SKILL_ID, MESSAGE, STATUS, CREATED_DATE) " +
  "VALUES (?, ?, ?, ?, ?, 'PENDING', SYSDATE)";

try (Connection con = MyConnection();
PreparedStatement ps = con.prepareStatement(sql)) {

ps.setString(1, fromEmail.toLowerCase());
ps.setString(2, toEmail.toLowerCase()); // 🔥 IMPORTANT FIX
ps.setInt(3, offeredSkillId);
ps.setInt(4, wantedSkillId);
ps.setString(5, message);

int rows = ps.executeUpdate();
System.out.println("✅ sendSwapRequest inserted " + rows + " row(s)");

} catch (Exception e) {
System.out.println("❌ sendSwapRequest error: " + e.getMessage());
e.printStackTrace();
}
}
	// ── Get ALL skills for a user (both OFFER and WANT) ───────
	 public List<SkillData> getSkillsByEmail(String email) {
		    List<SkillData> skills = new ArrayList<>();

		    String sql = "SELECT SKILL_ID, SKILL_NAME, CATEGORY, TYPE, PROFICIENCY, DESCRIPTION " +
		                 "FROM SKILLS WHERE EMAIL = ?";

		    try (Connection con = MyConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, email.trim());
		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            SkillData s = new SkillData();
		            s.setSkillId(rs.getInt("SKILL_ID"));
		            s.setSkillName(rs.getString("SKILL_NAME"));
		            s.setCategory(rs.getString("CATEGORY"));
		            s.setType(rs.getString("TYPE"));
		            s.setProficiencyLevel(rs.getString("PROFICIENCY"));
		            s.setDescription(rs.getString("DESCRIPTION"));

		            System.out.println("✅ Skill loaded: " + s.getSkillName() + " | " + s.getType());
		            skills.add(s);
		        }

		    } catch (Exception e) {
		        System.out.println("❌ getSkillsByEmail error: " + e.getMessage());
		        e.printStackTrace();
		    }

		    System.out.println("Total skills for " + email + " = " + skills.size());
		    return skills;
		}
//============================================================================================================	 
	 
}//close of class
