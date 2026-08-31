package Model;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Vector;

import javax.sql.rowset.JdbcRowSet;

import Model.Service;

public class Service {

    public static Connection MyConnection() {

        Connection con = null;

        try {
            // Load properties file
        	FileInputStream p = new FileInputStream(
        			"C:\\Users\\Shafiya Anjum\\OneDrive\\Desktop\\Full Stack Development\\com.College\\src\\main\\webapp\\OracleLoction.properties"
        			);
            Properties f = new Properties();
            f.load(p);
            p.close();

            // Load JDBC driver (Class.forName is sufficient; newInstance() is deprecated/removed in Java 9+)
            Class.forName(f.getProperty("key1"));

            // Open connection
            con = DriverManager.getConnection(
                f.getProperty("key2"),
                f.getProperty("key3"),
                f.getProperty("key4")
            );

        } catch (Exception e) {
            System.err.println("[MyConnection] ERROR — could not open DB connection: " + e.getMessage());
            e.printStackTrace();
        }

        return con;
    }//close of method MyConnection

//==============================================registration==================================================================================    
    public int registration(Data dd) {

        int r = 0;

        // SQL matches the 8-column BCA table (no PASSWORD column in this form)
        String sql = "INSERT INTO  COLLEGE "
                   + "(STUDENT_NAME, EMAIL, PHONE,  PASSWORD, GENDER, COLLEGE, MEMO, PHOTO, REGISTERED_AT) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection co = MyConnection();
             PreparedStatement ii = co.prepareStatement(sql)) {

            // 1 — Student Name
            ii.setString(1, dd.getSTUDENT_NAME());

            // 2 — Email
            ii.setString(2, dd.getEMAIL());

            // 3 — Phone
            ii.setString(3, dd.getPHONE());

            //4 - Password
            ii.setString(4, dd.getPASSWORD());
            
            // 4 — Gender
            ii.setString(5, dd.getGENDER());

            // 5 — College
            ii.setString(6, dd.getCOLLEGE());

            // 6 — MEMO (BLOB — nullable)
            InputStream memo = dd.getMEMO();
            if (memo != null) {
                ii.setBlob(7, memo);
            } else {
                ii.setNull(7, java.sql.Types.BLOB);
            }

            // 7 — PHOTO (BLOB — nullable)
            InputStream photo = dd.getPHOTO();
            if (photo != null) {
                ii.setBlob(8, photo);
            } else {
                ii.setNull(8, java.sql.Types.BLOB);
            }

            r = ii.executeUpdate();

        } catch (Exception ee) {
            System.err.println("[task1] ERROR — failed to insert student record: " + ee.getMessage());
            ee.printStackTrace();
        }

        return r;
}//close of method registration

//=================================================Login=============================================================================

    public Data loginCheck(String email, String password) {
    	 
        // ── Guard: reject blank inputs before hitting DB ──
        if (email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            return null;
        }
     
        Data d = null;
//        String sql = "SELECT * FROM COLLEGE WHERE EMAIL=? AND PASSWORD=?";
        String sql = "SELECT STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD, GENDER, COLLEGE, MEMO, PHOTO, FEE, DUE, ATTENDANCE, PAIDFEE, SEM1, SEM2, SEM3, SEM4, SEM5, SEM6 " +
                "FROM COLLEGE " +   // ✅ space at end
                "WHERE LOWER(EMAIL) = LOWER(?) AND PASSWORD = ?";
        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
     
            ps.setString(1, email.trim());
            ps.setString(2, password.trim());
     
            try (ResultSet rs = ps.executeQuery()) {   // ✅ Close ResultSet properly
     
                if (rs.next()) {
                    d = new Data();
                    d.setEMAIL(rs.getString("EMAIL"));
                    d.setSTUDENT_NAME(rs.getString("STUDENT_NAME"));
     
                    // ✅ Fetch extra fields if your Data class has them
                    // d.setROLL_NO(rs.getString("ROLL_NO"));
                    // d.setPHONE(rs.getString("PHONE"));
                }
            }
     
        } catch (SQLException e) {
            // ✅ Catch specific SQLException, not generic Exception
            System.err.println("[loginCheck] DB Error: " + e.getMessage());
            e.printStackTrace();
     
        } catch (Exception e) {
            // Catch any other unexpected error
            System.err.println("[loginCheck] Unexpected Error: " + e.getMessage());
            e.printStackTrace();
        }
     
        return d;   // returns null = login failed,  non-null = login success
    }//close of method loginCheck

