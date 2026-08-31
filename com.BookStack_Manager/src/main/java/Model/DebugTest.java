package Model;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * RUN THIS CLASS STANDALONE (main method) to test each layer independently.
 * It will print exactly where the failure is occurring.
 *
 * How to run:
 *   Right-click → Run As → Java Application   (in Eclipse/IntelliJ)
 *   OR: javac DebugTest.java && java Model.DebugTest
 */
public class DebugTest {

    private static final DatabaseMetaData DBConnection = null;

	public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  BOOKSTACK DEBUG TEST");
        System.out.println("========================================\n");

        testDBConnection();
        testTableExists();
        testSequenceExists();
        testDirectInsert();
        testServiceInsert();
    }

    // ── TEST 1: Can we even connect to Oracle? ──
    static void testDBConnection() {
        System.out.println("--- TEST 1: DB Connection ---");
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("FAIL: getConnection() returned NULL");
                System.out.println("  >> Check your DBConnection class — JDBC URL, username, password");
            } else {
                DatabaseMetaData meta = con.getMetaData();
                System.out.println("PASS: Connected to → " + meta.getURL());
                System.out.println("      DB Product    → " + meta.getDatabaseProductName());
                System.out.println("      DB Version    → " + meta.getDatabaseProductVersion());
                con.close();
            }
        } catch (Exception e) {
            System.out.println("FAIL: Exception during connection:");
            e.printStackTrace();
            System.out.println("\n  >> Common causes:");
            System.out.println("     1. ojdbc jar not in classpath");
            System.out.println("     2. Wrong JDBC URL (check host, port, SID/service name)");
            System.out.println("     3. Oracle listener not running");
            System.out.println("     4. Wrong username/password");
        }
        System.out.println();
    }

    // ── TEST 2: Does the table exist? ──
    static void testTableExists() {
        System.out.println("--- TEST 2: Table Exists ---");
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) { System.out.println("SKIP: No connection\n"); return; }

            // Oracle: check USER_TABLES
            PreparedStatement ps = con.prepareStatement(
                "SELECT COUNT(*) FROM USER_TABLES WHERE TABLE_NAME = 'BOOKSTACK_LIBRARY'"
            );
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("PASS: Table BOOKSTACK_LIBRARY exists");

                // Also print column list
                PreparedStatement ps2 = con.prepareStatement(
                    "SELECT COLUMN_NAME, DATA_TYPE, NULLABLE FROM USER_TAB_COLUMNS " +
                    "WHERE TABLE_NAME = 'BOOKSTACK_LIBRARY' ORDER BY COLUMN_ID"
                );
                ResultSet rs2 = ps2.executeQuery();
                System.out.println("      Columns:");
                while (rs2.next()) {
                    System.out.printf("        %-20s %-15s nullable=%s%n",
                        rs2.getString(1), rs2.getString(2), rs2.getString(3));
                }
                rs2.close(); ps2.close();
            } else {
                System.out.println("FAIL: Table BOOKSTACK_LIBRARY does NOT exist in this schema");
                System.out.println("  >> Run:  DESC BOOKSTACK_LIBRARY;  in SQL*Plus to confirm");
                System.out.println("  >> Make sure you are connecting with the correct Oracle user");
            }
            rs.close(); ps.close(); con.close();
        } catch (Exception e) {
            System.out.println("FAIL: Exception checking table:");
            e.printStackTrace();
        }
        System.out.println();
    }

    // ── TEST 3: Does the sequence / trigger exist? ──
    static void testSequenceExists() {
        System.out.println("--- TEST 3: Sequence & Trigger ---");
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) { System.out.println("SKIP: No connection\n"); return; }

            // Check sequence
            PreparedStatement ps = con.prepareStatement(
                "SELECT COUNT(*) FROM USER_SEQUENCES WHERE SEQUENCE_NAME = 'BOOKSTACK_SEQ'"
            );
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("PASS: Sequence BOOKSTACK_SEQ exists");
            } else {
                System.out.println("FAIL: Sequence BOOKSTACK_SEQ does NOT exist");
                System.out.println("  >> Run this in SQL*Plus / SQL Developer:");
                System.out.println("     CREATE SEQUENCE bookstack_seq START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;");
            }
            rs.close(); ps.close();

            // Check trigger
            PreparedStatement ps2 = con.prepareStatement(
                "SELECT COUNT(*) FROM USER_TRIGGERS WHERE TABLE_NAME = 'BOOKSTACK_LIBRARY'"
            );
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next() && rs2.getInt(1) > 0) {
                System.out.println("PASS: Trigger exists on BOOKSTACK_LIBRARY");
            } else {
                System.out.println("FAIL: No trigger found on BOOKSTACK_LIBRARY");
                System.out.println("  >> Run the trigger creation script from BOOKSTACK_LIBRARY_setup.sql");
            }
            rs2.close(); ps2.close();
            con.close();
        } catch (Exception e) {
            System.out.println("FAIL: Exception checking sequence/trigger:");
            e.printStackTrace();
        }
        System.out.println();
    }

    // ── TEST 4: Raw INSERT — bypasses Service class entirely ──
    static void testDirectInsert() {
        System.out.println("--- TEST 4: Direct Raw INSERT ---");
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) { System.out.println("SKIP: No connection\n"); return; }

            // Try inserting with ID explicitly (no trigger needed) as a fallback test
            // Uses a high ID to avoid conflicts
            String sql =
                "INSERT INTO BOOKSTACK_LIBRARY " +
                "(FULL_NAME, EMAIL, PHONE_NUMBER, PASSWORD, MEMBERSHIP, ROLL_NUMBER, ADDRESS, GENDER) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "DEBUG Test User");
            ps.setString(2, "debugtest_" + System.currentTimeMillis() + "@test.com"); // unique email
            ps.setString(3, "9999900000");
            ps.setString(4, "5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8"); // SHA-256 of "password"
            ps.setString(5, "student");
            ps.setString(6, "");
            ps.setString(7, "");
            ps.setString(8, "");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("PASS: Direct INSERT succeeded — " + rows + " row(s) inserted");
                System.out.println("  >> The DB connection and table are working fine");
                System.out.println("  >> Problem is somewhere in Service.java or Servlet");
                con.commit(); // commit if auto-commit is off
            } else {
                System.out.println("FAIL: INSERT returned 0 rows — nothing was inserted");
                System.out.println("  >> Check if trigger is causing a silent failure");
            }

            ps.close(); con.close();

        } catch (Exception e) {
            System.out.println("FAIL: Exception during direct INSERT:");
            e.printStackTrace();
            System.out.println("\n  >> Read the exception message carefully:");
            System.out.println("     ORA-00001 = unique constraint (duplicate email or ID)");
            System.out.println("     ORA-01400 = cannot insert NULL into NOT NULL column");
            System.out.println("     ORA-00942 = table does not exist");
            System.out.println("     ORA-02290 = check constraint violated");
        }
        System.out.println();
    }

    // ── TEST 5: Full Service.Sing_up() call — exactly what the servlet does ──
    static void testServiceInsert() {
        System.out.println("--- TEST 5: Service.Sing_up() Full Call ---");
        try {
            Data_SingUp user = new Data_SingUp();
            user.setFullName("Service Test User");
            user.setEmail("servicetest_" + System.currentTimeMillis() + "@test.com"); // unique
            user.setPhoneNumber("8888800000");
            user.setPassword("TestPass@123");
            user.setMembership("student");
            user.setRollNumber("TEST001");
            user.setAddress("Test Address");
            user.setGender("male");

            Service service = new Service();
            int result = service.Sing_up(user);

            System.out.println("Service.Sing_up() returned: " + result);
            switch (result) {
                case  1: System.out.println("PASS: Insert successful"); break;
                case -1: System.out.println("INFO: Email already exists (try a different email)"); break;
                case -2: System.out.println("FAIL: DB error or null — check stack trace above"); break;
                case  0: System.out.println("FAIL: executeUpdate returned 0 — trigger may have blocked insert"); break;
                default: System.out.println("FAIL: Unknown return code: " + result); break;
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception in Service.Sing_up():");
            e.printStackTrace();
        }
        System.out.println();
        System.out.println("========================================");
        System.out.println("  DEBUG TEST COMPLETE");
        System.out.println("  Share the output above to diagnose.");
        System.out.println("========================================");
    }
}