//==================================================Stud===dashboard==================================================================================
//    public Data stud_dashboard(String email, String password) {
//
//        // ── Guard: reject blank inputs immediately ──
//        if (email == null || email.trim().isEmpty() ||
//            password == null || password.trim().isEmpty()) {
//            System.err.println("[task4] Empty email or password received.");
//            return null;
//        }
//
//        Data D = null;
//
//        String sql = "SELECT STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD, "
//                + "GENDER, COLLEGE, MEMO, PHOTO, FEE, DUE, ATTENDANCE, "
//                + "PAIDFEE, SEM1, SEM2, SEM3, SEM4, SEM5, SEM6 "
//                + "FROM COLLEGE "
//                + "WHERE LOWER(EMAIL) = LOWER(?) AND PASSWORD = ?";
//
//        try (Connection con = MyConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, email.trim());
//            ps.setString(2, password.trim());
//
//            try (ResultSet rs = ps.executeQuery()) {
//
//                if (rs.next()) {
//                    D = new Data();
//
//                    // ── Core fields ──
//                    D.setSTUDENT_NAME(rs.getString("STUDENT_NAME"));
//                    D.setROLL_NO(rs.getString("ROLL_NO"));
//                    D.setPHONE(rs.getString("PHONE"));
//                    D.setEMAIL(rs.getString("EMAIL"));
//                    D.setPASSWORD(rs.getString("PASSWORD"));
//                    D.setGENDER(rs.getString("GENDER"));
//                    D.setCOLLEGE(rs.getString("COLLEGE"));
//
//                    // ── Binary: MEMO ──
//                    byte[] memoBytes = rs.getBytes("MEMO");
//                    if (memoBytes != null && memoBytes.length > 0) {
//                        D.setMEMO(new java.io.ByteArrayInputStream(memoBytes));
//                        D.setMEMO_BYTES(memoBytes);
//                    }
//
//                    // ── Binary: PHOTO ──
//                    byte[] photoBytes = rs.getBytes("PHOTO");
//                    if (photoBytes != null && photoBytes.length > 0) {
//                        D.setPHOTO(new java.io.ByteArrayInputStream(photoBytes));
//                        D.setPHOTO_BYTES(photoBytes);
//                    }
//
//                    // ── Fee & Attendance ──
//                    D.setFEE(rs.getString("FEE"));
//                    D.setDUE(rs.getString("DUE"));
//                    D.setATTENDANCE(rs.getString("ATTENDANCE"));
//
//                    // ✅ FIXED HERE (IMPORTANT)
//                    D.setPADEFEE(rs.getString("PAIDFEE"));
//
//                    // ── Semester Scores ──
//                    D.setSEM1(rs.getString("SEM1"));
//                    D.setSEM2(rs.getString("SEM2"));
//                    D.setSEM3(rs.getString("SEM3"));
//                    D.setSEM4(rs.getString("SEM4"));
//                    D.setSEM5(rs.getString("SEM5"));
//                    D.setSEM6(rs.getString("SEM6"));
//
//                } else {
//                    System.err.println("[task4] No student found for email: " + email);
//                }
//
//            }
//
//        } catch (SQLException e) {
//            System.err.println("[task4] DB Error: " + e.getMessage());
//            e.printStackTrace();
//        } catch (Exception e) {
//            System.err.println("[task4] Unexpected error: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return D;
//    }
    
    
    public Data stud_dashboard(String email, String password) {

        // ── Guard: reject blank inputs immediately ──
        if (email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            System.err.println("[task4] Empty email or password received.");
            return null;
        }

        Data D = null;

        // ✅ FIX 1: Added NOTES to the SELECT
        String sql = "SELECT STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD, "
                + "GENDER, COLLEGE, MEMO, PHOTO, FEE, DUE, ATTENDANCE, "
                + "PAIDFEE, SEM1, SEM2, SEM3, SEM4, SEM5, SEM6, NOTES "
                + "FROM COLLEGE "
                + "WHERE LOWER(EMAIL) = LOWER(?) AND PASSWORD = ?";

        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    D = new Data();

                    // ── Core fields ──
                    D.setSTUDENT_NAME(rs.getString("STUDENT_NAME"));
                    D.setROLL_NO(rs.getString("ROLL_NO"));
                    D.setPHONE(rs.getString("PHONE"));
                    D.setEMAIL(rs.getString("EMAIL"));
                    D.setPASSWORD(rs.getString("PASSWORD"));
                    D.setGENDER(rs.getString("GENDER"));
                    D.setCOLLEGE(rs.getString("COLLEGE"));

                    // ── Binary: MEMO ──
                    byte[] memoBytes = rs.getBytes("MEMO");
                    if (memoBytes != null && memoBytes.length > 0) {
                        D.setMEMO(new java.io.ByteArrayInputStream(memoBytes));
                        D.setMEMO_BYTES(memoBytes);
                    }

                    // ── Binary: PHOTO ──
                    byte[] photoBytes = rs.getBytes("PHOTO");
                    if (photoBytes != null && photoBytes.length > 0) {
                        D.setPHOTO(new java.io.ByteArrayInputStream(photoBytes));
                        D.setPHOTO_BYTES(photoBytes);
                    }

                    // ── Fee & Attendance ──
                    D.setFEE(rs.getString("FEE"));
                    D.setDUE(rs.getString("DUE"));
                    D.setATTENDANCE(rs.getString("ATTENDANCE"));
                    D.setPADEFEE(rs.getString("PAIDFEE"));

                    // ── Semester Scores ──
                    D.setSEM1(rs.getString("SEM1"));
                    D.setSEM2(rs.getString("SEM2"));
                    D.setSEM3(rs.getString("SEM3"));
                    D.setSEM4(rs.getString("SEM4"));
                    D.setSEM5(rs.getString("SEM5"));
                    D.setSEM6(rs.getString("SEM6"));

                    // ✅ FIX 2: Added NOTES mapping
                    D.setNOTES(rs.getString("NOTES"));

                } else {
                    System.err.println("[task4] No student found for email: " + email);
                }

            }

        } catch (SQLException e) {
            System.err.println("[task4] DB Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("[task4] Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }

        return D;
    }//close of method stud_dashboard
//=====================================================Admin==Dashboot====================================================================================
        
//    public List<Data> getAllStudents() {
//
//        List<Data> list = new ArrayList<>();
//
//        String sql =
//            "SELECT STUDENT_ID, STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD, " +
//            "GENDER, COLLEGE, MEMO, PHOTO, REGISTERED_AT, IS_ACTIVE, " +
//            "FEE, DUE, PAIDFEE, ATTENDANCE, SEM1, SEM2, SEM3, SEM4, SEM5, SEM6, NOTES " +
//            "FROM COLLEGE";
//
//        try (Connection con = MyConnection();
//             PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//
//                Data D = new Data();
//
//                D.setSTUDENT_NAME(rs.getString("STUDENT_NAME"));
//                D.setROLL_NO(rs.getString("ROLL_NO"));
//                D.setPHONE(rs.getString("PHONE"));
//                D.setEMAIL(rs.getString("EMAIL"));
//                D.setPASSWORD(rs.getString("PASSWORD"));
//                D.setGENDER(rs.getString("GENDER"));
//                D.setCOLLEGE(rs.getString("COLLEGE"));
//
//                // ✅ IMPORTANT FIX
//                D.setFEE(rs.getString("FEE"));
//                D.setDUE(rs.getString("DUE"));
//                D.setPADEFEE(rs.getString("PAIDFEE"));
//                D.setATTENDANCE(rs.getString("ATTENDANCE"));
//
//                D.setSEM1(rs.getString("SEM1"));
//                D.setSEM2(rs.getString("SEM2"));
//                D.setSEM3(rs.getString("SEM3"));
//                D.setSEM4(rs.getString("SEM4"));
//                D.setSEM5(rs.getString("SEM5"));
//                D.setSEM6(rs.getString("SEM6"));
//
//                D.setNOTES(rs.getString("NOTES"));
//
//                // ✅ THIS WAS MISSING
//                list.add(D);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return list;
//    }//close of method getAllStudents
    
    public List<Data> getAllStudents() {

        List<Data> list = new ArrayList<>();

        String sql = "SELECT * FROM COLLEGE";

        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Data d = new Data();

                d.setSTUDENT_NAME(rs.getString("STUDENT_NAME"));
                d.setROLL_NO(rs.getString("ROLL_NO"));
                d.setPHONE(rs.getString("PHONE"));
                d.setEMAIL(rs.getString("EMAIL"));
                d.setCOLLEGE(rs.getString("COLLEGE"));

                d.setFEE(rs.getString("FEE"));
                d.setDUE(rs.getString("DUE"));
                d.setPADEFEE(rs.getString("PAIDFEE"));
                d.setATTENDANCE(rs.getString("ATTENDANCE"));

                d.setSEM1(rs.getString("SEM1"));
                d.setSEM2(rs.getString("SEM2"));
                d.setSEM3(rs.getString("SEM3"));
                d.setSEM4(rs.getString("SEM4"));
                d.setSEM5(rs.getString("SEM5"));
                d.setSEM6(rs.getString("SEM6"));

                d.setNOTES(rs.getString("NOTES"));

                // ✅ IMPORTANT
                d.setPHOTO_BYTES(rs.getBytes("PHOTO"));
                d.setMEMO_BYTES(rs.getBytes("MEMO"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
//--------------------------updateStudentFinance------------------------------------
//    public boolean updateStudentFinance(Data d) {
//
//        String sql =
//            "UPDATE COLLEGE SET " +
//            "ROLL_NO=?, FEE=?, DUE=?, PAIDFEE=?, ATTENDANCE=?, " +
//            "SEM1=?, SEM2=?, SEM3=?, SEM4=?, SEM5=?, SEM6=? " +
//            "WHERE EMAIL=?";
//
//        try (Connection con = MyConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, d.getROLL_NO());
//            ps.setString(2, d.getFEE());
//            ps.setString(3, d.getDUE());
//            ps.setString(4, d.getPADEFEE());
//            ps.setString(5, d.getATTENDANCE());
//
//            ps.setString(6, d.getSEM1());
//            ps.setString(7, d.getSEM2());
//            ps.setString(8, d.getSEM3());
//            ps.setString(9, d.getSEM4());
//            ps.setString(10, d.getSEM5());
//            ps.setString(11, d.getSEM6());
//
//            ps.setString(12, d.getEMAIL());
//
//            return ps.executeUpdate() > 0;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return false;
//    }//close of method updateStudentFinance
    
    public boolean updateStudentFinance(Data d) {

        String sql =
            "UPDATE COLLEGE SET " +
            "STUDENT_NAME=?, COLLEGE=?, " +
            "ROLL_NO=?, FEE=?, DUE=?, PAIDFEE=?, ATTENDANCE=?, " +
            "SEM1=?, SEM2=?, SEM3=?, SEM4=?, SEM5=?, SEM6=?, " +
            "NOTES=? " +
            "WHERE EMAIL=?";

        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // 🔴 VALIDATION (VERY IMPORTANT)
            if (d.getSTUDENT_NAME() == null || d.getSTUDENT_NAME().trim().isEmpty()) {
                throw new RuntimeException("STUDENT_NAME cannot be NULL or empty");
            }

            if (d.getEMAIL() == null || d.getEMAIL().trim().isEmpty()) {
                throw new RuntimeException("EMAIL is required for update");
            }

            // ✅ DEBUG (remove later)
            System.out.println("Updating student: " + d.getEMAIL());
            System.out.println("Student Name: " + d.getSTUDENT_NAME());

            // ✅ student basic details
            ps.setString(1, d.getSTUDENT_NAME());
            ps.setString(2, d.getCOLLEGE());

            // ✅ finance + academic
            ps.setString(3, d.getROLL_NO());
            ps.setString(4, d.getFEE());
            ps.setString(5, d.getDUE());

            // ✅ FIXED METHOD NAME (IMPORTANT)
            ps.setString(6, d.getPADEFEE());

            ps.setString(7, d.getATTENDANCE());

            // ✅ semester data
            ps.setString(8, d.getSEM1());
            ps.setString(9, d.getSEM2());
            ps.setString(10, d.getSEM3());
            ps.setString(11, d.getSEM4());
            ps.setString(12, d.getSEM5());
            ps.setString(13, d.getSEM6());

            // ✅ notes
            ps.setString(14, d.getNOTES());

            // ✅ where condition
            ps.setString(15, d.getEMAIL());

            int rows = ps.executeUpdate();

            System.out.println("Rows updated: " + rows);

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
//-----------------------------------deleteStudent----------------------------
    
    public boolean deleteStudent(String email) {

        String sql = "DELETE FROM COLLEGE WHERE EMAIL=?";

        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }//close of method deleteStudent
    
//-------------------------------------addNotes------------------------------------------------
    public boolean addNotes(String email, String notes) {

        String sql = "UPDATE COLLEGE SET NOTES=? WHERE EMAIL=?";

        try (Connection con = MyConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, notes);
            ps.setString(2, email);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }//close of method addNotes

//--------------------------------------------------------------------------------------------------    
    
    
}//close of class